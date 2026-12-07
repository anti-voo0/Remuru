package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import androidx.compose.ui.platform.c1;

/* JADX INFO: compiled from: ViewUtilsApi29.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.x0(29)
class w0 extends v0 {
    w0() {
    }

    @Override // androidx.transition.o0
    public float c(View view) {
        return view.getTransitionAlpha();
    }

    @Override // androidx.transition.r0, androidx.transition.o0
    public void e(View view, Matrix matrix) {
        view.setAnimationMatrix(matrix);
    }

    @Override // androidx.transition.t0, androidx.transition.o0
    public void f(View view, int i10, int i11, int i12, int i13) {
        view.setLeftTopRightBottom(i10, i11, i12, i13);
    }

    @Override // androidx.transition.o0
    public void g(View view, float f10) {
        view.setTransitionAlpha(f10);
    }

    @Override // androidx.transition.v0, androidx.transition.o0
    public void h(View view, int i10) {
        view.setTransitionVisibility(i10);
    }

    @Override // androidx.transition.r0, androidx.transition.o0
    public void i(View view, Matrix matrix) {
        c1.a(view, matrix);
    }

    @Override // androidx.transition.r0, androidx.transition.o0
    public void j(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}