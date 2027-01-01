package com.papernotes

import android.Manifest
import android.app.AlarmManager
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.media.MediaRecorder
import android.net.Uri
import android.os.Build
import android.provider.OpenableColumns
import android.util.Base64
import android.webkit.MimeTypeMap
import androidx.activity.ComponentActivity
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import com.papernotes.data.NotesStore
import com.papernotes.ui.backup.BackupSupport
import com.papernotes.data.AttachmentKind
import com.papernotes.ui.media.AttachmentSupport
import com.papernotes.ui.media.ImageSupport
import com.papernotes.ui.media.PickedAttachment
import com.papernotes.ui.media.PickedImage
import com.papernotes.ui.reminders.ReminderScheduler
import java.io.ByteArrayOutputStream
import java.io.File
import java.util.UUID

/** Android image picker and renderer backed by the system document picker. */
class AndroidImageSupport(private val activity: ComponentActivity) : ImageSupport {
    private var pending: ((PickedImage?) -> Unit)? = null

    private val launcher = activity.registerForActivityResult(
        ActivityResultContracts.GetContent(),
    ) { uri: Uri? ->
        val callback = pending
        pending = null
        if (uri == null) {
            callback?.invoke(null)
            return@registerForActivityResult
        }
        val result = runCatching {
            val bytes = activity.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: return@runCatching null
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
            var sample = 1
            val maxDimension = maxOf(bounds.outWidth, bounds.outHeight)
            while (maxDimension / sample > 1600) sample *= 2
            val options = BitmapFactory.Options().apply { inSampleSize = sample }
            val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
                ?: return@runCatching null
            val scaled = if (maxOf(bitmap.width, bitmap.height) > 1600) {
                val ratio = 1600f / maxOf(bitmap.width, bitmap.height)
                Bitmap.createScaledBitmap(
                    bitmap,
                    (bitmap.width * ratio).toInt().coerceAtLeast(1),
                    (bitmap.height * ratio).toInt().coerceAtLeast(1),
                    true,
                ).also { if (it != bitmap) bitmap.recycle() }
            } else {
                bitmap
            }
            val out = ByteArrayOutputStream()
            scaled.compress(Bitmap.CompressFormat.JPEG, 84, out)
            val base64 = Base64.encodeToString(out.toByteArray(), Base64.NO_WRAP)
            if (scaled != bitmap) scaled.recycle() else bitmap.recycle()
            PickedImage(base64 = base64, mime = "image/jpeg")
        }.getOrNull()
        callback?.invoke(result)
    }

    override fun pickImage(onResult: (PickedImage?) -> Unit) {
        pending = onResult
        runCatching { launcher.launch("image/*") }.onFailure {
            pending = null
            onResult(null)
        }
    }

    override fun decodeImage(base64: String): ImageBitmap? = runCatching {
        val bytes = Base64.decode(base64, Base64.DEFAULT)
        BitmapFactory.decodeByteArray(bytes, 0, bytes.size)?.asImageBitmap()
    }.getOrNull()
}

/** File-backed attachments: images, arbitrary documents and local voice notes. */
class AndroidAttachmentSupport(private val activity: ComponentActivity) : AttachmentSupport {
    private val dir: File = File(activity.filesDir, "attachments").apply { mkdirs() }
    private var pendingImage: ((PickedAttachment?) -> Unit)? = null
    private var pendingFile: ((PickedAttachment?) -> Unit)? = null
    private var pendingStart: ((Boolean) -> Unit)? = null
    private var recorder: MediaRecorder? = null
    private var recordingId: String? = null
    private var recordingFile: File? = null
    private var recordingStartedAt: Long = 0L

    private fun displayName(uri: Uri, fallback: String): String = runCatching {
        activity.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
            ?.use { cursor -> if (cursor.moveToFirst()) cursor.getString(0) else null }
    }.getOrNull()?.takeIf { it.isNotBlank() } ?: fallback

