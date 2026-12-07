package com.google.android.material.animation;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import androidx.annotation.o0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: MotionTiming.java */
/* JADX INFO: loaded from: classes4.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f77812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f77813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private TimeInterpolator f77814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f77815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f77816e;

    public k(long j10, long j11) {
        this.f77814c = null;
        this.f77815d = 0;
        this.f77816e = 1;
        this.f77812a = j10;
        this.f77813b = j11;
    }

    @o0
    static k b(@o0 ValueAnimator valueAnimator) {
        k kVar = new k(valueAnimator.getStartDelay(), valueAnimator.getDuration(), valueAnimator.getInterpolator());
        kVar.f77815d = valueAnimator.getRepeatCount();
        kVar.f77816e = valueAnimator.getRepeatMode();
        return kVar;
    }

    public void a(@o0 Animator animator) {
        animator.setStartDelay(c());
        animator.setDuration(d());
        animator.setInterpolator(e());
        if (animator instanceof ValueAnimator) {
            ValueAnimator valueAnimator = (ValueAnimator) animator;
            valueAnimator.setRepeatCount(f());
            valueAnimator.setRepeatMode(g());
        }
    }

    public long c() {
        return this.f77812a;
    }

    public long d() {
        return this.f77813b;
    }

    @q0
    public TimeInterpolator e() {
        TimeInterpolator timeInterpolator = this.f77814c;
        return timeInterpolator != null ? timeInterpolator : c.f77798b;
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (c() == kVar.c() && d() == kVar.d() && f() == kVar.f() && g() == kVar.g()) {
            return e().getClass().equals(kVar.e().getClass());
        }
        return false;
    }

    public int f() {
        return this.f77815d;
    }

    public int g() {
        return this.f77816e;
    }

    public int hashCode() {
        return g() + ((f() + ((e().getClass().hashCode() + (((((int) (c() ^ (c() >>> 32))) * 31) + ((int) (d() ^ (d() >>> 32)))) * 31)) * 31)) * 31);
    }

    @o0
    public String toString() {
        return "\n" + getClass().getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " delay: " + c() + " duration: " + d() + " interpolator: " + e().getClass() + " repeatCount: " + f() + " repeatMode: " + g() + "}\n";
    }

    public k(long j10, long j11, @o0 TimeInterpolator timeInterpolator) {
        this.f77815d = 0;
        this.f77816e = 1;
        this.f77812a = j10;
        this.f77813b = j11;
        this.f77814c = timeInterpolator;
    }
}