package com.airbnb.lottie.utils;

import android.view.Choreographer;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.q0;
import androidx.annotation.x;

/* JADX INFO: compiled from: LottieValueAnimator.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends a implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @q0
    private com.airbnb.lottie.k f70796l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f70788d = 1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70789e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f70790f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f70791g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f70792h = 0.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f70793i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f70794j = -2.1474836E9f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f70795k = 2.1474836E9f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @m1
    protected boolean f70797m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f70798n = false;

    private void G() {
        if (this.f70796l == null) {
            return;
        }
        float f10 = this.f70792h;
        if (f10 < this.f70794j || f10 > this.f70795k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f70794j), Float.valueOf(this.f70795k), Float.valueOf(this.f70792h)));
        }
    }

    private float l() {
        com.airbnb.lottie.k kVar = this.f70796l;
        if (kVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / kVar.i()) / Math.abs(this.f70788d);
    }

    private boolean p() {
        return o() < 0.0f;
    }

    public void A(float f10) {
        B(this.f70794j, f10);
    }

    public void B(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        com.airbnb.lottie.k kVar = this.f70796l;
        float fR = kVar == null ? -3.4028235E38f : kVar.r();
        com.airbnb.lottie.k kVar2 = this.f70796l;
        float f12 = kVar2 == null ? Float.MAX_VALUE : kVar2.f();
        float fC = i.c(f10, fR, f12);
        float fC2 = i.c(f11, fR, f12);
        if (fC == this.f70794j && fC2 == this.f70795k) {
            return;
        }
        this.f70794j = fC;
        this.f70795k = fC2;
        y((int) i.c(this.f70792h, fC, fC2));
    }

    public void C(int i10) {
        B(i10, (int) this.f70795k);
    }

    public void D(float f10) {
        this.f70788d = f10;
    }

    public void E(boolean z10) {
        this.f70798n = z10;
    }

    @Override // com.airbnb.lottie.utils.a
    void a() {
        super.a();
        b(p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @l0
    public void cancel() {
        a();
        t();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        s();
        if (this.f70796l == null || !isRunning()) {
            return;
        }
        com.airbnb.lottie.f.b("LottieValueAnimator#doFrame");
        float fL = (this.f70790f != 0 ? j10 - r1 : 0L) / l();
        float f10 = this.f70791g;
        if (p()) {
            fL = -fL;
        }
        float f11 = f10 + fL;
        boolean zE = i.e(f11, n(), m());
        float f12 = this.f70791g;
        float fC = i.c(f11, n(), m());
        this.f70791g = fC;
        if (this.f70798n) {
            fC = (float) Math.floor(fC);
        }
        this.f70792h = fC;
        this.f70790f = j10;
        if (!this.f70798n || this.f70791g != f12) {
            g();
        }
        if (!zE) {
            if (getRepeatCount() == -1 || this.f70793i < getRepeatCount()) {
                d();
                this.f70793i++;
                if (getRepeatMode() == 2) {
                    this.f70789e = !this.f70789e;
                    w();
                } else {
                    float fM = p() ? m() : n();
                    this.f70791g = fM;
                    this.f70792h = fM;
                }
                this.f70790f = j10;
            } else {
                float fN = this.f70788d < 0.0f ? n() : m();
                this.f70791g = fN;
                this.f70792h = fN;
                t();
                b(p());
            }
        }
        G();
        com.airbnb.lottie.f.c("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    @x(from = 0.0d, to = 1.0d)
    public float getAnimatedFraction() {
        float fN;
        float fM;
        float fN2;
        if (this.f70796l == null) {
            return 0.0f;
        }
        if (p()) {
            fN = m() - this.f70792h;
            fM = m();
            fN2 = n();
        } else {
            fN = this.f70792h - n();
            fM = m();
            fN2 = n();
        }
        return fN / (fM - fN2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(j());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        com.airbnb.lottie.k kVar = this.f70796l;
        if (kVar == null) {
            return 0L;
        }
        return (long) kVar.d();
    }

    public void h() {
        this.f70796l = null;
        this.f70794j = -2.1474836E9f;
        this.f70795k = 2.1474836E9f;
    }

    @l0
    public void i() {
        t();
        b(p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f70797m;
    }

    @x(from = 0.0d, to = 1.0d)
    public float j() {
        com.airbnb.lottie.k kVar = this.f70796l;
        if (kVar == null) {
            return 0.0f;
        }
        return (this.f70792h - kVar.r()) / (this.f70796l.f() - this.f70796l.r());
    }

    public float k() {
        return this.f70792h;
    }

    public float m() {
        com.airbnb.lottie.k kVar = this.f70796l;
        if (kVar == null) {
            return 0.0f;
        }
        float f10 = this.f70795k;
        return f10 == 2.1474836E9f ? kVar.f() : f10;
    }

    public float n() {
        com.airbnb.lottie.k kVar = this.f70796l;
        if (kVar == null) {
            return 0.0f;
        }
        float f10 = this.f70794j;
        return f10 == -2.1474836E9f ? kVar.r() : f10;
    }

    public float o() {
        return this.f70788d;
    }

    @l0
    public void q() {
        t();
        c();
    }

    @l0
    public void r() {
        this.f70797m = true;
        f(p());
        y((int) (p() ? m() : n()));
        this.f70790f = 0L;
        this.f70793i = 0;
        s();
    }

    protected void s() {
        if (isRunning()) {
            u(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f70789e) {
            return;
        }
        this.f70789e = false;
        w();
    }

    @l0
    protected void t() {
        u(true);
    }

    @l0
    protected void u(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f70797m = false;
        }
    }

    @l0
    public void v() {
        this.f70797m = true;
        s();
        this.f70790f = 0L;
        if (p() && k() == n()) {
            y(m());
        } else if (!p() && k() == m()) {
            y(n());
        }
        e();
    }

    public void w() {
        D(-o());
    }

    public void x(com.airbnb.lottie.k kVar) {
        boolean z10 = this.f70796l == null;
        this.f70796l = kVar;
        if (z10) {
            B(Math.max(this.f70794j, kVar.r()), Math.min(this.f70795k, kVar.f()));
        } else {
            B((int) kVar.r(), (int) kVar.f());
        }
        float f10 = this.f70792h;
        this.f70792h = 0.0f;
        this.f70791g = 0.0f;
        y((int) f10);
        g();
    }

    public void y(float f10) {
        if (this.f70791g == f10) {
            return;
        }
        float fC = i.c(f10, n(), m());
        this.f70791g = fC;
        if (this.f70798n) {
            fC = (float) Math.floor(fC);
        }
        this.f70792h = fC;
        this.f70790f = 0L;
        g();
    }
}