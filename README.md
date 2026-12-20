# PIYUSH OTC AI SIGNAL BOT (Android source)

Version: 1.0 UI prototype  
Package: `com.piyush.otcaisignal`  
Expiry target: 1 minute  
Pairs: EUR/USD OTC, GBP/USD OTC, AUD/USD OTC, USD/JPY OTC, EUR/GBP OTC, EUR/JPY OTC, AUD/JPY OTC, USD/CAD OTC, NZD/USD OTC.

## What this build does
- Native Android app built with Kotlin and Jetpack Compose.
- Shows the nine selected OTC pairs and lets the user select a pair.
- Clearly displays that live market data is not connected.
- Does not place trades, request Quotex credentials, or invent CALL/PUT signals.

## Important limitation
This is the first UI/source-code build, not a functioning live AI signal service. Quotex OTC price data is not connected or verified. A signal engine cannot responsibly produce live recommendations without a reliable, permitted data feed and testing. OTC prices may be platform-specific. Do not assume ordinary forex prices represent Quotex OTC prices.

## Build an APK
1. Install Android Studio (current stable) on a computer.
2. Open this folder as an existing Gradle project.
3. Allow Android Studio to install the Android SDK (compile SDK 35) and sync Gradle.
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. The debug APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

This environment did not have Android SDK or Gradle installed, so an APK could not be compiled here. The source project is provided instead.
