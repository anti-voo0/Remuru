package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeScroll extends Transition {
    private static final String G2 = "android:changeScroll:y";
    private static final String F2 = "android:changeScroll:x";
    private static final String[] H2 = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll() {
    }

    private void O0(g0 g0Var) {
        g0Var.f63594a.put("android:changeScroll:x", Integer.valueOf(g0Var.f63595b.getScrollX()));
        g0Var.f63594a.put("android:changeScroll:y", Integer.valueOf(g0Var.f63595b.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public String[] b0() {
        return H2;
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        return true;
    }

    @Override // androidx.transition.Transition
    public void l(g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        O0(g0Var);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (g0Var == null || g0Var2 == null) {
            return null;
        }
        View view = g0Var2.f63595b;
        int iIntValue = ((Integer) g0Var.f63594a.get("android:changeScroll:x")).intValue();
        int iIntValue2 = ((Integer) g0Var2.f63594a.get("android:changeScroll:x")).intValue();
        int iIntValue3 = ((Integer) g0Var.f63594a.get("android:changeScroll:y")).intValue();
        int iIntValue4 = ((Integer) g0Var2.f63594a.get("android:changeScroll:y")).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return f0.c(objectAnimatorOfInt, objectAnimatorOfInt2);
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}