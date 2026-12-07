package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.Transition;
import androidx.transition.p;

/* JADX INFO: loaded from: classes3.dex */
public class ChangeClipBounds extends Transition {
    private static final String G2 = "android:clipBounds:bounds";
    private static final String F2 = "android:clipBounds:clip";
    private static final String[] H2 = {"android:clipBounds:clip"};
    static final Rect I2 = new Rect();

    private static class a extends AnimatorListenerAdapter implements Transition.j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Rect f63432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Rect f63433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f63434c;

        a(View view, Rect rect, Rect rect2) {
            this.f63434c = view;
            this.f63432a = rect;
            this.f63433b = rect2;
        }

        @Override // androidx.transition.Transition.j
        public void b(Transition transition) {
            this.f63434c.setClipBounds((Rect) this.f63434c.getTag(p.a.f63660f));
            this.f63434c.setTag(p.a.f63660f, null);
        }

        @Override // androidx.transition.Transition.j
        public void k(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void l(Transition transition) {
            Rect clipBounds = this.f63434c.getClipBounds();
            if (clipBounds == null) {
                clipBounds = ChangeClipBounds.I2;
            }
            this.f63434c.setTag(p.a.f63660f, clipBounds);
            this.f63434c.setClipBounds(this.f63433b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // androidx.transition.Transition.j
        public void p(Transition transition) {
        }

        @Override // androidx.transition.Transition.j
        public void r(Transition transition) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                this.f63434c.setClipBounds(this.f63432a);
            } else {
                this.f63434c.setClipBounds(this.f63433b);
            }
        }
    }

    public ChangeClipBounds() {
    }

    private void O0(g0 g0Var, boolean z10) {
        View view = g0Var.f63595b;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z10 ? (Rect) view.getTag(p.a.f63660f) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != I2 ? clipBounds : null;
        g0Var.f63594a.put("android:clipBounds:clip", rect);
        if (rect == null) {
            g0Var.f63594a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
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
        O0(g0Var, false);
    }

    @Override // androidx.transition.Transition
    public void o(g0 g0Var) {
        O0(g0Var, true);
    }

    @Override // androidx.transition.Transition
    public Animator s(ViewGroup viewGroup, g0 g0Var, g0 g0Var2) {
        if (g0Var == null || g0Var2 == null || !g0Var.f63594a.containsKey("android:clipBounds:clip") || !g0Var2.f63594a.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) g0Var.f63594a.get("android:clipBounds:clip");
        Rect rect2 = (Rect) g0Var2.f63594a.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) g0Var.f63594a.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) g0Var2.f63594a.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        g0Var2.f63595b.setClipBounds(rect);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(g0Var2.f63595b, (Property<View, V>) l0.f63640d, (TypeEvaluator) new q(new Rect()), (Object[]) new Rect[]{rect3, rect4});
        a aVar = new a(g0Var2.f63595b, rect, rect2);
        objectAnimatorOfObject.addListener(aVar);
        c(aVar);
        return objectAnimatorOfObject;
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}