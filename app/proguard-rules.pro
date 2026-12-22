# Kotlinx serialization models are referenced reflectively by generated serializers.
-keepclassmembers class com.papernotes.data.** {
    *** Companion;
}
-keepclasseswithmembers class com.papernotes.data.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.papernotes.data.**$$serializer { *; }
