package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.o0;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.animation.d;
import com.google.android.material.animation.k;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f81485h = 75;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f81486i = 150;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final long f81487j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final long f81488k = 150;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final k f81489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final k f81490g;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f81491a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f81492b;

        a(boolean z10, View view) {
            this.f81491a = z10;
            this.f81492b = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f81491a) {
                return;
            }
            this.f81492b.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.f81491a) {
                this.f81492b.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.f81489f = new k(75L, 150L);
        this.f81490g = new k(0L, 150L);
    }

    private void U(@o0 View view, boolean z10, boolean z11, @o0 List<Animator> list, List<Animator.AnimatorListener> list2) {
        ObjectAnimator objectAnimatorOfFloat;
        k kVar = z10 ? this.f81489f : this.f81490g;
        if (z10) {
            if (!z11) {
                view.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        kVar.a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean L(@o0 CoordinatorLayout coordinatorLayout, @o0 View view, @o0 MotionEvent motionEvent) {
        return false;
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    @o0
    protected AnimatorSet T(@o0 View view, @o0 View view2, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        U(view2, z10, z11, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        d.a(animatorSet, arrayList);
        animatorSet.addListener(new a(z10, view2));
        return animatorSet;
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean m(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f81489f = new k(75L, 150L);
        this.f81490g = new k(0L, 150L);
    }
}