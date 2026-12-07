package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.g0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.v;
import androidx.annotation.x;
import com.bumptech.glide.load.m;
import com.bumptech.glide.load.resource.bitmap.i0;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.p;
import com.bumptech.glide.load.resource.bitmap.r;
import com.bumptech.glide.load.resource.bitmap.t;
import com.bumptech.glide.request.a;
import java.util.Map;

/* JADX INFO: compiled from: BaseRequestOptions.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private static final int A = -1;
    private static final int B = 2;
    private static final int C = 4;
    private static final int D = 8;
    private static final int E = 16;
    private static final int F = 32;
    private static final int G = 64;
    private static final int H = 128;
    private static final int I = 256;
    private static final int L = 512;
    private static final int M = 1024;
    private static final int Q = 2048;
    private static final int Q1 = 131072;
    private static final int X = 4096;
    private static final int Y = 8192;
    private static final int Z = 16384;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private static final int f75950p0 = 32768;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final int f75951p1 = 65536;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private static final int f75952p2 = 262144;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    private static final int f75953w2 = 524288;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private static final int f75954x2 = 1048576;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f75955a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @q0
    private Drawable f75959e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f75960f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private Drawable f75961g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f75962h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f75967m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @q0
    private Drawable f75969o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f75970p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f75974t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @q0
    private Resources.Theme f75975u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f75976v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f75977w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f75978x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f75980z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f75956b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @o0
    private com.bumptech.glide.load.engine.j f75957c = com.bumptech.glide.load.engine.j.f75338e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @o0
    private com.bumptech.glide.h f75958d = com.bumptech.glide.h.NORMAL;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f75963i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f75964j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f75965k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @o0
    private com.bumptech.glide.load.f f75966l = com.bumptech.glide.signature.c.a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f75968n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @o0
    private com.bumptech.glide.load.i f75971q = new com.bumptech.glide.load.i();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @o0
    private Map<Class<?>, m<?>> f75972r = new com.bumptech.glide.util.b();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @o0
    private Class<?> f75973s = Object.class;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f75979y = true;

    @o0
    private T B0(@o0 o oVar, @o0 m<Bitmap> mVar) {
        return (T) C0(oVar, mVar, true);
    }

    @o0
    private T C0(@o0 o oVar, @o0 m<Bitmap> mVar, boolean z10) {
        T t10 = z10 ? (T) O0(oVar, mVar) : (T) u0(oVar, mVar);
        t10.f75979y = true;
        return t10;
    }

    private T D0() {
        return this;
    }

    @o0
    private T F0() {
        if (this.f75974t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return this;
    }

    private boolean f0(int i10) {
        return g0(this.f75955a, i10);
    }

    private static boolean g0(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    @o0
    private T s0(@o0 o oVar, @o0 m<Bitmap> mVar) {
        return (T) C0(oVar, mVar, false);
    }

    @androidx.annotation.j
    @o0
    public T A(@q0 Drawable drawable) {
        if (this.f75976v) {
            return (T) clone().A(drawable);
        }
        this.f75969o = drawable;
        int i10 = this.f75955a | 8192;
        this.f75970p = 0;
        this.f75955a = i10 & (-16385);
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T A0(@o0 com.bumptech.glide.h hVar) {
        if (this.f75976v) {
            return (T) clone().A0(hVar);
        }
        com.bumptech.glide.util.k.e(hVar, "Argument must not be null");
        this.f75958d = hVar;
        this.f75955a |= 8;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T B() {
        return (T) C0(o.f75731c, new t(), true);
    }

    @androidx.annotation.j
    @o0
    public T C(@o0 com.bumptech.glide.load.b bVar) {
        com.bumptech.glide.util.k.d(bVar);
        return (T) G0(p.f75739g, bVar).G0(com.bumptech.glide.load.resource.gif.i.f75866a, bVar);
    }

    @androidx.annotation.j
    @o0
    public T D(@g0(from = 0) long j10) {
        return (T) G0(i0.f75710g, Long.valueOf(j10));
    }

    @o0
    public final com.bumptech.glide.load.engine.j E() {
        return this.f75957c;
    }

    public final int G() {
        return this.f75960f;
    }

    @androidx.annotation.j
    @o0
    public <Y> T G0(@o0 com.bumptech.glide.load.h<Y> hVar, @o0 Y y10) {
        if (this.f75976v) {
            return (T) clone().G0(hVar, y10);
        }
        com.bumptech.glide.util.k.d(hVar);
        com.bumptech.glide.util.k.d(y10);
        this.f75971q.c(hVar, y10);
        F0();
        return this;
    }

    @q0
    public final Drawable H() {
        return this.f75959e;
    }

    @androidx.annotation.j
    @o0
    public T H0(@o0 com.bumptech.glide.load.f fVar) {
        if (this.f75976v) {
            return (T) clone().H0(fVar);
        }
        com.bumptech.glide.util.k.e(fVar, "Argument must not be null");
        this.f75966l = fVar;
        this.f75955a |= 1024;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T I0(@x(from = 0.0d, to = 1.0d) float f10) {
        if (this.f75976v) {
            return (T) clone().I0(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f75956b = f10;
        this.f75955a |= 2;
        F0();
        return this;
    }

    @q0
    public final Drawable J() {
        return this.f75969o;
    }

    @androidx.annotation.j
    @o0
    public T J0(boolean z10) {
        if (this.f75976v) {
            return (T) clone().J0(true);
        }
        this.f75963i = !z10;
        this.f75955a |= 256;
        F0();
        return this;
    }

    public final int K() {
        return this.f75970p;
    }

    @androidx.annotation.j
    @o0
    public T K0(@q0 Resources.Theme theme) {
        if (this.f75976v) {
            return (T) clone().K0(theme);
        }
        this.f75975u = theme;
        this.f75955a |= 32768;
        F0();
        return this;
    }

    public final boolean L() {
        return this.f75978x;
    }

    @androidx.annotation.j
    @o0
    public T L0(@g0(from = 0) int i10) {
        return (T) G0(com.bumptech.glide.load.model.stream.b.f75593b, Integer.valueOf(i10));
    }

    @o0
    public final com.bumptech.glide.load.i M() {
        return this.f75971q;
    }

    @androidx.annotation.j
    @o0
    public T M0(@o0 m<Bitmap> mVar) {
        return (T) N0(mVar, true);
    }

    public final int N() {
        return this.f75964j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @o0
    T N0(@o0 m<Bitmap> mVar, boolean z10) {
        if (this.f75976v) {
            return (T) clone().N0(mVar, z10);
        }
        r rVar = new r(mVar, z10);
        Q0(Bitmap.class, mVar, z10);
        Q0(Drawable.class, rVar, z10);
        Q0(BitmapDrawable.class, rVar, z10);
        Q0(com.bumptech.glide.load.resource.gif.c.class, new com.bumptech.glide.load.resource.gif.f(mVar), z10);
        F0();
        return this;
    }

    public final int O() {
        return this.f75965k;
    }

    @androidx.annotation.j
    @o0
    final T O0(@o0 o oVar, @o0 m<Bitmap> mVar) {
        if (this.f75976v) {
            return (T) clone().O0(oVar, mVar);
        }
        t(oVar);
        return (T) M0(mVar);
    }

    @q0
    public final Drawable P() {
        return this.f75961g;
    }

    @androidx.annotation.j
    @o0
    public <Y> T P0(@o0 Class<Y> cls, @o0 m<Y> mVar) {
        return (T) Q0(cls, mVar, true);
    }

    public final int Q() {
        return this.f75962h;
    }

    @o0
    <Y> T Q0(@o0 Class<Y> cls, @o0 m<Y> mVar, boolean z10) {
        if (this.f75976v) {
            return (T) clone().Q0(cls, mVar, z10);
        }
        com.bumptech.glide.util.k.d(cls);
        com.bumptech.glide.util.k.d(mVar);
        this.f75972r.put(cls, mVar);
        int i10 = this.f75955a;
        this.f75968n = true;
        this.f75955a = 67584 | i10;
        this.f75979y = false;
        if (z10) {
            this.f75955a = i10 | 198656;
            this.f75967m = true;
        }
        F0();
        return this;
    }

    @o0
    public final com.bumptech.glide.h R() {
        return this.f75958d;
    }

    @androidx.annotation.j
    @o0
    public T R0(@o0 m<Bitmap>... mVarArr) {
        if (mVarArr.length > 1) {
            return (T) N0(new com.bumptech.glide.load.g(mVarArr), true);
        }
        if (mVarArr.length == 1) {
            return (T) M0(mVarArr[0]);
        }
        F0();
        return this;
    }

    @o0
    public final Class<?> S() {
        return this.f75973s;
    }

    @androidx.annotation.j
    @o0
    @Deprecated
    public T S0(@o0 m<Bitmap>... mVarArr) {
        return (T) N0(new com.bumptech.glide.load.g(mVarArr), true);
    }

    @o0
    public final com.bumptech.glide.load.f T() {
        return this.f75966l;
    }

    @androidx.annotation.j
    @o0
    public T T0(boolean z10) {
        if (this.f75976v) {
            return (T) clone().T0(z10);
        }
        this.f75980z = z10;
        this.f75955a |= 1048576;
        F0();
        return this;
    }

    public final float U() {
        return this.f75956b;
    }

    @androidx.annotation.j
    @o0
    public T U0(boolean z10) {
        if (this.f75976v) {
            return (T) clone().U0(z10);
        }
        this.f75977w = z10;
        this.f75955a |= 262144;
        F0();
        return this;
    }

    @q0
    public final Resources.Theme V() {
        return this.f75975u;
    }

    @o0
    public final Map<Class<?>, m<?>> W() {
        return this.f75972r;
    }

    public final boolean X() {
        return this.f75980z;
    }

    public final boolean Y() {
        return this.f75977w;
    }

    protected boolean Z() {
        return this.f75976v;
    }

    public final boolean a0() {
        return g0(this.f75955a, 4);
    }

    public final boolean b0() {
        return this.f75974t;
    }

    public final boolean c0() {
        return this.f75963i;
    }

    public final boolean d0() {
        return g0(this.f75955a, 8);
    }

    boolean e0() {
        return this.f75979y;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Float.compare(aVar.f75956b, this.f75956b) == 0 && this.f75960f == aVar.f75960f && com.bumptech.glide.util.m.d(this.f75959e, aVar.f75959e) && this.f75962h == aVar.f75962h && com.bumptech.glide.util.m.d(this.f75961g, aVar.f75961g) && this.f75970p == aVar.f75970p && com.bumptech.glide.util.m.d(this.f75969o, aVar.f75969o) && this.f75963i == aVar.f75963i && this.f75964j == aVar.f75964j && this.f75965k == aVar.f75965k && this.f75967m == aVar.f75967m && this.f75968n == aVar.f75968n && this.f75977w == aVar.f75977w && this.f75978x == aVar.f75978x && this.f75957c.equals(aVar.f75957c) && this.f75958d == aVar.f75958d && this.f75971q.equals(aVar.f75971q) && this.f75972r.equals(aVar.f75972r) && this.f75973s.equals(aVar.f75973s) && com.bumptech.glide.util.m.d(this.f75966l, aVar.f75966l) && com.bumptech.glide.util.m.d(this.f75975u, aVar.f75975u)) {
                return true;
            }
        }
        return false;
    }

    public final boolean h0() {
        return g0(this.f75955a, 256);
    }

    public int hashCode() {
        return com.bumptech.glide.util.m.p(this.f75975u, com.bumptech.glide.util.m.p(this.f75966l, com.bumptech.glide.util.m.p(this.f75973s, com.bumptech.glide.util.m.p(this.f75972r, com.bumptech.glide.util.m.p(this.f75971q, com.bumptech.glide.util.m.p(this.f75958d, com.bumptech.glide.util.m.p(this.f75957c, com.bumptech.glide.util.m.o(this.f75978x ? 1 : 0, com.bumptech.glide.util.m.o(this.f75977w ? 1 : 0, com.bumptech.glide.util.m.o(this.f75968n ? 1 : 0, com.bumptech.glide.util.m.o(this.f75967m ? 1 : 0, com.bumptech.glide.util.m.o(this.f75965k, com.bumptech.glide.util.m.o(this.f75964j, com.bumptech.glide.util.m.o(this.f75963i ? 1 : 0, com.bumptech.glide.util.m.p(this.f75969o, com.bumptech.glide.util.m.o(this.f75970p, com.bumptech.glide.util.m.p(this.f75961g, com.bumptech.glide.util.m.o(this.f75962h, com.bumptech.glide.util.m.p(this.f75959e, com.bumptech.glide.util.m.o(this.f75960f, com.bumptech.glide.util.m.l(this.f75956b)))))))))))))))))))));
    }

    @androidx.annotation.j
    @o0
    public T i(@o0 a<?> aVar) {
        if (this.f75976v) {
            return (T) clone().i(aVar);
        }
        if (g0(aVar.f75955a, 2)) {
            this.f75956b = aVar.f75956b;
        }
        if (g0(aVar.f75955a, 262144)) {
            this.f75977w = aVar.f75977w;
        }
        if (g0(aVar.f75955a, 1048576)) {
            this.f75980z = aVar.f75980z;
        }
        if (g0(aVar.f75955a, 4)) {
            this.f75957c = aVar.f75957c;
        }
        if (g0(aVar.f75955a, 8)) {
            this.f75958d = aVar.f75958d;
        }
        if (g0(aVar.f75955a, 16)) {
            this.f75959e = aVar.f75959e;
            this.f75960f = 0;
            this.f75955a &= -33;
        }
        if (g0(aVar.f75955a, 32)) {
            this.f75960f = aVar.f75960f;
            this.f75959e = null;
            this.f75955a &= -17;
        }
        if (g0(aVar.f75955a, 64)) {
            this.f75961g = aVar.f75961g;
            this.f75962h = 0;
            this.f75955a &= -129;
        }
        if (g0(aVar.f75955a, 128)) {
            this.f75962h = aVar.f75962h;
            this.f75961g = null;
            this.f75955a &= -65;
        }
        if (g0(aVar.f75955a, 256)) {
            this.f75963i = aVar.f75963i;
        }
        if (g0(aVar.f75955a, 512)) {
            this.f75965k = aVar.f75965k;
            this.f75964j = aVar.f75964j;
        }
        if (g0(aVar.f75955a, 1024)) {
            this.f75966l = aVar.f75966l;
        }
        if (g0(aVar.f75955a, 4096)) {
            this.f75973s = aVar.f75973s;
        }
        if (g0(aVar.f75955a, 8192)) {
            this.f75969o = aVar.f75969o;
            this.f75970p = 0;
            this.f75955a &= -16385;
        }
        if (g0(aVar.f75955a, 16384)) {
            this.f75970p = aVar.f75970p;
            this.f75969o = null;
            this.f75955a &= -8193;
        }
        if (g0(aVar.f75955a, 32768)) {
            this.f75975u = aVar.f75975u;
        }
        if (g0(aVar.f75955a, 65536)) {
            this.f75968n = aVar.f75968n;
        }
        if (g0(aVar.f75955a, 131072)) {
            this.f75967m = aVar.f75967m;
        }
        if (g0(aVar.f75955a, 2048)) {
            this.f75972r.putAll(aVar.f75972r);
            this.f75979y = aVar.f75979y;
        }
        if (g0(aVar.f75955a, 524288)) {
            this.f75978x = aVar.f75978x;
        }
        if (!this.f75968n) {
            this.f75972r.clear();
            int i10 = this.f75955a;
            this.f75967m = false;
            this.f75955a = i10 & (-133121);
            this.f75979y = true;
        }
        this.f75955a |= aVar.f75955a;
        this.f75971q.b(aVar.f75971q);
        F0();
        return this;
    }

    public final boolean i0() {
        return this.f75968n;
    }

    @o0
    public T j() {
        if (this.f75974t && !this.f75976v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f75976v = true;
        return (T) m0();
    }

    public final boolean j0() {
        return this.f75967m;
    }

    @androidx.annotation.j
    @o0
    public T k() {
        return (T) O0(o.f75733e, new l());
    }

    public final boolean k0() {
        return g0(this.f75955a, 2048);
    }

    @androidx.annotation.j
    @o0
    public T l() {
        return (T) C0(o.f75732d, new com.bumptech.glide.load.resource.bitmap.m(), true);
    }

    public final boolean l0() {
        return com.bumptech.glide.util.m.v(this.f75965k, this.f75964j);
    }

    @androidx.annotation.j
    @o0
    public T m() {
        return (T) O0(o.f75732d, new n());
    }

    @o0
    public T m0() {
        this.f75974t = true;
        return this;
    }

    @Override // 
    @androidx.annotation.j
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t10 = (T) super.clone();
            com.bumptech.glide.load.i iVar = new com.bumptech.glide.load.i();
            t10.f75971q = iVar;
            iVar.b(this.f75971q);
            com.bumptech.glide.util.b bVar = new com.bumptech.glide.util.b();
            t10.f75972r = bVar;
            bVar.putAll(this.f75972r);
            t10.f75974t = false;
            t10.f75976v = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @androidx.annotation.j
    @o0
    public T n0(boolean z10) {
        if (this.f75976v) {
            return (T) clone().n0(z10);
        }
        this.f75978x = z10;
        this.f75955a |= 524288;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T o(@o0 Class<?> cls) {
        if (this.f75976v) {
            return (T) clone().o(cls);
        }
        com.bumptech.glide.util.k.e(cls, "Argument must not be null");
        this.f75973s = cls;
        this.f75955a |= 4096;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T o0() {
        return (T) u0(o.f75733e, new l());
    }

    @androidx.annotation.j
    @o0
    public T p() {
        return (T) G0(p.f75743k, Boolean.FALSE);
    }

    @androidx.annotation.j
    @o0
    public T p0() {
        return (T) C0(o.f75732d, new com.bumptech.glide.load.resource.bitmap.m(), false);
    }

    @androidx.annotation.j
    @o0
    public T q(@o0 com.bumptech.glide.load.engine.j jVar) {
        if (this.f75976v) {
            return (T) clone().q(jVar);
        }
        com.bumptech.glide.util.k.e(jVar, "Argument must not be null");
        this.f75957c = jVar;
        this.f75955a |= 4;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T q0() {
        return (T) u0(o.f75733e, new n());
    }

    @androidx.annotation.j
    @o0
    public T r() {
        return (T) G0(com.bumptech.glide.load.resource.gif.i.f75867b, Boolean.TRUE);
    }

    @androidx.annotation.j
    @o0
    public T r0() {
        return (T) C0(o.f75731c, new t(), false);
    }

    @androidx.annotation.j
    @o0
    public T s() {
        if (this.f75976v) {
            return (T) clone().s();
        }
        this.f75972r.clear();
        int i10 = this.f75955a;
        this.f75967m = false;
        this.f75968n = false;
        this.f75955a = (i10 & (-133121)) | 65536;
        this.f75979y = true;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T t(@o0 o oVar) {
        com.bumptech.glide.load.h hVar = o.f75736h;
        com.bumptech.glide.util.k.e(oVar, "Argument must not be null");
        return (T) G0(hVar, oVar);
    }

    @androidx.annotation.j
    @o0
    public T t0(@o0 m<Bitmap> mVar) {
        return (T) N0(mVar, false);
    }

    @androidx.annotation.j
    @o0
    public T u(@o0 Bitmap.CompressFormat compressFormat) {
        com.bumptech.glide.load.h hVar = com.bumptech.glide.load.resource.bitmap.e.f75682c;
        com.bumptech.glide.util.k.e(compressFormat, "Argument must not be null");
        return (T) G0(hVar, compressFormat);
    }

    @o0
    final T u0(@o0 o oVar, @o0 m<Bitmap> mVar) {
        if (this.f75976v) {
            return (T) clone().u0(oVar, mVar);
        }
        t(oVar);
        return (T) N0(mVar, false);
    }

    @androidx.annotation.j
    @o0
    public T v(@g0(from = 0, to = 100) int i10) {
        return (T) G0(com.bumptech.glide.load.resource.bitmap.e.f75681b, Integer.valueOf(i10));
    }

    @androidx.annotation.j
    @o0
    public <Y> T v0(@o0 Class<Y> cls, @o0 m<Y> mVar) {
        return (T) Q0(cls, mVar, false);
    }

    @androidx.annotation.j
    @o0
    public T w(@v int i10) {
        if (this.f75976v) {
            return (T) clone().w(i10);
        }
        this.f75960f = i10;
        int i11 = this.f75955a | 32;
        this.f75959e = null;
        this.f75955a = i11 & (-17);
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T w0(int i10) {
        return (T) x0(i10, i10);
    }

    @androidx.annotation.j
    @o0
    public T x(@q0 Drawable drawable) {
        if (this.f75976v) {
            return (T) clone().x(drawable);
        }
        this.f75959e = drawable;
        int i10 = this.f75955a | 16;
        this.f75960f = 0;
        this.f75955a = i10 & (-33);
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T x0(int i10, int i11) {
        if (this.f75976v) {
            return (T) clone().x0(i10, i11);
        }
        this.f75965k = i10;
        this.f75964j = i11;
        this.f75955a |= 512;
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T y(@v int i10) {
        if (this.f75976v) {
            return (T) clone().y(i10);
        }
        this.f75970p = i10;
        int i11 = this.f75955a | 16384;
        this.f75969o = null;
        this.f75955a = i11 & (-8193);
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T y0(@v int i10) {
        if (this.f75976v) {
            return (T) clone().y0(i10);
        }
        this.f75962h = i10;
        int i11 = this.f75955a | 128;
        this.f75961g = null;
        this.f75955a = i11 & (-65);
        F0();
        return this;
    }

    @androidx.annotation.j
    @o0
    public T z0(@q0 Drawable drawable) {
        if (this.f75976v) {
            return (T) clone().z0(drawable);
        }
        this.f75961g = drawable;
        int i10 = this.f75955a | 64;
        this.f75962h = 0;
        this.f75955a = i10 & (-129);
        F0();
        return this;
    }
}