package androidx.transition;

import android.annotation.SuppressLint;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi22.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.x0(22)
class t0 extends r0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f63715l = true;

    /* JADX INFO: compiled from: ViewUtilsApi22.java */
    @androidx.annotation.x0(29)
    static class a {
        private a() {
        }

        static void a(View view, int i10, int i11, int i12, int i13) {
            s0.a(view, i10, i11, i12, i13);
        }
    }

    t0() {
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void f(View view, int i10, int i11, int i12, int i13) {
        if (f63715l) {
            try {
                s0.a(view, i10, i11, i12, i13);
            } catch (NoSuchMethodError unused) {
                f63715l = false;
            }
        }
    }
}