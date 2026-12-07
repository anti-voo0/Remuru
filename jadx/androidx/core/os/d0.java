package androidx.core.os;

import android.annotation.SuppressLint;
import android.os.Process;
import android.os.UserHandle;
import androidx.annotation.x0;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ProcessCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 {

    /* JADX INFO: compiled from: ProcessCompat.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Object f43218a = new Object();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static Method f43219b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static boolean f43220c;

        private a() {
        }

        @SuppressLint({"DiscouragedPrivateApi"})
        static boolean a(int i10) {
            try {
                synchronized (f43218a) {
                    try {
                        if (!f43220c) {
                            f43220c = true;
                            f43219b = UserHandle.class.getDeclaredMethod("isApp", Integer.TYPE);
                        }
                    } finally {
                    }
                }
                Method method = f43219b;
                if (method != null) {
                    Boolean bool = (Boolean) method.invoke(null, Integer.valueOf(i10));
                    if (bool != null) {
                        return bool.booleanValue();
                    }
                    throw new NullPointerException();
                }
            } catch (Exception e10) {
                e10.printStackTrace();
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: ProcessCompat.java */
    @x0(24)
    static class b {
        private b() {
        }

        static boolean a(int i10) {
            return Process.isApplicationUid(i10);
        }
    }

    private d0() {
    }

    public static boolean a(int i10) {
        return Process.isApplicationUid(i10);
    }
}