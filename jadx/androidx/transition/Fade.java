package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.p;

/* JADX INFO: loaded from: classes3.dex */
public class Fade extends Visibility {
    public static final int O2 = 1;
    public static final int P2 = 2;
    private static final String N2 = "Fade";
    private static final String M2 = "android:fade:transitionAlpha";

    private static class a extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f63463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f63464b = false;

        a(View view) {
            this.f63463a = view;
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
            this.f63463a.setTag(p.a.f63664j, null);
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
            this.f63463a.setTag(p.a.f63664j, Float.valueOf(this.f63463a.getVisibility() == 0 ? l0.b(this.f63463a) : 0.0f));
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            l0.f(this.f63463a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f63463a.hasOverlappingRendering() && this.f63463a.getLayerType() == 0) {
                this.f63464b = true;
                this.f63463a.setLayerType(2, null);
            }
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void s(Transition transition, boolean z10) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.f63464b) {
                this.f63463a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            l0.f(this.f63463a, 1.0f);
            l0.a(this.f63463a);
        }
    }

    public Fade(int i10) {
        X0(i10);
    }

    private Animator Y0(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        l0.f(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, l0.f63639c, f11);
        a aVar = new a(view);
        objectAnimatorOfFloat.addListener(aVar);
        T().c(aVar);
        return objectAnimatorOfFloat;
    }

    private static float Z0(g0 g0Var, float f10) {
        Float f11;
        return (g0Var == null || (f11 = (Float) g0Var.f63594a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.Visibility
    public Animator S0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        l0.c(view);
        return Y0(view, Z0(g0Var, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator U0(ViewGroup viewGroup, View view, g0 g0Var, g0 g0Var2) {
        l0.c(view);
        Animator animatorY0 = Y0(view, Z0(g0Var, 1.0f), 0.0f);
        if (animatorY0 == null) {
            l0.f(view, Z0(g0Var2, 1.0f));
        }
        return animatorY0;
    }

    @Override // androidx.transition.Transition
    public boolean e0() {
        return true;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void o(g0 g0Var) {
        super.o(g0Var);
        Float fValueOf = (Float) g0Var.f63595b.getTag(p.a.f63664j);
        if (fValueOf == null) {
            fValueOf = g0Var.f63595b.getVisibility() == 0 ? Float.valueOf(l0.b(g0Var.f63595b)) : Float.valueOf(0.0f);
        }
        g0Var.f63594a.put("android:fade:transitionAlpha", fValueOf);
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.f63685f);
        X0(androidx.core.content.res.n.k(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, P0()));
        typedArrayObtainStyledAttributes.recycle();
    }
}