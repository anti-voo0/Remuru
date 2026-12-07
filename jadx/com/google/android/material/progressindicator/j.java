package com.google.android.material.progressindicator;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Property;
import androidx.annotation.g0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x;
import androidx.vectordrawable.graphics.drawable.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class j extends Drawable implements androidx.vectordrawable.graphics.drawable.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f80163q = -1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final boolean f80164r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f80165s = 500;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Property<j, Float> f80166t = new c(Float.class, "growFraction");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f80167a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.material.progressindicator.c f80168b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ValueAnimator f80170d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ValueAnimator f80171e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f80172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f80173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f80174h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List<b.a> f80176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b.a f80177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f80178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f80179m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @g0(from = 0, to = 255)
    private int f80181o;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f80175i = -1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final Paint f80180n = new Paint();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @o0
    Rect f80182p = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    com.google.android.material.progressindicator.a f80169c = new com.google.android.material.progressindicator.a();

    /* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            j.this.i();
        }
    }

    /* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            j.super.setVisible(false, false);
            j.this.h();
        }
    }

    /* JADX INFO: compiled from: DrawableWithAnimatedVisibilityChange.java */
    class c extends Property<j, Float> {
        c(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(j jVar) {
            return Float.valueOf(jVar.k());
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(j jVar, Float f10) {
            jVar.s(f10.floatValue());
        }
    }

    j(@o0 Context context, @o0 com.google.android.material.progressindicator.c cVar) {
        this.f80167a = context;
        this.f80168b = cVar;
        setAlpha(255);
    }

    private void g(@o0 ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f80178l;
        this.f80178l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.cancel();
        }
        this.f80178l = z10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        b.a aVar = this.f80177k;
        if (aVar != null) {
            aVar.b(this);
        }
        List<b.a> list = this.f80176j;
        if (list == null || this.f80178l) {
            return;
        }
        Iterator<b.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        b.a aVar = this.f80177k;
        if (aVar != null) {
            aVar.c(this);
        }
        List<b.a> list = this.f80176j;
        if (list == null || this.f80178l) {
            return;
        }
        Iterator<b.a> it = list.iterator();
        while (it.hasNext()) {
            it.next().c(this);
        }
    }

    private void j(@o0 ValueAnimator... valueAnimatorArr) {
        boolean z10 = this.f80178l;
        this.f80178l = true;
        for (ValueAnimator valueAnimator : valueAnimatorArr) {
            valueAnimator.end();
        }
        this.f80178l = z10;
    }

    private boolean o() {
        return this instanceof i;
    }

    private void r() {
        if (this.f80170d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f80166t, 0.0f, 1.0f);
            this.f80170d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f80170d.setInterpolator(com.google.android.material.animation.c.f77798b);
            y(this.f80170d);
        }
        if (this.f80171e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f80166t, 1.0f, 0.0f);
            this.f80171e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f80171e.setInterpolator(com.google.android.material.animation.c.f77798b);
            t(this.f80171e);
        }
    }

    private void t(@o0 ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f80171e;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
        }
        this.f80171e = valueAnimator;
        valueAnimator.addListener(new b());
    }

    private void y(@o0 ValueAnimator valueAnimator) {
        ValueAnimator valueAnimator2 = this.f80170d;
        if (valueAnimator2 != null && valueAnimator2.isRunning()) {
            throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
        }
        this.f80170d = valueAnimator;
        valueAnimator.addListener(new a());
    }

    boolean A(boolean z10, boolean z11, boolean z12) {
        r();
        if (isVisible() || z10) {
            ValueAnimator valueAnimator = z10 ? this.f80170d : this.f80171e;
            ValueAnimator valueAnimator2 = z10 ? this.f80171e : this.f80170d;
            if (!z12) {
                if (valueAnimator2.isRunning()) {
                    g(valueAnimator2);
                }
                if (valueAnimator.isRunning()) {
                    valueAnimator.end();
                } else {
                    j(valueAnimator);
                }
                return super.setVisible(z10, false);
            }
            if (!valueAnimator.isRunning()) {
                boolean z13 = !z10 || super.setVisible(z10, false);
                if (!(z10 ? this.f80168b.d() : this.f80168b.c())) {
                    j(valueAnimator);
                    return z13;
                }
                if (z11 || !valueAnimator.isPaused()) {
                    valueAnimator.start();
                    return z13;
                }
                valueAnimator.resume();
                return z13;
            }
        }
        return false;
    }

    public boolean b(@o0 b.a aVar) {
        List<b.a> list = this.f80176j;
        if (list == null || !list.contains(aVar)) {
            return false;
        }
        this.f80176j.remove(aVar);
        if (!this.f80176j.isEmpty()) {
            return true;
        }
        this.f80176j = null;
        return true;
    }

    public void c(@o0 b.a aVar) {
        if (this.f80176j == null) {
            this.f80176j = new ArrayList();
        }
        if (this.f80176j.contains(aVar)) {
            return;
        }
        this.f80176j.add(aVar);
    }

    public void d() {
        this.f80176j.clear();
        this.f80176j = null;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f80181o;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public boolean isRunning() {
        return q() || p();
    }

    float k() {
        if (this.f80168b.d() || this.f80168b.c()) {
            return (this.f80173g || this.f80172f) ? this.f80174h : this.f80179m;
        }
        return 1.0f;
    }

    @o0
    ValueAnimator l() {
        return this.f80171e;
    }

    float m() {
        float f10 = this.f80175i;
        if (f10 > 0.0f) {
            return f10;
        }
        boolean z10 = this instanceof i;
        if (this.f80168b.b(z10) && this.f80168b.f80086m != 0) {
            float fA = this.f80169c.a(this.f80167a.getContentResolver());
            if (fA > 0.0f) {
                float fUptimeMillis = (SystemClock.uptimeMillis() % ((long) r0)) / ((int) ((((z10 ? this.f80168b.f80083j : this.f80168b.f80084k) * 1000.0f) / this.f80168b.f80086m) * fA));
                return fUptimeMillis < 0.0f ? (fUptimeMillis % 1.0f) + 1.0f : fUptimeMillis;
            }
        }
        return 0.0f;
    }

    public boolean n() {
        return z(false, false, false);
    }

    public boolean p() {
        ValueAnimator valueAnimator = this.f80171e;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f80173g;
    }

    public boolean q() {
        ValueAnimator valueAnimator = this.f80170d;
        return (valueAnimator != null && valueAnimator.isRunning()) || this.f80172f;
    }

    void s(@x(from = 0.0d, to = 1.0d) float f10) {
        if (this.f80179m != f10) {
            this.f80179m = f10;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@g0(from = 0, to = 255) int i10) {
        this.f80181o = i10;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@q0 ColorFilter colorFilter) {
        this.f80180n.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return z(z10, z11, true);
    }

    public void start() {
        A(true, true, false);
    }

    public void stop() {
        A(false, true, false);
    }

    void u(@o0 b.a aVar) {
        this.f80177k = aVar;
    }

    @m1
    void v(boolean z10, @x(from = 0.0d, to = 1.0d) float f10) {
        this.f80173g = z10;
        this.f80174h = f10;
    }

    @m1
    void w(@x(from = 0.0d, to = 1.0d) float f10) {
        this.f80175i = f10;
    }

    @m1
    void x(boolean z10, @x(from = 0.0d, to = 1.0d) float f10) {
        this.f80172f = z10;
        this.f80174h = f10;
    }

    public boolean z(boolean z10, boolean z11, boolean z12) {
        return A(z10, z11, z12 && this.f80169c.a(this.f80167a.getContentResolver()) > 0.0f);
    }
}