    private val imageLauncher = activity.registerForActivityResult(
        ActivityResultContracts.GetContent(),
    ) { uri: Uri? ->
        val callback = pendingImage
        pendingImage = null
        if (uri == null) {
            callback?.invoke(null)
            return@registerForActivityResult
        }
        val result = runCatching {
            val bytes = activity.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                ?: return@runCatching null
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(bytes, 0, bytes.size, bounds)
            var sample = 1
            val maxDimension = maxOf(bounds.outWidth, bounds.outHeight)
            while (maxDimension / sample > 1600) sample *= 2
            val options = BitmapFactory.Options().apply { inSampleSize = sample }
            val bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.size, options)
                ?: return@runCatching null
            val scaled = if (maxOf(bitmap.width, bitmap.height) > 1600) {
                val ratio = 1600f / maxOf(bitmap.width, bitmap.height)
                Bitmap.createScaledBitmap(
                    bitmap,
                    (bitmap.width * ratio).toInt().coerceAtLeast(1),
                    (bitmap.height * ratio).toInt().coerceAtLeast(1),
                    true,
                ).also { if (it != bitmap) bitmap.recycle() }
            } else {
                bitmap
            }
            val id = UUID.randomUUID().toString()
            val file = File(dir, "$id.jpg")
            val out = ByteArrayOutputStream()
            scaled.compress(Bitmap.CompressFormat.JPEG, 84, out)
            file.writeBytes(out.toByteArray())
            if (scaled != bitmap) scaled.recycle() else bitmap.recycle()
            PickedAttachment(
                id = file.name,
                kind = AttachmentKind.IMAGE,
                fileName = displayName(uri, "image.jpg"),
                mime = "image/jpeg",
                sizeBytes = file.length(),
            )
        }.getOrNull()
        callback?.invoke(result)
    }

    override fun pickImage(onResult: (PickedAttachment?) -> Unit) {
        pendingImage = onResult
        runCatching { imageLauncher.launch("image/*") }.onFailure {
            pendingImage = null
            onResult(null)
        }
    }

    private val fileLauncher = activity.registerForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        val callback = pendingFile
        pendingFile = null
        if (uri == null) {
            callback?.invoke(null)
            return@registerForActivityResult
        }
        val result = runCatching {
            val id = UUID.randomUUID().toString()
            val file = File(dir, id)
            activity.contentResolver.openInputStream(uri)?.use { input ->
                file.outputStream().use { output -> input.copyTo(output) }
            } ?: return@runCatching null
            val name = displayName(uri, "file")
            val mime = activity.contentResolver.getType(uri)
                ?: MimeTypeMap.getSingleton().getMimeTypeFromExtension(name.substringAfterLast('.', "").lowercase())
                ?: "application/octet-stream"
            PickedAttachment(
                id = id,
                kind = if (mime.startsWith("image/")) AttachmentKind.IMAGE else AttachmentKind.FILE,
                fileName = name,
                mime = mime,
                sizeBytes = file.length(),
            )
        }.getOrNull()
        callback?.invoke(result)
    }

    override fun pickFile(onResult: (PickedAttachment?) -> Unit) {
        pendingFile = onResult
        runCatching { fileLauncher.launch(arrayOf("*/*")) }.onFailure {
            pendingFile = null
            onResult(null)
        }
    }

    private val permissionLauncher = activity.registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { granted ->
        val callback = pendingStart
        if (granted) {
            startRecorder(callback)
        } else {
            pendingStart = null
            callback?.invoke(false)
        }
    }

    override fun startRecording(onStarted: (Boolean) -> Unit) {
        if (recorder != null) {
            onStarted(false)
            return
        }
        pendingStart = onStarted
        if (ContextCompat.checkSelfPermission(activity, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        ) {
            startRecorder(onStarted)
        } else {
            runCatching { permissionLauncher.launch(Manifest.permission.RECORD_AUDIO) }.onFailure {
                pendingStart = null
                onStarted(false)
            }
        }
    }

    @Suppress("DEPRECATION")
    private fun startRecorder(onStarted: ((Boolean) -> Unit)?) {
        val started = runCatching {
            val id = UUID.randomUUID().toString()
            val file = File(dir, "$id.m4a")
            val record = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(activity)
            } else {
                MediaRecorder()
            }
            record.setAudioSource(MediaRecorder.AudioSource.MIC)
            record.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            record.setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            record.setOutputFile(file.absolutePath)
            record.prepare()
            record.start()
            recorder = record
            recordingId = id
            recordingFile = file
            recordingStartedAt = System.currentTimeMillis()
            true
        }.getOrElse {
            runCatching { recorder?.release() }
            recorder = null
            false
        }
        pendingStart = null
        onStarted?.invoke(started)
    }

    override fun stopRecording(onResult: (PickedAttachment?) -> Unit) {
        val record = recorder
        if (record == null) {
            onResult(null)
            return
        }
        val id = recordingId
        val file = recordingFile
        val duration = System.currentTimeMillis() - recordingStartedAt
        runCatching { record.stop() }
        runCatching { record.release() }
        recorder = null
        recordingId = null
        recordingFile = null
        if (id != null && file != null && file.isFile && file.length() > 0L) {
            onResult(
                PickedAttachment(
                    id = file.name,
                    kind = AttachmentKind.AUDIO,
                    fileName = "voice-note.m4a",
                    mime = "audio/mp4",
                    sizeBytes = file.length(),
                    durationMs = duration,
                ),
            )
        } else {
            file?.delete()
            onResult(null)
        }
    }

    override fun openAttachment(id: String, mime: String): Boolean = runCatching {
        val file = File(dir, id)
        if (!file.isFile) return@runCatching false
        val uri = FileProvider.getUriForFile(activity, "${activity.packageName}.fileprovider", file)
        val intent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(uri, mime.ifBlank { "*/*" })
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        activity.startActivity(intent)
        true
    }.getOrDefault(false)

    override fun loadImage(id: String): ImageBitmap? = runCatching {
        val file = File(dir, id)
        if (!file.isFile) return@runCatching null
        BitmapFactory.decodeFile(file.absolutePath)?.asImageBitmap()
    }.getOrNull()

    override fun deleteAttachment(id: String) {
        runCatching { File(dir, id).delete() }
    }
}

