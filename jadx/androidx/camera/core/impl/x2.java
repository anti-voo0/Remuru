package androidx.camera.core.impl;

import android.util.Range;
import android.util.Rational;
import androidx.camera.core.w3;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: RestrictedCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class x2 extends n1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f4939l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f4940m = 1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f4941n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f4942o = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f4943p = 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f4944q = 5;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f4945r = 6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f4946s = 7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f4947t = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final h0 f4948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    private final b3 f4949h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f4950i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f4951j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.o0
    private final x f4952k;

    /* JADX INFO: compiled from: RestrictedCameraInfo.java */
    class a implements androidx.camera.core.v0 {
        a() {
        }

        @Override // androidx.camera.core.v0
        public int a() {
            return 0;
        }

        @Override // androidx.camera.core.v0
        @androidx.annotation.o0
        public Rational b() {
            return Rational.ZERO;
        }

        @Override // androidx.camera.core.v0
        public boolean c() {
            return false;
        }

        @Override // androidx.camera.core.v0
        @androidx.annotation.o0
        public Range<Integer> d() {
            return new Range<>(0, 0);
        }
    }

    /* JADX INFO: compiled from: RestrictedCameraInfo.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public x2(@androidx.annotation.o0 h0 h0Var, @androidx.annotation.o0 x xVar) {
        super(h0Var);
        this.f4950i = false;
        this.f4951j = false;
        this.f4948g = h0Var;
        this.f4952k = xVar;
        this.f4949h = xVar.P(null);
        O(xVar.a());
        N(xVar.b());
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<Integer> D() {
        return !androidx.camera.core.impl.utils.v.b(this.f4949h, 6) ? new androidx.lifecycle.b1(0) : this.f4948g.D();
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.camera.core.v0 E() {
        return !androidx.camera.core.impl.utils.v.b(this.f4949h, 7) ? new a() : this.f4948g.E();
    }

    @androidx.annotation.o0
    public x L() {
        return this.f4952k;
    }

    @androidx.annotation.q0
    public b3 M() {
        return this.f4949h;
    }

    public void N(boolean z10) {
        this.f4951j = z10;
    }

    public void O(boolean z10) {
        this.f4950i = z10;
    }

    @Override // androidx.camera.core.impl.h0
    public boolean a() {
        return this.f4950i;
    }

    @Override // androidx.camera.core.impl.h0
    public boolean b() {
        return this.f4951j;
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.impl.h0
    @androidx.annotation.o0
    public h0 f() {
        return this.f4948g;
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    @androidx.annotation.o0
    public androidx.lifecycle.v0<w3> s() {
        return !androidx.camera.core.impl.utils.v.b(this.f4949h, 0) ? new androidx.lifecycle.b1(androidx.camera.core.internal.g.d(1.0f, 1.0f, 1.0f, 0.0f)) : this.f4948g.s();
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    public boolean u(@androidx.annotation.o0 androidx.camera.core.x0 x0Var) {
        androidx.camera.core.x0 x0VarA = androidx.camera.core.impl.utils.v.a(this.f4949h, x0Var);
        if (x0VarA == null) {
            return false;
        }
        return this.f4948g.u(x0VarA);
    }

    @Override // androidx.camera.core.impl.n1, androidx.camera.core.v
    public boolean z() {
        if (androidx.camera.core.impl.utils.v.b(this.f4949h, 5)) {
            return this.f4948g.z();
        }
        return false;
    }
}