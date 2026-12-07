package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: ViewUtilsApi23.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.x0(23)
class v0 extends t0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f63717m = true;

    /* JADX INFO: compiled from: ViewUtilsApi23.java */
    @androidx.annotation.x0(29)
    static class a {
        private a() {
        }

        static void a(View view, int i10) {
            view.setTransitionVisibility(i10);
        }
    }

    v0() {
    }

    @Override // androidx.transition.o0
    @SuppressLint({"NewApi"})
    public void h(View view, int i10) {
        if (Build.VERSION.SDK_INT == 28) {
            super.h(view, i10);
        } else if (f63717m) {
            try {
                view.setTransitionVisibility(i10);
            } catch (NoSuchMethodError unused) {
                f63717m = false;
            }
        }
    }
}