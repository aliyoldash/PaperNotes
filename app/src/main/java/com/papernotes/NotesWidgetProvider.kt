package com.papernotes

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import com.papernotes.data.NotesStore

/** Home-screen widget showing the latest note and a quick new-note shortcut. */
class NotesWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        render(context, appWidgetManager, appWidgetIds)
    }

    companion object {
        const val ACTION_NEW_NOTE = "com.papernotes.action.NEW_NOTE"

        fun update(context: Context) {
            val manager = AppWidgetManager.getInstance(context) ?: return
            val component = ComponentName(context, NotesWidgetProvider::class.java)
            val ids = manager.getAppWidgetIds(component)
            if (ids.isNotEmpty()) render(context, manager, ids)
        }

        private fun render(context: Context, manager: AppWidgetManager, ids: IntArray) {
            val data = runCatching { NotesStore(context).load() }.getOrNull()
            val active = data?.notes?.filter { !it.isTrashed && !it.isArchived }.orEmpty()
            val latest = active.maxByOrNull { it.updatedAt }
            val title = latest?.title?.ifBlank { context.getString(R.string.widget_untitled) }
                ?: context.getString(R.string.widget_no_notes)
            val preview = latest?.preview?.ifBlank { context.getString(R.string.app_name) }
                ?: context.getString(R.string.widget_empty_hint)
            val countText = context.resources.getQuantityString(
                R.plurals.widget_notes_count,
                active.size,
                active.size,
            )
            val openIntent = Intent(context, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            }
            val openPending = PendingIntent.getActivity(
                context,
                0,
                openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            val newIntent = Intent(context, MainActivity::class.java).apply {
                action = ACTION_NEW_NOTE
                putExtra(EXTRA_NEW_NOTE, true)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
            }
            val newPending = PendingIntent.getActivity(
                context,
                1,
                newIntent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE,
            )
            ids.forEach { widgetId ->
                val views = RemoteViews(context.packageName, R.layout.widget_paper_notes)
                views.setTextViewText(R.id.widget_title, title)
                views.setTextViewText(R.id.widget_preview, preview)
                views.setTextViewText(R.id.widget_count, countText)
                views.setOnClickPendingIntent(R.id.widget_root, openPending)
                views.setOnClickPendingIntent(R.id.widget_new_note, newPending)
                manager.updateAppWidget(widgetId, views)
            }
        }
    }
}

const val EXTRA_NEW_NOTE = "new_note"
