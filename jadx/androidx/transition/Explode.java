package androidx.transition;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.transition.p;

/* JADX INFO: loaded from: classes3.dex */
public class Explode extends Visibility {
    private int[] M2;
    private static final String P2 = "android:explode:screenBounds";
    private static final TimeInterpolator N2 = new DecelerateInterpolator();
    private static final TimeInterpolator O2 = new AccelerateInterpolator();

    public Explode() {
        this.M2 = new int[2];
        K0(new b());
    }

    private void O0(g0 g0Var) {
        View view = g0Var.f63595b;
        view.getLocationOnScreen(this.M2);
        int[] iArr = this.M2;
        int i10 = iArr[0];
        int i11 = iArr[1];
        g0Var.f63594a.put("android:explode:screenBounds", new Rect(i10, i11, view.getWidth() + i10, view.getHeight() + i11));
    }

    private static float Y0(float f10, float f11) {
        return (float) Math.sqrt((f11 * f11) + (f10 * f10));
    }

    private static float Z0(View view, int i10, int i11) {
        return Y0(Math.max(i10, view.getWidth() - i10), Math.max(i11, view.getHeight() - i11));
    }

    private void a1(View view, Rect rect, int[] iArr) {
        int iCenterX;
        int iCenterY;
        view.getLocationOnScreen(this.M2);
        int[] iArr2 = this.M2;
        int i10 = iArr2[0];
        int i11 = iArr2[1];
        Rect rectM = M();
        if (rectM == null) {
            iCenterX = Math.round(view.getTranslationX()) + (view.getWidth() / 2) + i10;
            iCenterY = Math.round(view.getTranslationY()) + (view.getHeight() / 2) + i11;
        } else {
            iCenterX = rectM.centerX();
            iCenterY = rectM.centerY();
        }
        float fCenterX = rect.centerX() - iCenterX;
        float fCenterY = rect.centerY() - iCenterY;
        if (fCenterX == 0.0f && fCenterY == 0.0f) {
            fCenterX = ((float) (Math.random() * 2.0d)) - 1.0f;
            fCenterY = ((float) (Math.random() * 2.0d)) - 1.0f;
        }
        float fY0 = Y0(fCenterX, fCenterY);
        float fZ0 = Z0(view, iCenterX - i10, iCenterY - i11);
        iArr[0] = Math.round((fCenterX / fY0) * fZ0);
        iArr[1] = Math.round(fZ0 * (fCenterY / fY0));
    }

    @Override // androidx.transition.Visibility
    public Animator S0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        if (g0Var2 == null) {
            return null;
        }
        Rect rect = (Rect) g0Var2.f63594a.get("android:explode:screenBounds");
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        a1(viewGroup, rect, this.M2);
        int[] iArr = this.M2;
        return i0.a(view, g0Var2, rect.left, rect.top, translationX + iArr[0], translationY + iArr[1], translationX, translationY, N2, this);
    }

    @Override // androidx.transition.Visibility
    public Animator U0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        float f10;
        float f11;
        if (g0Var == null) {
            return null;
        }
        Rect rect = (Rect) g0Var.f63594a.get("android:explode:screenBounds");
        int i10 = rect.left;
        int i11 = rect.top;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) g0Var.f63595b.getTag(p.a.f63665k);
        if (iArr != null) {
            f10 = (r7 - rect.left) + translationX;
            f11 = (r0 - rect.top) + translationY;
            rect.offsetTo(iArr[0], iArr[1]);
        } else {
            f10 = translationX;
            f11 = translationY;
        }
        a1(viewGroup, rect, this.M2);
        int[] iArr2 = this.M2;
        return i0.a(view, g0Var, i10, i11, translationX, translationY, f10 + iArr2[0], f11 + iArr2[1], O2, this);
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        return true;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void l(g0 g0Var) {
        super.l(g0Var);
        O0(g0Var);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void o(g0 g0Var) {
        super.o(g0Var);
        O0(g0Var);
    }

    public Explode(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.M2 = new int[2];
        K0(new b());
    }
}