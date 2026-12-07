package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.view.View;
import androidx.compose.ui.platform.c1;

/* JADX INFO: compiled from: ViewUtilsApi21.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.x0(21)
class r0 extends o0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f63675i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static boolean f63676j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f63677k = true;

    /* JADX INFO: compiled from: ViewUtilsApi21.java */
    @androidx.annotation.x0(29)
    static class a {
        private a() {
        }

        static void a(View view, Matrix matrix) {
            p0.a(view, matrix);
        }

        static void b(View view, Matrix matrix) {
            c1.a(view, matrix);
        }

        static void c(View view, Matrix matrix) {
            q0.a(view, matrix);
        }
    }

    r0() {
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void e(View view, Matrix matrix) {
        if (f63675i) {
            try {
                p0.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f63675i = false;
            }
        }
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void i(View view, Matrix matrix) {
        if (f63676j) {
            try {
                c1.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f63676j = false;
            }
        }
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void j(View view, Matrix matrix) {
        if (f63677k) {
            try {
                q0.a(view, matrix);
            } catch (NoSuchMethodError unused) {
                f63677k = false;
            }
        }
    }
}