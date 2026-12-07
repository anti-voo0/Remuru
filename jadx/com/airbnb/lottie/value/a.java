package com.airbnb.lottie.value;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import androidx.annotation.q0;
import androidx.annotation.x;

/* JADX INFO: compiled from: Keyframe.java */
/* JADX INFO: loaded from: classes3.dex */
public class a<T> {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f70813q = -3987645.8f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f70814r = 784923401;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @q0
    private final com.airbnb.lottie.k f70815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @q0
    public final T f70816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    public T f70817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final Interpolator f70818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    public final Interpolator f70819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    public final Interpolator f70820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @q0
    public Float f70822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f70823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f70824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f70825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f70826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f70827m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f70828n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public PointF f70829o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public PointF f70830p;

    public a(com.airbnb.lottie.k kVar, @q0 T t10, @q0 T t11, @q0 Interpolator interpolator, float f10, @q0 Float f11) {
        this.f70823i = f70813q;
        this.f70824j = f70813q;
        this.f70825k = f70814r;
        this.f70826l = f70814r;
        this.f70827m = Float.MIN_VALUE;
        this.f70828n = Float.MIN_VALUE;
        this.f70829o = null;
        this.f70830p = null;
        this.f70815a = kVar;
        this.f70816b = t10;
        this.f70817c = t11;
        this.f70818d = interpolator;
        this.f70819e = null;
        this.f70820f = null;
        this.f70821g = f10;
        this.f70822h = f11;
    }

    public boolean a(@x(from = 0.0d, to = 1.0d) float f10) {
        return f10 >= f() && f10 < c();
    }

    public a<T> b(T t10, T t11) {
        return new a<>(t10, t11);
    }

    public float c() {
        if (this.f70815a == null) {
            return 1.0f;
        }
        if (this.f70828n == Float.MIN_VALUE) {
            if (this.f70822h == null) {
                this.f70828n = 1.0f;
            } else {
                this.f70828n = ((this.f70822h.floatValue() - this.f70821g) / this.f70815a.e()) + f();
            }
        }
        return this.f70828n;
    }

    public float d() {
        if (this.f70824j == f70813q) {
            this.f70824j = ((Float) this.f70817c).floatValue();
        }
        return this.f70824j;
    }

    public int e() {
        if (this.f70826l == f70814r) {
            this.f70826l = ((Integer) this.f70817c).intValue();
        }
        return this.f70826l;
    }

    public float f() {
        com.airbnb.lottie.k kVar = this.f70815a;
        if (kVar == null) {
            return 0.0f;
        }
        if (this.f70827m == Float.MIN_VALUE) {
            this.f70827m = (this.f70821g - kVar.r()) / this.f70815a.e();
        }
        return this.f70827m;
    }

    public float g() {
        if (this.f70823i == f70813q) {
            this.f70823i = ((Float) this.f70816b).floatValue();
        }
        return this.f70823i;
    }

    public int h() {
        if (this.f70825k == f70814r) {
            this.f70825k = ((Integer) this.f70816b).intValue();
        }
        return this.f70825k;
    }

    public boolean i() {
        return this.f70818d == null && this.f70819e == null && this.f70820f == null;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f70816b + ", endValue=" + this.f70817c + ", startFrame=" + this.f70821g + ", endFrame=" + this.f70822h + ", interpolator=" + this.f70818d + '}';
    }

    public a(com.airbnb.lottie.k kVar, @q0 T t10, @q0 T t11, @q0 Interpolator interpolator, @q0 Interpolator interpolator2, float f10, @q0 Float f11) {
        this.f70823i = f70813q;
        this.f70824j = f70813q;
        this.f70825k = f70814r;
        this.f70826l = f70814r;
        this.f70827m = Float.MIN_VALUE;
        this.f70828n = Float.MIN_VALUE;
        this.f70829o = null;
        this.f70830p = null;
        this.f70815a = kVar;
        this.f70816b = t10;
        this.f70817c = t11;
        this.f70818d = null;
        this.f70819e = interpolator;
        this.f70820f = interpolator2;
        this.f70821g = f10;
        this.f70822h = f11;
    }

    protected a(com.airbnb.lottie.k kVar, @q0 T t10, @q0 T t11, @q0 Interpolator interpolator, @q0 Interpolator interpolator2, @q0 Interpolator interpolator3, float f10, @q0 Float f11) {
        this.f70823i = f70813q;
        this.f70824j = f70813q;
        this.f70825k = f70814r;
        this.f70826l = f70814r;
        this.f70827m = Float.MIN_VALUE;
        this.f70828n = Float.MIN_VALUE;
        this.f70829o = null;
        this.f70830p = null;
        this.f70815a = kVar;
        this.f70816b = t10;
        this.f70817c = t11;
        this.f70818d = interpolator;
        this.f70819e = interpolator2;
        this.f70820f = interpolator3;
        this.f70821g = f10;
        this.f70822h = f11;
    }

    public a(T t10) {
        this.f70823i = f70813q;
        this.f70824j = f70813q;
        this.f70825k = f70814r;
        this.f70826l = f70814r;
        this.f70827m = Float.MIN_VALUE;
        this.f70828n = Float.MIN_VALUE;
        this.f70829o = null;
        this.f70830p = null;
        this.f70815a = null;
        this.f70816b = t10;
        this.f70817c = t10;
        this.f70818d = null;
        this.f70819e = null;
        this.f70820f = null;
        this.f70821g = Float.MIN_VALUE;
        this.f70822h = Float.valueOf(Float.MAX_VALUE);
    }

    private a(T t10, T t11) {
        this.f70823i = f70813q;
        this.f70824j = f70813q;
        this.f70825k = f70814r;
        this.f70826l = f70814r;
        this.f70827m = Float.MIN_VALUE;
        this.f70828n = Float.MIN_VALUE;
        this.f70829o = null;
        this.f70830p = null;
        this.f70815a = null;
        this.f70816b = t10;
        this.f70817c = t11;
        this.f70818d = null;
        this.f70819e = null;
        this.f70820f = null;
        this.f70821g = Float.MIN_VALUE;
        this.f70822h = Float.valueOf(Float.MAX_VALUE);
    }
}