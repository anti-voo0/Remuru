package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewGroupUtils.java */
/* JADX INFO: loaded from: classes3.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f63633a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f63634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f63635c;

    /* JADX INFO: compiled from: ViewGroupUtils.java */
    @androidx.annotation.x0(29)
    static class a {
        private a() {
        }

        static int a(ViewGroup viewGroup, int i10) {
            return viewGroup.getChildDrawingOrder(i10);
        }

        static void b(ViewGroup viewGroup, boolean z10) {
            viewGroup.suppressLayout(z10);
        }
    }

    private k0() {
    }

    static int a(ViewGroup viewGroup, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return a.a(viewGroup, i10);
        }
        if (!f63635c) {
            try {
                Class cls = Integer.TYPE;
                Method declaredMethod = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", cls, cls);
                f63634b = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException unused) {
            }
            f63635c = true;
        }
        Method method = f63634b;
        if (method != null) {
            try {
                return ((Integer) method.invoke(viewGroup, Integer.valueOf(viewGroup.getChildCount()), Integer.valueOf(i10))).intValue();
            } catch (IllegalAccessException | InvocationTargetException unused2) {
            }
        }
        return i10;
    }

    @SuppressLint({"NewApi"})
    private static void b(ViewGroup viewGroup, boolean z10) {
        if (f63633a) {
            try {
                a.b(viewGroup, z10);
            } catch (NoSuchMethodError unused) {
                f63633a = false;
            }
        }
    }

    static void c(ViewGroup viewGroup, boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.b(viewGroup, z10);
        } else {
            b(viewGroup, z10);
        }
    }
}