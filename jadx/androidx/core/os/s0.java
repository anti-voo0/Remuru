package androidx.core.os;

import android.os.UserHandle;
import androidx.annotation.x0;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: UserHandleCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f43271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Constructor<UserHandle> f43272b;

    /* JADX INFO: compiled from: UserHandleCompat.java */
    @x0(24)
    private static class a {
        private a() {
        }

        static UserHandle a(int i10) {
            return UserHandle.getUserHandleForUid(i10);
        }
    }

    private s0() {
    }

    private static Method a() throws NoSuchMethodException {
        if (f43271a == null) {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("getUserId", Integer.TYPE);
            f43271a = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return f43271a;
    }

    private static Constructor<UserHandle> b() throws NoSuchMethodException {
        if (f43272b == null) {
            Constructor<UserHandle> declaredConstructor = UserHandle.class.getDeclaredConstructor(Integer.TYPE);
            f43272b = declaredConstructor;
            declaredConstructor.setAccessible(true);
        }
        return f43272b;
    }

    public static UserHandle c(int i10) {
        return a.a(i10);
    }
}