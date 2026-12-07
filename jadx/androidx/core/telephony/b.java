package androidx.core.telephony;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.annotation.b1;
import androidx.annotation.x0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: TelephonyManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f43455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f43456b;

    /* JADX INFO: compiled from: TelephonyManagerCompat.java */
    @x0(23)
    private static class a {
        private a() {
        }

        @SuppressLint({"MissingPermission"})
        @b1("android.permission.READ_PHONE_STATE")
        static String a(TelephonyManager telephonyManager, int i10) {
            return telephonyManager.getDeviceId(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.core.telephony.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TelephonyManagerCompat.java */
    @x0(26)
    private static class C0359b {
        private C0359b() {
        }

        @SuppressLint({"MissingPermission"})
        @b1("android.permission.READ_PHONE_STATE")
        static String a(TelephonyManager telephonyManager) {
            return telephonyManager.getImei();
        }
    }

    /* JADX INFO: compiled from: TelephonyManagerCompat.java */
    @x0(30)
    private static class c {
        private c() {
        }

        static int a(TelephonyManager telephonyManager) {
            return telephonyManager.getSubscriptionId();
        }
    }

    private b() {
    }

    @SuppressLint({"MissingPermission"})
    @b1("android.permission.READ_PHONE_STATE")
    public static String a(TelephonyManager telephonyManager) {
        return telephonyManager.getImei();
    }

    @SuppressLint({"SoonBlockedPrivateApi"})
    public static int b(TelephonyManager telephonyManager) {
        if (Build.VERSION.SDK_INT >= 30) {
            return c.a(telephonyManager);
        }
        try {
            if (f43456b == null) {
                Method declaredMethod = TelephonyManager.class.getDeclaredMethod("getSubId", null);
                f43456b = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Integer num = (Integer) f43456b.invoke(telephonyManager, null);
            if (num == null || num.intValue() == -1) {
                return Integer.MAX_VALUE;
            }
            return num.intValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return Integer.MAX_VALUE;
        }
    }
}