/** Saves/opens whole-notebook JSON backups through the system document picker. */
class AndroidBackupSupport(private val activity: ComponentActivity) : BackupSupport {
    private var pendingJson: String? = null
    private var pendingExportError: (() -> Unit)? = null
    private var pendingImport: ((String?) -> Unit)? = null
    private var pendingImportError: (() -> Unit)? = null

    private val createLauncher = activity.registerForActivityResult(
        ActivityResultContracts.CreateDocument("application/json"),
    ) { uri: Uri? ->
        val json = pendingJson
        val onError = pendingExportError
        pendingJson = null
        pendingExportError = null
        if (uri != null && json != null) {
            val written = runCatching {
                val stream = activity.contentResolver.openOutputStream(uri)
                    ?: error("No output stream")
                stream.use { it.write(json.toByteArray(Charsets.UTF_8)) }
            }.isSuccess
            if (!written) onError?.invoke()
        }
    }

    private val openLauncher = activity.registerForActivityResult(
        ActivityResultContracts.OpenDocument(),
    ) { uri: Uri? ->
        val callback = pendingImport
        val onError = pendingImportError
        pendingImport = null
        pendingImportError = null
        if (uri == null) {
            callback?.invoke(null)
            return@registerForActivityResult
        }
        val raw = runCatching {
            val stream = activity.contentResolver.openInputStream(uri)
                ?: error("No input stream")
            stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        }.getOrNull()
        if (raw == null) onError?.invoke() else callback?.invoke(raw)
    }

    override fun exportBackup(json: String, suggestedName: String, onError: () -> Unit) {
        pendingJson = json
        pendingExportError = onError
        runCatching { createLauncher.launch(suggestedName) }.onFailure {
            pendingJson = null
            pendingExportError = null
            onError()
        }
    }

    override fun importBackup(onLoaded: (String?) -> Unit, onError: () -> Unit) {
        pendingImport = onLoaded
        pendingImportError = onError
        runCatching {
            openLauncher.launch(arrayOf("application/json", "text/plain", "*/*"))
        }.onFailure {
            pendingImport = null
            pendingImportError = null
            onError()
        }
    }
}

