package androidx.transition;

import android.graphics.Rect;
import android.view.ViewGroup;

/* JADX INFO: compiled from: CircularPropagation.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f63556d = 3.0f;

    private static float h(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        return (float) Math.sqrt((f15 * f15) + (f14 * f14));
    }

    @Override // androidx.transition.d0
    public long c(ViewGroup viewGroup, Transition transition, g0 g0Var, g0 g0Var2) {
        int i10;
        int iRound;
        int iCenterX;
        if (g0Var == null && g0Var2 == null) {
            return 0L;
        }
        if (g0Var2 == null || e(g0Var) == 0) {
            i10 = -1;
        } else {
            g0Var = g0Var2;
            i10 = 1;
        }
        int iF = f(g0Var);
        int iG = g(g0Var);
        Rect rectM = transition.M();
        if (rectM != null) {
            iCenterX = rectM.centerX();
            iRound = rectM.centerY();
        } else {
            viewGroup.getLocationOnScreen(new int[2]);
            int iRound2 = Math.round(viewGroup.getTranslationX() + (viewGroup.getWidth() / 2) + r5[0]);
            iRound = Math.round(viewGroup.getTranslationY() + (viewGroup.getHeight() / 2) + r5[1]);
            iCenterX = iRound2;
        }
        float fH = h(iF, iG, iCenterX, iRound) / h(0.0f, 0.0f, viewGroup.getWidth(), viewGroup.getHeight());
        long jL = transition.L();
        if (jL < 0) {
            jL = 300;
        }
        return Math.round(((jL * ((long) i10)) / this.f63556d) * fH);
    }

    public void i(float f10) {
        if (f10 == 0.0f) {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
        this.f63556d = f10;
    }
}