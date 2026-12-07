package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.c1;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
public class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f2902a = "ViewUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f2903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Method f2904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.c1({c1.a.LIBRARY})
    @androidx.annotation.k(api = 27)
    static final boolean f2905d;

    /* JADX INFO: compiled from: ViewUtils.java */
    @androidx.annotation.x0(29)
    static class a {
        private a() {
        }

        @androidx.annotation.u
        static void a(@androidx.annotation.o0 View view, @androidx.annotation.o0 Rect rect, @androidx.annotation.o0 Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        f2905d = Build.VERSION.SDK_INT >= 27;
    }

    private k2() {
    }

    public static void a(@androidx.annotation.o0 View view, @androidx.annotation.o0 Rect rect, @androidx.annotation.o0 Rect rect2) {
        if (Build.VERSION.SDK_INT >= 29) {
            a.a(view, rect, rect2);
            return;
        }
        if (!f2903b) {
            f2903b = true;
            try {
                Method declaredMethod = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                f2904c = declaredMethod;
                if (!declaredMethod.isAccessible()) {
                    f2904c.setAccessible(true);
                }
            } catch (NoSuchMethodException unused) {
            }
        }
        Method method = f2904c;
        if (method != null) {
            try {
                method.invoke(view, rect, rect2);
            } catch (Exception unused2) {
            }
        }
    }

    public static boolean b(View view) {
        return view.getLayoutDirection() == 1;
    }

    @SuppressLint({"BanUncheckedReflection"})
    public static void c(View view) {
        try {
            Method method = view.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(view, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
    }
}