/** Local AlarmManager reminders; no network or cloud scheduler is involved. */
class AndroidReminderScheduler(private val activity: ComponentActivity) : ReminderScheduler {
    override fun schedule(noteId: String, title: String, at: Long) {
        createReminderChannel(activity)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(activity, "android.permission.POST_NOTIFICATIONS") !=
            PackageManager.PERMISSION_GRANTED
        ) {
            runCatching {
                activity.requestPermissions(arrayOf("android.permission.POST_NOTIFICATIONS"), 1001)
            }
        }
        val alarm = activity.getSystemService(AlarmManager::class.java) ?: return
        val intent = Intent(activity, ReminderReceiver::class.java).apply {
            putExtra(EXTRA_NOTE_ID, noteId)
            putExtra(EXTRA_REMINDER_TITLE, title)
            putExtra(EXTRA_REMINDER_AT, at)
        }
        val pending = PendingIntent.getBroadcast(
            activity,
            noteId.hashCode(),
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        runCatching { alarm.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pending) }
    }

    override fun cancel(noteId: String) {
        val alarm = activity.getSystemService(AlarmManager::class.java) ?: return
        val intent = Intent(activity, ReminderReceiver::class.java)
        val pending = PendingIntent.getBroadcast(
            activity,
            noteId.hashCode(),
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE,
        ) ?: return
        alarm.cancel(pending)
        pending.cancel()
    }

    companion object {
        const val EXTRA_NOTE_ID = "note_id"
        const val EXTRA_REMINDER_TITLE = "reminder_title"
        const val EXTRA_REMINDER_AT = "reminder_at"
        const val CHANNEL_ID = "note_reminders"

        fun createReminderChannel(context: Context) {
            val manager = context.getSystemService(NotificationManager::class.java) ?: return
            if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                val channel = NotificationChannel(
                    CHANNEL_ID,
                    context.getString(R.string.reminder_channel_name),
                    NotificationManager.IMPORTANCE_DEFAULT,
                ).apply { description = context.getString(R.string.reminder_channel_description) }
                manager.createNotificationChannel(channel)
            }
        }
    }
}

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val noteId = intent.getStringExtra(AndroidReminderScheduler.EXTRA_NOTE_ID) ?: return
        val title = intent.getStringExtra(AndroidReminderScheduler.EXTRA_REMINDER_TITLE).orEmpty()
        AndroidReminderScheduler.createReminderChannel(context)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(context, "android.permission.POST_NOTIFICATIONS") !=
            PackageManager.PERMISSION_GRANTED
        ) {
            return
        }
        val openIntent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            putExtra(EXTRA_OPEN_NOTE_ID, noteId)
        }
        val contentIntent = PendingIntent.getActivity(
            context,
            noteId.hashCode(),
            openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
        )
        val notification = NotificationCompat.Builder(context, AndroidReminderScheduler.CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle(title.ifBlank { context.getString(R.string.app_name) })
            .setContentText(context.getString(R.string.reminder_notification_text))
            .setContentIntent(contentIntent)
            .setAutoCancel(true)
            .build()
        runCatching {
            NotificationManagerCompat.from(context).notify(noteId.hashCode(), notification)
        }
    }

    companion object {
        const val EXTRA_OPEN_NOTE_ID = "open_note_id"
    }
}


/** Restores scheduled local reminders after a reboot or app update. */
class ReminderBootReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val action = intent.action ?: return
        if (action != Intent.ACTION_BOOT_COMPLETED && action != Intent.ACTION_MY_PACKAGE_REPLACED) return
        AndroidReminderScheduler.createReminderChannel(context)
        runCatching { NotesWidgetProvider.update(context) }
        val notes = runCatching { NotesStore(context).load() }.getOrNull()?.notes ?: return
        val alarm = context.getSystemService(AlarmManager::class.java) ?: return
        val now = System.currentTimeMillis()
        notes.forEach { note ->
            val at = note.reminderAt
            if (at != null && !note.isTrashed && at > now) {
                val title = note.title.ifBlank { context.getString(R.string.widget_untitled) }
                val reminderIntent = Intent(context, ReminderReceiver::class.java).apply {
                    putExtra(AndroidReminderScheduler.EXTRA_NOTE_ID, note.id)
                    putExtra(AndroidReminderScheduler.EXTRA_REMINDER_TITLE, title)
                    putExtra(AndroidReminderScheduler.EXTRA_REMINDER_AT, at)
                }
                val pending = PendingIntent.getBroadcast(
                    context,
                    note.id.hashCode(),
                    reminderIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
                )
                runCatching { alarm.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pending) }
            }
        }
    }
}
