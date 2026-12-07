package com.google.android.material.motion;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import androidx.activity.m;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.compose.material3.bb;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.g0;
import k5.a;

/* JADX INFO: compiled from: MaterialMainContainerBackHelper.java */
/* JADX INFO: loaded from: classes4.dex */
@c1({c1.a.LIBRARY_GROUP})
public class i extends com.google.android.material.motion.a<View> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f79836q = 0.9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f79837k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f79838l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f79839m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @q0
    private Rect f79840n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private Rect f79841o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @q0
    private float[] f79842p;

    /* JADX INFO: compiled from: MaterialMainContainerBackHelper.java */
    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f79843a;

        a(View view) {
            this.f79843a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.f79843a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public i(@o0 View view) {
        super(view);
        Resources resources = view.getResources();
        this.f79837k = resources.getDimension(a.f.f105486u0);
        this.f79838l = resources.getDimension(a.f.f105471t0);
    }

    private float[] h() {
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCornerA;
        RoundedCorner roundedCornerA2;
        RoundedCorner roundedCornerA3;
        RoundedCorner roundedCornerA4;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.f79820b.getRootWindowInsets()) == null) {
            return new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
        }
        DisplayMetrics displayMetrics = this.f79820b.getResources().getDisplayMetrics();
        int i10 = displayMetrics.widthPixels;
        int i11 = displayMetrics.heightPixels;
        int[] iArr = new int[2];
        this.f79820b.getLocationOnScreen(iArr);
        int i12 = iArr[0];
        int i13 = iArr[1];
        int width = this.f79820b.getWidth();
        int height = this.f79820b.getHeight();
        int iA = (i12 == 0 && i13 == 0 && (roundedCornerA4 = com.google.android.material.bottomsheet.a.a(rootWindowInsets, 0)) != null) ? com.google.android.material.bottomsheet.b.a(roundedCornerA4) : 0;
        int i14 = width + i12;
        int iA2 = (i14 < i10 || i13 != 0 || (roundedCornerA3 = com.google.android.material.bottomsheet.a.a(rootWindowInsets, 1)) == null) ? 0 : com.google.android.material.bottomsheet.b.a(roundedCornerA3);
        int iA3 = (i14 < i10 || i13 + height < i11 || (roundedCornerA2 = com.google.android.material.bottomsheet.a.a(rootWindowInsets, 2)) == null) ? 0 : com.google.android.material.bottomsheet.b.a(roundedCornerA2);
        int iA4 = (i12 != 0 || i13 + height < i11 || (roundedCornerA = com.google.android.material.bottomsheet.a.a(rootWindowInsets, 3)) == null) ? 0 : com.google.android.material.bottomsheet.b.a(roundedCornerA);
        float f10 = iA;
        float f11 = iA2;
        float f12 = iA3;
        float f13 = iA4;
        return new float[]{f10, f10, f11, f11, f12, f12, f13, f13};
    }

    @o0
    private ValueAnimator k(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new g(), clippableRoundedCornerLayout.a(), n());
        valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.motion.h
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                clippableRoundedCornerLayout.f((float[]) valueAnimator.getAnimatedValue());
            }
        });
        return valueAnimatorOfObject;
    }

    @o0
    private AnimatorSet l(@q0 View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.f79820b, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.f79820b, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.f79820b, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.f79820b, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new a(view));
        return animatorSet;
    }

    @x0(31)
    private int q(WindowInsets windowInsets, int i10) {
        RoundedCorner roundedCornerA = com.google.android.material.bottomsheet.a.a(windowInsets, i10);
        if (roundedCornerA != null) {
            return com.google.android.material.bottomsheet.b.a(roundedCornerA);
        }
        return 0;
    }

    private static float[] r(float[] fArr, float f10, float f11) {
        return new float[]{com.google.android.material.animation.c.a(fArr[0], f10, f11), com.google.android.material.animation.c.a(fArr[1], f10, f11), com.google.android.material.animation.c.a(fArr[2], f10, f11), com.google.android.material.animation.c.a(fArr[3], f10, f11), com.google.android.material.animation.c.a(fArr[4], f10, f11), com.google.android.material.animation.c.a(fArr[5], f10, f11), com.google.android.material.animation.c.a(fArr[6], f10, f11), com.google.android.material.animation.c.a(fArr[7], f10, f11)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float[] s(float[] fArr, float[] fArr2, float f10) {
        return new float[]{com.google.android.material.animation.c.a(fArr[0], fArr2[0], f10), com.google.android.material.animation.c.a(fArr[1], fArr2[1], f10), com.google.android.material.animation.c.a(fArr[2], fArr2[2], f10), com.google.android.material.animation.c.a(fArr[3], fArr2[3], f10), com.google.android.material.animation.c.a(fArr[4], fArr2[4], f10), com.google.android.material.animation.c.a(fArr[5], fArr2[5], f10), com.google.android.material.animation.c.a(fArr[6], fArr2[6], f10), com.google.android.material.animation.c.a(fArr[7], fArr2[7], f10)};
    }

    private void t() {
        this.f79839m = 0.0f;
        this.f79840n = null;
        this.f79841o = null;
    }

    public void i(@q0 View view) {
        if (super.b() == null) {
            return;
        }
        AnimatorSet animatorSetL = l(view);
        View view2 = this.f79820b;
        if (view2 instanceof ClippableRoundedCornerLayout) {
            animatorSetL.playTogether(k((ClippableRoundedCornerLayout) view2));
        }
        animatorSetL.setDuration(this.f79823e);
        animatorSetL.start();
        t();
    }

    public void j() {
        this.f79842p = null;
    }

    public void m(long j10, @q0 View view) {
        AnimatorSet animatorSetL = l(view);
        animatorSetL.setDuration(j10);
        animatorSetL.start();
        t();
    }

    @o0
    public float[] n() {
        if (this.f79842p == null) {
            this.f79842p = h();
        }
        return this.f79842p;
    }

    @q0
    public Rect o() {
        return this.f79841o;
    }

    @q0
    public Rect p() {
        return this.f79840n;
    }

    @m1
    public void u(float f10, @q0 View view) {
        this.f79840n = g0.e(this.f79820b, 0);
        if (view != null) {
            this.f79841o = g0.c(this.f79820b, view);
        }
        this.f79839m = f10;
    }

    public void v(@o0 m mVar, @q0 View view) {
        super.d(mVar);
        u(mVar.e(), view);
    }

    @m1
    public void w(float f10, boolean z10, float f11, float f12) {
        float fA = a(f10);
        float width = this.f79820b.getWidth();
        float height = this.f79820b.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fA2 = com.google.android.material.animation.c.a(1.0f, f79836q, fA);
        float fA3 = com.google.android.material.animation.c.a(0.0f, Math.max(0.0f, bb.a(width, f79836q, width, 2.0f) - this.f79837k), fA) * (z10 ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, bb.a(fA2, height, height, 2.0f) - this.f79837k), this.f79838l);
        float f13 = f11 - this.f79839m;
        float fA4 = com.google.android.material.animation.c.a(0.0f, fMin, Math.abs(f13) / height) * Math.signum(f13);
        if (Float.isNaN(fA2) || Float.isNaN(fA3) || Float.isNaN(fA4)) {
            return;
        }
        this.f79820b.setScaleX(fA2);
        this.f79820b.setScaleY(fA2);
        this.f79820b.setTranslationX(fA3);
        this.f79820b.setTranslationY(fA4);
        View view = this.f79820b;
        if (view instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) view).f(r(n(), f12, fA));
        }
    }

    public void x(@o0 m mVar, @q0 View view, float f10) {
        if (super.e(mVar) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        w(mVar.b(), mVar.c() == 0, mVar.e(), f10);
    }
}