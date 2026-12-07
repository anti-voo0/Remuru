package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: compiled from: WindowCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f44189a = 8;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f44190b = 9;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f44191c = 10;

    /* JADX INFO: compiled from: WindowCompat.java */
    static class a {
        private a() {
        }

        static void a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* JADX INFO: compiled from: WindowCompat.java */
    @androidx.annotation.x0(28)
    static class b {
        private b() {
        }

        static <T> T a(Window window, int i10) {
            return (T) window.requireViewById(i10);
        }
    }

    /* JADX INFO: compiled from: WindowCompat.java */
    @androidx.annotation.x0(30)
    static class c {
        private c() {
        }

        static void a(Window window, boolean z10) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z10 ? systemUiVisibility & (-257) : systemUiVisibility | 256);
            window.setDecorFitsSystemWindows(z10);
        }
    }

    /* JADX INFO: compiled from: WindowCompat.java */
    @androidx.annotation.x0(35)
    static class d {
        private d() {
        }

        static void a(Window window, boolean z10) {
            window.setDecorFitsSystemWindows(z10);
        }
    }

    private q2() {
    }

    public static r4 a(Window window, View view) {
        return new r4(window, view);
    }

    public static <T extends View> T b(Window window, @androidx.annotation.d0 int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) b.a(window, i10);
        }
        T t10 = (T) window.findViewById(i10);
        if (t10 != null) {
            return t10;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Window");
    }

    public static void c(Window window, boolean z10) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            d.a(window, z10);
        } else if (i10 >= 30) {
            c.a(window, z10);
        } else {
            a.a(window, z10);
        }
    }
}