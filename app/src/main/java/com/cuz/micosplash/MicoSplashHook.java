package com.cuz.micosplash;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

/**
 * LSPosed module for com.xiaomi.mico.
 * Hooks com.xiaomi.mico.ad.splash.g.n() and makes it return null, so the splash-ad
 * scheduler takes the "no ad" normal callback path.
 */
public class MicoSplashHook implements IXposedHookLoadPackage {
    private static final String TAG = "MicoSplashHook";
    private static final String TARGET_PKG = "com.xiaomi.mico";
    private static final String TARGET_CLASS = "com.xiaomi.mico.ad.splash.g";
    private static final String TARGET_METHOD = "n";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam lpparam) {
        if (!TARGET_PKG.equals(lpparam.packageName)) return;
        if (lpparam.processName != null && !TARGET_PKG.equals(lpparam.processName)) return;

        try {
            Class<?> clazz = XposedHelpers.findClass(TARGET_CLASS, lpparam.classLoader);
            XposedBridge.hookAllMethods(clazz, TARGET_METHOD, new XC_MethodHook() {
                @Override
                protected void beforeHookedMethod(MethodHookParam param) {
                    // only the no-arg n(); leave other overloads (if any) untouched
                    if (param.args != null && param.args.length == 0) {
                        param.setResult(null);
                        XposedBridge.log(TAG + ": " + TARGET_CLASS + "." + TARGET_METHOD + "() -> null");
                    }
                }
            });
            XposedBridge.log(TAG + ": hooked " + TARGET_CLASS + "." + TARGET_METHOD + " (all overloads, no-arg only)");
        } catch (Throwable t) {
            XposedBridge.log(TAG + ": hook failed: " + t);
            XposedBridge.log(t);
        }
    }
}
