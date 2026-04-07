# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in HBuilderX's SDK.

# Retrofit
-keepattributes Signature
-keepattributes *Annotation*
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}

# Gson
-keep class com.google.gson.** { *; }
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer

# 微信 SDK
-keep class com.tencent.mm.opensdk.** { *; }

# 支付宝 SDK
-keep class com.alipay.sdk.** { *; }

# JSBridge
-keep class com.github.lzyzsd.jsbridge.** { *; }

# Zip4j
-keep class net.lingala.zip4j.** { *; }
