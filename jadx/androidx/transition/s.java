package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: SidePropagation.java */
/* JADX INFO: loaded from: classes3.dex */
public class s extends x0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f63678d = 3.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f63679e = 80;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int h(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = this.f63679e;
        if (i18 == 8388611) {
            i18 = view.getLayoutDirection() == 1 ? 5 : 3;
        } else if (i18 == 8388613) {
            if (view.getLayoutDirection() == 1) {
            }
        }
        if (i18 == 3) {
            return Math.abs(i13 - i11) + (i16 - i10);
        }
        if (i18 == 5) {
            return Math.abs(i13 - i11) + (i10 - i14);
        }
        if (i18 == 48) {
            return Math.abs(i12 - i10) + (i17 - i11);
        }
        if (i18 != 80) {
            return 0;
        }
        return Math.abs(i12 - i10) + (i11 - i15);
    }

    private int i(ViewGroup viewGroup) {
        int i10 = this.f63679e;
        return (i10 == 3 || i10 == 5 || i10 == 8388611 || i10 == 8388613) ? viewGroup.getWidth() : viewGroup.getHeight();
    }

    @Override // androidx.transition.d0
    public long c(ViewGroup viewGroup, Transition transition, g0 g0Var, g0 g0Var2) {
        int i10;
        int i11;
        int iCenterY;
        int i12;
        ViewGroup viewGroup2;
        int i13;
        int i14;
        int i15;
        g0 g0Var3 = g0Var;
        if (g0Var3 == null && g0Var2 == null) {
            return 0L;
        }
        Rect rectM = transition.M();
        if (g0Var2 == null || e(g0Var3) == 0) {
            i10 = -1;
        } else {
            g0Var3 = g0Var2;
            i10 = 1;
        }
        int iF = f(g0Var3);
        int iG = g(g0Var3);
        int[] iArr = new int[2];
        viewGroup.getLocationOnScreen(iArr);
        int iRound = Math.round(viewGroup.getTranslationX()) + iArr[0];
        int iRound2 = Math.round(viewGroup.getTranslationY()) + iArr[1];
        int width = viewGroup.getWidth() + iRound;
        int height = viewGroup.getHeight() + iRound2;
        if (rectM != null) {
            int iCenterX = rectM.centerX();
            i12 = iG;
            viewGroup2 = viewGroup;
            i13 = iRound2;
            i14 = iRound;
            i15 = height;
            iCenterY = rectM.centerY();
            i11 = iCenterX;
        } else {
            i11 = (iRound + width) / 2;
            iCenterY = (iRound2 + height) / 2;
            i12 = iG;
            viewGroup2 = viewGroup;
            i13 = iRound2;
            i14 = iRound;
            i15 = height;
        }
        float fH = h(viewGroup2, iF, i12, i11, iCenterY, i14, i13, width, i15) / i(viewGroup);
        long jL = transition.L();
        if (jL < 0) {
            jL = 300;
        }
        return Math.round(((jL * ((long) i10)) / this.f63678d) * fH);
    }

    public void j(float f10) {
        if (f10 == 0.0f) {
            throw new IllegalArgumentException("propagationSpeed may not be 0");
        }
        this.f63678d = f10;
    }

    public void k(int i10) {
        this.f63679e = i10;
    }
}