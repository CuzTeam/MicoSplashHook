# MicoSplashHook

LSPosed / Xposed module for `com.xiaomi.mico` (小爱同学): hooks
`com.xiaomi.mico.ad.splash.g.n()` and makes it return `null`, so the splash-ad
scheduler takes the "no ad" normal callback path.

## What it does

- Scope: `com.xiaomi.mico` (main process only)
- Hooks every overload of `com.xiaomi.mico.ad.splash.g.n`, but only applies to the
  no-arg `n()`: `beforeHookedMethod` → `param.setResult(null)` (original body skipped).
- Logs via `XposedBridge.log` with tag `MicoSplashHook` (check LSPosed log).

## Install

1. Install `app-debug.apk` (or build your own), enable **MicoSplashHook** in LSPosed.
2. Scope: `com.xiaomi.mico`.
3. Force-stop and reopen `com.xiaomi.mico`.

## Build

```sh
JAVA_HOME=/Library/Java/JavaVirtualMachines/zulu-25.jdk/Contents/Home ./gradlew assembleDebug
# -> app/build/outputs/apk/debug/app-debug.apk
```

(GraalVM JDKs fail `JdkImageTransform` jlink step — use a non-Graal JDK like Zulu.)

Requires Android SDK platform 37 (`local.properties`: `sdk.dir=...`) and the
official Xposed API (`de.robv.android.xposed:api:82`, repo `https://api.xposed.info/`).
