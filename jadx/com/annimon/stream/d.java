package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.l;
import com.annimon.stream.function.q;
import com.annimon.stream.function.s1;
import com.annimon.stream.function.t;
import com.annimon.stream.function.w;
import com.annimon.stream.function.w0;
import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;
import com.annimon.stream.operator.r;
import com.annimon.stream.operator.s;
import com.annimon.stream.operator.u;
import com.annimon.stream.operator.v;
import java.io.Closeable;
import java.util.Comparator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: DoubleStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f73011c = new d(null, new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s1<Double> f73012d = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f73013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.internal.d f73014b;

    /* JADX INFO: compiled from: DoubleStream.java */
    static class a extends g.a {
        a() {
        }

        @Override // com.annimon.stream.iterator.g.a
        public double b() {
            return 0.0d;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }
    }

    /* JADX INFO: compiled from: DoubleStream.java */
    class b implements com.annimon.stream.function.i {
        b() {
        }

        @Override // com.annimon.stream.function.i
        public double a(double d10, double d11) {
            return Math.min(d10, d11);
        }
    }

    /* JADX INFO: compiled from: DoubleStream.java */
    class c implements com.annimon.stream.function.i {
        c() {
        }

        @Override // com.annimon.stream.function.i
        public double a(double d10, double d11) {
            return Math.max(d10, d11);
        }
    }

    /* JADX INFO: renamed from: com.annimon.stream.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DoubleStream.java */
    class C0735d implements com.annimon.stream.function.i {
        C0735d() {
        }

        @Override // com.annimon.stream.function.i
        public double a(double d10, double d11) {
            return d11;
        }
    }

    /* JADX INFO: compiled from: DoubleStream.java */
    static class e implements s1<Double> {
        e() {
        }

        @Override // com.annimon.stream.function.s1
        public double a(Double d10) {
            return d10.doubleValue();
        }

        public double b(Double d10) {
            return d10.doubleValue();
        }
    }

    private d(g.a aVar) {
        this(null, aVar);
    }

    public static d H(com.annimon.stream.function.m mVar) {
        mVar.getClass();
        return new d(null, new com.annimon.stream.operator.g(mVar));
    }

    public static d K(double d10, com.annimon.stream.function.l lVar, com.annimon.stream.function.p pVar) {
        lVar.getClass();
        return L(d10, pVar).K0(lVar);
    }

    public static d L(double d10, com.annimon.stream.function.p pVar) {
        pVar.getClass();
        return new d(null, new com.annimon.stream.operator.h(d10, pVar));
    }

    public static d d0(double d10) {
        return new d(null, new com.annimon.stream.operator.a(new double[]{d10}));
    }

    public static d e0(g.a aVar) {
        aVar.getClass();
        return new d(null, aVar);
    }

    public static d f(d dVar, d dVar2) {
        dVar.getClass();
        dVar2.getClass();
        return new d(null, new com.annimon.stream.operator.b(dVar.f73013a, dVar2.f73013a)).g0(com.annimon.stream.internal.b.a(dVar, dVar2));
    }

    public static d f0(double... dArr) {
        dArr.getClass();
        return dArr.length == 0 ? f73011c : new d(null, new com.annimon.stream.operator.a(dArr));
    }

    public static d o() {
        return f73011c;
    }

    public void A(com.annimon.stream.function.j jVar) {
        while (this.f73013a.hasNext()) {
            jVar.c(this.f73013a.b());
        }
    }

    public void C(int i10, int i11, t tVar) {
        while (this.f73013a.hasNext()) {
            tVar.a(i10, this.f73013a.b());
            i10 += i11;
        }
    }

    public void D(t tVar) {
        C(0, 1, tVar);
    }

    public double E0() {
        double dB = 0.0d;
        while (this.f73013a.hasNext()) {
            dB += this.f73013a.b();
        }
        return dB;
    }

    public d H0(com.annimon.stream.function.l lVar) {
        return new d(this.f73014b, new u(this.f73013a, lVar));
    }

    public d K0(com.annimon.stream.function.l lVar) {
        return new d(this.f73014b, new v(this.f73013a, lVar));
    }

    public double[] M0() {
        return com.annimon.stream.internal.c.b(this.f73013a);
    }

    public g.a N() {
        return this.f73013a;
    }

    public d P(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? f73011c : new d(this.f73014b, new com.annimon.stream.operator.i(this.f73013a, j10));
        }
        throw new IllegalArgumentException("maxSize cannot be negative");
    }

    public d Q(com.annimon.stream.function.p pVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.j(this.f73013a, pVar));
    }

    public d R(int i10, int i11, w wVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.k(new f.a(i10, i11, this.f73013a), wVar));
    }

    public d T(w wVar) {
        return R(0, 1, wVar);
    }

    public g V(com.annimon.stream.function.n nVar) {
        return new g(this.f73014b, new com.annimon.stream.operator.l(this.f73013a, nVar));
    }

    public h W(com.annimon.stream.function.o oVar) {
        return new h(this.f73014b, new com.annimon.stream.operator.m(this.f73013a, oVar));
    }

    public <R> p<R> Z(com.annimon.stream.function.k<? extends R> kVar) {
        return new p<>(this.f73014b, new com.annimon.stream.operator.n(this.f73013a, kVar));
    }

    public boolean a(com.annimon.stream.function.l lVar) {
        while (this.f73013a.hasNext()) {
            if (!lVar.a(this.f73013a.b())) {
                return false;
            }
        }
        return true;
    }

    public l a0() {
        return m0(new c());
    }

    public boolean b(com.annimon.stream.function.l lVar) {
        while (this.f73013a.hasNext()) {
            if (lVar.a(this.f73013a.b())) {
                return true;
            }
        }
        return false;
    }

    public l b0() {
        return m0(new b());
    }

    public l c() {
        double dB = 0.0d;
        long j10 = 0;
        while (this.f73013a.hasNext()) {
            dB += this.f73013a.b();
            j10++;
        }
        return j10 == 0 ? l.b() : l.p(dB / j10);
    }

    public boolean c0(com.annimon.stream.function.l lVar) {
        while (this.f73013a.hasNext()) {
            if (lVar.a(this.f73013a.b())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Runnable runnable;
        com.annimon.stream.internal.d dVar = this.f73014b;
        if (dVar == null || (runnable = dVar.f73160a) == null) {
            return;
        }
        runnable.run();
        this.f73014b.f73160a = null;
    }

    public p<Double> d() {
        return new p<>(this.f73014b, this.f73013a);
    }

    public <R> R e(a1<R> a1Var, w0<R> w0Var) {
        R r10 = a1Var.get();
        while (this.f73013a.hasNext()) {
            w0Var.a(r10, this.f73013a.b());
        }
        return r10;
    }

    public long g() {
        long j10 = 0;
        while (this.f73013a.hasNext()) {
            this.f73013a.b();
            j10++;
        }
        return j10;
    }

    public d g0(Runnable runnable) {
        runnable.getClass();
        com.annimon.stream.internal.d dVar = this.f73014b;
        if (dVar == null) {
            dVar = new com.annimon.stream.internal.d();
            dVar.f73160a = runnable;
        } else {
            dVar.f73160a = com.annimon.stream.internal.b.b(dVar.f73160a, runnable);
        }
        return new d(dVar, this.f73013a);
    }

    public <R> R h(q<d, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public d i() {
        return d().k().m0(f73012d);
    }

    public d k(com.annimon.stream.function.l lVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.c(this.f73013a, lVar));
    }

    public d k0(com.annimon.stream.function.j jVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.o(this.f73013a, jVar));
    }

    public double l0(double d10, com.annimon.stream.function.i iVar) {
        while (this.f73013a.hasNext()) {
            d10 = iVar.a(d10, this.f73013a.b());
        }
        return d10;
    }

    public l m0(com.annimon.stream.function.i iVar) {
        boolean z10 = false;
        double dA = 0.0d;
        while (this.f73013a.hasNext()) {
            double dB = this.f73013a.b();
            if (z10) {
                dA = iVar.a(dA, dB);
            } else {
                z10 = true;
                dA = dB;
            }
        }
        return z10 ? l.p(dA) : l.b();
    }

    public d n0(int i10) {
        if (i10 > 0) {
            return i10 == 1 ? this : new d(this.f73014b, new com.annimon.stream.operator.p(this.f73013a, i10));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    public d o0(double d10, com.annimon.stream.function.i iVar) {
        iVar.getClass();
        return new d(this.f73014b, new r(this.f73013a, d10, iVar));
    }

    public d p(com.annimon.stream.function.l lVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.d(this.f73013a, lVar));
    }

    public d p0(com.annimon.stream.function.i iVar) {
        iVar.getClass();
        return new d(this.f73014b, new com.annimon.stream.operator.q(this.f73013a, iVar));
    }

    public double q0() {
        if (!this.f73013a.hasNext()) {
            throw new NoSuchElementException("DoubleStream contains no element");
        }
        double dB = this.f73013a.b();
        if (this.f73013a.hasNext()) {
            throw new IllegalStateException("DoubleStream contains more than one element");
        }
        return dB;
    }

    public d r(int i10, int i11, com.annimon.stream.function.v vVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.e(new f.a(i10, i11, this.f73013a), vVar));
    }

    public d t(com.annimon.stream.function.v vVar) {
        return r(0, 1, vVar);
    }

    public d t0(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? this : new d(this.f73014b, new s(this.f73013a, j10));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    public d u(com.annimon.stream.function.l lVar) {
        return p(l.a.b(lVar));
    }

    public l v() {
        return this.f73013a.hasNext() ? l.p(this.f73013a.b()) : l.b();
    }

    public d v0() {
        return new d(this.f73014b, new com.annimon.stream.operator.t(this.f73013a));
    }

    public d w0(Comparator<Double> comparator) {
        return d().u2(comparator).m0(f73012d);
    }

    public l x() {
        return m0(new C0735d());
    }

    public l y() {
        if (!this.f73013a.hasNext()) {
            return l.b();
        }
        double dB = this.f73013a.b();
        if (this.f73013a.hasNext()) {
            throw new IllegalStateException("DoubleStream contains more than one element");
        }
        return l.p(dB);
    }

    public d z(com.annimon.stream.function.k<? extends d> kVar) {
        return new d(this.f73014b, new com.annimon.stream.operator.f(this.f73013a, kVar));
    }

    d(com.annimon.stream.internal.d dVar, g.a aVar) {
        this.f73014b = dVar;
        this.f73013a = aVar;
    }
}