package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
/* JADX INFO: loaded from: classes2.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final WeakReference<View> f44114a;

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m2 f44115a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f44116b;

        a(m2 m2Var, View view) {
            this.f44115a = m2Var;
            this.f44116b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f44115a.a(this.f44116b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f44115a.b(this.f44116b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f44115a.c(this.f44116b);
        }
    }

    /* JADX INFO: compiled from: ViewPropertyAnimatorCompat.java */
    @androidx.annotation.x0(21)
    static class b {
        private b() {
        }

        static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.translationZ(f10);
        }

        static ViewPropertyAnimator b(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.translationZBy(f10);
        }

        static ViewPropertyAnimator c(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.z(f10);
        }

        static ViewPropertyAnimator d(ViewPropertyAnimator viewPropertyAnimator, float f10) {
            return viewPropertyAnimator.zBy(f10);
        }
    }

    l2(View view) {
        this.f44114a = new WeakReference<>(view);
    }

    private void u(View view, m2 m2Var) {
        if (m2Var != null) {
            view.animate().setListener(new a(m2Var, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public l2 A(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }

    public l2 B(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().translationYBy(f10);
        }
        return this;
    }

    public l2 C(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().translationZ(f10);
        }
        return this;
    }

    public l2 D(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().translationZBy(f10);
        }
        return this;
    }

    public l2 E(Runnable runnable) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().withEndAction(runnable);
        }
        return this;
    }

    @SuppressLint({"WrongConstant"})
    public l2 F() {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().withLayer();
        }
        return this;
    }

    public l2 G(Runnable runnable) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().withStartAction(runnable);
        }
        return this;
    }

    public l2 H(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().x(f10);
        }
        return this;
    }

    public l2 I(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().xBy(f10);
        }
        return this;
    }

    public l2 J(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().y(f10);
        }
        return this;
    }

    public l2 K(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().yBy(f10);
        }
        return this;
    }

    public l2 L(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().z(f10);
        }
        return this;
    }

    public l2 M(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().zBy(f10);
        }
        return this;
    }

    public l2 b(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public l2 c(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().alphaBy(f10);
        }
        return this;
    }

    public void d() {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public long e() {
        View view = this.f44114a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public Interpolator f() {
        View view = this.f44114a.get();
        if (view != null) {
            return (Interpolator) view.animate().getInterpolator();
        }
        return null;
    }

    public long g() {
        View view = this.f44114a.get();
        if (view != null) {
            return view.animate().getStartDelay();
        }
        return 0L;
    }

    public l2 h(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().rotation(f10);
        }
        return this;
    }

    public l2 i(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().rotationBy(f10);
        }
        return this;
    }

    public l2 j(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().rotationX(f10);
        }
        return this;
    }

    public l2 k(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().rotationXBy(f10);
        }
        return this;
    }

    public l2 l(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().rotationY(f10);
        }
        return this;
    }

    public l2 m(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().rotationYBy(f10);
        }
        return this;
    }

    public l2 n(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().scaleX(f10);
        }
        return this;
    }

    public l2 o(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().scaleXBy(f10);
        }
        return this;
    }

    public l2 p(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().scaleY(f10);
        }
        return this;
    }

    public l2 q(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().scaleYBy(f10);
        }
        return this;
    }

    public l2 r(long j10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public l2 s(Interpolator interpolator) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public l2 t(m2 m2Var) {
        View view = this.f44114a.get();
        if (view != null) {
            u(view, m2Var);
        }
        return this;
    }

    public l2 v(long j10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public l2 w(final o2 o2Var) {
        final View view = this.f44114a.get();
        if (view != null) {
            view.animate().setUpdateListener(o2Var != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.k2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    o2Var.a(view);
                }
            } : null);
        }
        return this;
    }

    public void x() {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public l2 y(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().translationX(f10);
        }
        return this;
    }

    public l2 z(float f10) {
        View view = this.f44114a.get();
        if (view != null) {
            view.animate().translationXBy(f10);
        }
        return this;
    }
}