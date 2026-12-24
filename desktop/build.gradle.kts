import org.jetbrains.compose.desktop.application.dsl.TargetFormat
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// Keep desktop packaging in step with the Android versionName so a single bump
// covers every channel.
val appVersion: String = Regex("versionName\\s*=\\s*\"([^\"]+)\"")
    .find(project.file("../app/build.gradle.kts").readText())
    ?.groupValues
    ?.get(1)
    ?: "1.3.2"

plugins {
    id("org.jetbrains.kotlin.jvm")
    id("org.jetbrains.kotlin.plugin.compose")
    id("org.jetbrains.kotlin.plugin.serialization")
    id("org.jetbrains.compose")
}

kotlin {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

sourceSets {
    main {
        kotlin {
            srcDir("src/main/kotlin")
            // Share the Android app's pure Kotlin / Compose UI sources.
            srcDir("../app/src/main/java")
            exclude(
                "com/papernotes/MainActivity.kt",
                "com/papernotes/AndroidPlatformHooks.kt",
                "com/papernotes/NotesWidgetProvider.kt",
                "com/papernotes/NoteQuickTileService.kt",
                "com/papernotes/PaperNotesApplication.kt",
                "com/papernotes/data/NotesStore.kt",
                "com/papernotes/data/settings/SharedPreferencesSettingsStorage.kt",
                "com/papernotes/ui/AppBackHandler.kt",
                "com/papernotes/ui/export/AndroidNoteSharing.kt",
                "com/papernotes/ui/theme/BundledFonts.kt",
            )
        }
    }
    test {
        kotlin {
            srcDir("src/test/kotlin")
            // Run the shared pure-Kotlin tests on the desktop JVM as well.
            srcDir("../app/src/test/java")
        }
    }
}

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    implementation(compose.materialIconsExtended)
    implementation("org.jetbrains.androidx.lifecycle:lifecycle-viewmodel:2.8.3")
    implementation("org.jetbrains.androidx.lifecycle:lifecycle-runtime-compose:2.8.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-swing:1.9.0")
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")

    testImplementation("junit:junit:4.13.2")
}

compose.desktop {
    application {
        mainClass = "com.papernotes.desktop.DesktopMainKt"
        nativeDistributions {
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb, TargetFormat.Rpm)
            packageName = "PaperNotes"
            packageVersion = appVersion
            description = "Offline notebook with lists, tables, tags, reminders, themes and fonts"
            vendor = "Paper Notes contributors"
            copyright = "© 2026 Paper Notes contributors"
            linux {
                packageName = "papernotes"
                menuGroup = "Office"
                iconFile.set(project.file("icons/icon_512.png"))
            }
            macOS {
                bundleID = "com.papernotes"
                iconFile.set(project.file("icons/icon.icns"))
            }
            windows {
                menuGroup = "Paper Notes"
                shortcut = true
                iconFile.set(project.file("icons/icon.ico"))
                perUserInstall = true
                upgradeUuid = "6f7f7d3e-4dd3-4c0f-9d1a-9c1a7b2b4e61"
            }
        }
    }
}
