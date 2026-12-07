package com.tencent.mmkv;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.o0;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: MMKVProcessUtil.java */
/* JADX INFO: loaded from: classes7.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f95359a = "";

    e() {
    }

    public static String a(@o0 Context context) {
        if (!TextUtils.isEmpty(f95359a)) {
            return f95359a;
        }
        String strD = d();
        f95359a = strD;
        if (!TextUtils.isEmpty(strD)) {
            return f95359a;
        }
        String strC = c();
        f95359a = strC;
        if (!TextUtils.isEmpty(strC)) {
            return f95359a;
        }
        String strB = b(context);
        f95359a = strB;
        return strB;
    }

    private static String b(@o0 Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    @o0
    private static String c() {
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            return objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    @o0
    private static String d() {
        return Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
    }
}