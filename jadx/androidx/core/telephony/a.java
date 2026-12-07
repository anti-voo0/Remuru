package androidx.core.telephony;

import android.os.Build;
import android.telephony.SubscriptionManager;
import androidx.annotation.x0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: SubscriptionManagerCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@x0(22)
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f43454a;

    /* JADX INFO: renamed from: androidx.core.telephony.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SubscriptionManagerCompat.java */
    @x0(29)
    private static class C0358a {
        private C0358a() {
        }

        static int a(int i10) {
            return SubscriptionManager.getSlotIndex(i10);
        }
    }

    private a() {
    }

    public static int a(int i10) {
        if (i10 == -1) {
            return -1;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return C0358a.a(i10);
        }
        try {
            if (f43454a == null) {
                Method declaredMethod = SubscriptionManager.class.getDeclaredMethod("getSlotIndex", Integer.TYPE);
                f43454a = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            Integer num = (Integer) f43454a.invoke(null, Integer.valueOf(i10));
            if (num != null) {
                return num.intValue();
            }
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        return -1;
    }
}