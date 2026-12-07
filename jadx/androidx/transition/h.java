package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: GhostViewPlatform.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.x0(21)
class h implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f63597b = "GhostViewApi21";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Class<?> f63598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f63599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Method f63600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f63601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Method f63602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f63603h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f63604a;

    private h(View view) {
        this.f63604a = view;
    }

    @SuppressLint({"BanUncheckedReflection"})
    static f b(View view, ViewGroup viewGroup, Matrix matrix) {
        c();
        Method method = f63600e;
        if (method != null) {
            try {
                return new h((View) method.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
        return null;
    }

    private static void c() {
        if (f63601f) {
            return;
        }
        try {
            d();
            Method declaredMethod = f63598c.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
            f63600e = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        f63601f = true;
    }

    private static void d() {
        if (f63599d) {
            return;
        }
        try {
            f63598c = Class.forName("android.view.GhostView");
        } catch (ClassNotFoundException unused) {
        }
        f63599d = true;
    }

    private static void e() {
        if (f63603h) {
            return;
        }
        try {
            d();
            Method declaredMethod = f63598c.getDeclaredMethod("removeGhost", View.class);
            f63602g = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        f63603h = true;
    }

    @SuppressLint({"BanUncheckedReflection"})
    static void f(View view) {
        e();
        Method method = f63602g;
        if (method != null) {
            try {
                method.invoke(null, view);
            } catch (IllegalAccessException unused) {
            } catch (InvocationTargetException e10) {
                throw new RuntimeException(e10.getCause());
            }
        }
    }

    @Override // androidx.transition.f
    public void a(ViewGroup viewGroup, View view) {
    }

    @Override // androidx.transition.f
    public void setVisibility(int i10) {
        this.f63604a.setVisibility(i10);
    }
}