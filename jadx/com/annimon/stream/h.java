package com.annimon.stream;

import com.annimon.stream.function.b0;
import com.annimon.stream.function.d0;
import com.annimon.stream.function.e0;
import com.annimon.stream.function.o0;
import com.annimon.stream.function.p0;
import com.annimon.stream.function.q;
import com.annimon.stream.function.q0;
import com.annimon.stream.function.r0;
import com.annimon.stream.function.s0;
import com.annimon.stream.function.t0;
import com.annimon.stream.function.u1;
import com.annimon.stream.function.v0;
import com.annimon.stream.function.y0;
import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;
import com.annimon.stream.operator.a1;
import com.annimon.stream.operator.b1;
import com.annimon.stream.operator.c1;
import com.annimon.stream.operator.d1;
import com.annimon.stream.operator.e1;
import com.annimon.stream.operator.f1;
import com.annimon.stream.operator.g1;
import com.annimon.stream.operator.h1;
import com.annimon.stream.operator.i1;
import com.annimon.stream.operator.j1;
import com.annimon.stream.operator.k1;
import com.annimon.stream.operator.l1;
import com.annimon.stream.operator.m1;
import com.annimon.stream.operator.n1;
import com.annimon.stream.operator.o1;
import com.annimon.stream.operator.p1;
import com.annimon.stream.operator.q1;
import com.annimon.stream.operator.u0;
import com.annimon.stream.operator.w0;
import com.annimon.stream.operator.x0;
import com.annimon.stream.operator.z0;
import java.io.Closeable;
import java.util.Comparator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: LongStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f73147c = new h(null, new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final u1<Long> f73148d = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.c f73149a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.internal.d f73150b;

    /* JADX INFO: compiled from: LongStream.java */
    static class a extends g.c {
        a() {
        }

        @Override // com.annimon.stream.iterator.g.c
        public long b() {
            return 0L;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }
    }

    /* JADX INFO: compiled from: LongStream.java */
    class b implements o0 {
        b() {
        }

        @Override // com.annimon.stream.function.o0
        public long a(long j10, long j11) {
            return Math.min(j10, j11);
        }
    }

    /* JADX INFO: compiled from: LongStream.java */
    class c implements o0 {
        c() {
        }

        @Override // com.annimon.stream.function.o0
        public long a(long j10, long j11) {
            return Math.max(j10, j11);
        }
    }

    /* JADX INFO: compiled from: LongStream.java */
    class d implements o0 {
        d() {
        }

        @Override // com.annimon.stream.function.o0
        public long a(long j10, long j11) {
            return j11;
        }
    }

    /* JADX INFO: compiled from: LongStream.java */
    static class e implements u1<Long> {
        e() {
        }

        @Override // com.annimon.stream.function.u1
        public long a(Long l10) {
            return l10.longValue();
        }

        public long b(Long l10) {
            return l10.longValue();
        }
    }

    private h(g.c cVar) {
        this(null, cVar);
    }

    public static h D(s0 s0Var) {
        s0Var.getClass();
        return new h(null, new a1(s0Var));
    }

    public static h H(long j10, r0 r0Var, v0 v0Var) {
        r0Var.getClass();
        return K(j10, v0Var).M0(r0Var);
    }

    public static h K(long j10, v0 v0Var) {
        v0Var.getClass();
        return new h(null, new b1(j10, v0Var));
    }

    public static h c0(long j10) {
        return new h(null, new u0(new long[]{j10}));
    }

    public static h d0(g.c cVar) {
        cVar.getClass();
        return new h(null, cVar);
    }

    public static h e(h hVar, h hVar2) {
        hVar.getClass();
        hVar2.getClass();
        return new h(null, new com.annimon.stream.operator.v0(hVar.f73149a, hVar2.f73149a)).f0(com.annimon.stream.internal.b.a(hVar, hVar2));
    }

    public static h e0(long... jArr) {
        jArr.getClass();
        return jArr.length == 0 ? f73147c : new h(null, new u0(jArr));
    }

    public static h k() {
        return f73147c;
    }

    public static h k0(long j10, long j11) {
        return j10 >= j11 ? f73147c : l0(j10, j11 - 1);
    }

    public static h l0(long j10, long j11) {
        return j10 > j11 ? f73147c : j10 == j11 ? c0(j10) : new h(null, new j1(j10, j11));
    }

    public void A(int i10, int i11, b0 b0Var) {
        while (this.f73149a.hasNext()) {
            b0Var.a(i10, this.f73149a.b());
            i10 += i11;
        }
    }

    public void C(b0 b0Var) {
        A(0, 1, b0Var);
    }

    public h E0(Comparator<Long> comparator) {
        return c().u2(comparator).o0(f73148d);
    }

    public long H0() {
        long jB = 0;
        while (this.f73149a.hasNext()) {
            jB += this.f73149a.b();
        }
        return jB;
    }

    public h K0(r0 r0Var) {
        return new h(this.f73150b, new p1(this.f73149a, r0Var));
    }

    public g.c L() {
        return this.f73149a;
    }

    public h M0(r0 r0Var) {
        return new h(this.f73150b, new q1(this.f73149a, r0Var));
    }

    public h N(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? f73147c : new h(this.f73150b, new c1(this.f73149a, j10));
        }
        throw new IllegalArgumentException("maxSize cannot be negative");
    }

    public long[] N0() {
        return com.annimon.stream.internal.c.e(this.f73149a);
    }

    public h P(v0 v0Var) {
        return new h(this.f73150b, new d1(this.f73149a, v0Var));
    }

    public h Q(int i10, int i11, e0 e0Var) {
        return new h(this.f73150b, new e1(new f.c(i10, i11, this.f73149a), e0Var));
    }

    public h R(e0 e0Var) {
        return Q(0, 1, e0Var);
    }

    public com.annimon.stream.d T(t0 t0Var) {
        return new com.annimon.stream.d(this.f73150b, new f1(this.f73149a, t0Var));
    }

    public g V(com.annimon.stream.function.u0 u0Var) {
        return new g(this.f73150b, new g1(this.f73149a, u0Var));
    }

    public <R> p<R> W(q0<? extends R> q0Var) {
        return new p<>(this.f73150b, new h1(this.f73149a, q0Var));
    }

    public n Z() {
        return n0(new c());
    }

    public boolean a(r0 r0Var) {
        while (this.f73149a.hasNext()) {
            if (!r0Var.a(this.f73149a.b())) {
                return false;
            }
        }
        return true;
    }

    public n a0() {
        return n0(new b());
    }

    public boolean b(r0 r0Var) {
        while (this.f73149a.hasNext()) {
            if (r0Var.a(this.f73149a.b())) {
                return true;
            }
        }
        return false;
    }

    public boolean b0(r0 r0Var) {
        while (this.f73149a.hasNext()) {
            if (r0Var.a(this.f73149a.b())) {
                return false;
            }
        }
        return true;
    }

    public p<Long> c() {
        return new p<>(this.f73150b, this.f73149a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Runnable runnable;
        com.annimon.stream.internal.d dVar = this.f73150b;
        if (dVar == null || (runnable = dVar.f73160a) == null) {
            return;
        }
        runnable.run();
        this.f73150b.f73160a = null;
    }

    public <R> R d(com.annimon.stream.function.a1<R> a1Var, y0<R> y0Var) {
        R r10 = a1Var.get();
        while (this.f73149a.hasNext()) {
            y0Var.a(r10, this.f73149a.b());
        }
        return r10;
    }

    public long f() {
        long j10 = 0;
        while (this.f73149a.hasNext()) {
            this.f73149a.b();
            j10++;
        }
        return j10;
    }

    public h f0(Runnable runnable) {
        runnable.getClass();
        com.annimon.stream.internal.d dVar = this.f73150b;
        if (dVar == null) {
            dVar = new com.annimon.stream.internal.d();
            dVar.f73160a = runnable;
        } else {
            dVar.f73160a = com.annimon.stream.internal.b.b(dVar.f73160a, runnable);
        }
        return new h(dVar, this.f73149a);
    }

    public <R> R g(q<h, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public h g0(p0 p0Var) {
        return new h(this.f73150b, new i1(this.f73149a, p0Var));
    }

    public h h() {
        return c().k().o0(f73148d);
    }

    public h i(r0 r0Var) {
        return new h(this.f73150b, new w0(this.f73149a, r0Var));
    }

    public long m0(long j10, o0 o0Var) {
        while (this.f73149a.hasNext()) {
            j10 = o0Var.a(j10, this.f73149a.b());
        }
        return j10;
    }

    public n n0(o0 o0Var) {
        boolean z10 = false;
        long jA = 0;
        while (this.f73149a.hasNext()) {
            long jB = this.f73149a.b();
            if (z10) {
                jA = o0Var.a(jA, jB);
            } else {
                z10 = true;
                jA = jB;
            }
        }
        return z10 ? n.o(jA) : n.b();
    }

    public h o(r0 r0Var) {
        return new h(this.f73150b, new x0(this.f73149a, r0Var));
    }

    public h o0(int i10) {
        if (i10 > 0) {
            return i10 == 1 ? this : new h(this.f73150b, new k1(this.f73149a, i10));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    public h p(int i10, int i11, d0 d0Var) {
        return new h(this.f73150b, new com.annimon.stream.operator.y0(new f.c(i10, i11, this.f73149a), d0Var));
    }

    public h p0(long j10, o0 o0Var) {
        o0Var.getClass();
        return new h(this.f73150b, new m1(this.f73149a, j10, o0Var));
    }

    public h q0(o0 o0Var) {
        o0Var.getClass();
        return new h(this.f73150b, new l1(this.f73149a, o0Var));
    }

    public h r(d0 d0Var) {
        return p(0, 1, d0Var);
    }

    public h t(r0 r0Var) {
        return o(r0.a.b(r0Var));
    }

    public long t0() {
        if (!this.f73149a.hasNext()) {
            throw new NoSuchElementException("LongStream contains no element");
        }
        long jB = this.f73149a.b();
        if (this.f73149a.hasNext()) {
            throw new IllegalStateException("LongStream contains more than one element");
        }
        return jB;
    }

    public n u() {
        return this.f73149a.hasNext() ? n.o(this.f73149a.b()) : n.b();
    }

    public n v() {
        return n0(new d());
    }

    public h v0(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? this : new h(this.f73150b, new n1(this.f73149a, j10));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    public h w0() {
        return new h(this.f73150b, new o1(this.f73149a));
    }

    public n x() {
        if (!this.f73149a.hasNext()) {
            return n.b();
        }
        long jB = this.f73149a.b();
        if (this.f73149a.hasNext()) {
            throw new IllegalStateException("LongStream contains more than one element");
        }
        return n.o(jB);
    }

    public h y(q0<? extends h> q0Var) {
        return new h(this.f73150b, new z0(this.f73149a, q0Var));
    }

    public void z(p0 p0Var) {
        while (this.f73149a.hasNext()) {
            p0Var.b(this.f73149a.b());
        }
    }

    h(com.annimon.stream.internal.d dVar, g.c cVar) {
        this.f73150b = dVar;
        this.f73149a = cVar;
    }
}