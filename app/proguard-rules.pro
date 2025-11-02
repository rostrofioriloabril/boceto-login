# Add project specific ProGuard rules here.
-keep class com.pricecompare.scanner.** { *; }
-keepattributes Signature
-keepattributes *Annotation*
-dontwarn okhttp3.**
-dontwarn retrofit2.**
