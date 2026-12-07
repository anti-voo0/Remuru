package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.Transition;
import androidx.transition.p;

/* JADX INFO: compiled from: TranslationAnimationCreator.java */
/* JADX INFO: loaded from: classes3.dex */
class i0 {
    private i0() {
    }

    static Animator a(View view, g0 g0Var, int i10, int i11, float f10, float f11, float f12, float f13, TimeInterpolator timeInterpolator, Transition transition) {
        float f14;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) g0Var.f63595b.getTag(p.a.f63665k)) != null) {
            f10 = (r5[0] - i10) + translationX;
            f14 = (r5[1] - i11) + translationY;
        } else {
            f14 = f11;
        }
        view.setTranslationX(f10);
        view.setTranslationY(f14);
        if (f10 == f12 && f14 == f13) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f10, f12), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f14, f13));
        a aVar = new a(view, g0Var.f63595b, translationX, translationY);
        transition.c(aVar);
        objectAnimatorOfPropertyValuesHolder.addListener(aVar);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: compiled from: TranslationAnimationCreator.java */
    private static class a extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f63616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f63617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int[] f63618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f63619d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f63620e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f63621f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final float f63622g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f63623h;

        a(View view, View view2, float f10, float f11) {
            this.f63617b = view;
            this.f63616a = view2;
            this.f63621f = f10;
            this.f63622g = f11;
            int[] iArr = (int[]) view2.getTag(p.a.f63665k);
            this.f63618c = iArr;
            if (iArr != null) {
                view2.setTag(p.a.f63665k, null);
            }
        }

        private void a() {
            if (this.f63618c == null) {
                this.f63618c = new int[2];
            }
            this.f63617b.getLocationOnScreen(this.f63618c);
            this.f63616a.setTag(p.a.f63665k, this.f63618c);
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
            this.f63617b.setTranslationX(this.f63619d);
            this.f63617b.setTranslationY(this.f63620e);
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
            a();
            this.f63619d = this.f63617b.getTranslationX();
            this.f63620e = this.f63617b.getTranslationY();
            this.f63617b.setTranslationX(this.f63621f);
            this.f63617b.setTranslationY(this.f63622g);
        }

        @Override // androidx.transition.Transition.j
        public void n(Transition transition, boolean z10) {
            if (this.f63623h) {
                return;
            }
            this.f63616a.setTag(p.a.f63665k, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f63623h = true;
            this.f63617b.setTranslationX(this.f63621f);
            this.f63617b.setTranslationY(this.f63622g);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            this.f63617b.setTranslationX(this.f63621f);
            this.f63617b.setTranslationY(this.f63622g);
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
            n(transition, false);
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
            this.f63623h = true;
            this.f63617b.setTranslationX(this.f63621f);
            this.f63617b.setTranslationY(this.f63622g);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }
    }
}