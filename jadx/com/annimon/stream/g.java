package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.g0;
import com.annimon.stream.function.j0;
import com.annimon.stream.function.k0;
import com.annimon.stream.function.l0;
import com.annimon.stream.function.n0;
import com.annimon.stream.function.q;
import com.annimon.stream.function.t1;
import com.annimon.stream.function.x0;
import com.annimon.stream.iterator.f;
import com.annimon.stream.iterator.g;
import com.annimon.stream.operator.a0;
import com.annimon.stream.operator.b0;
import com.annimon.stream.operator.c0;
import com.annimon.stream.operator.d0;
import com.annimon.stream.operator.e0;
import com.annimon.stream.operator.f0;
import com.annimon.stream.operator.h0;
import com.annimon.stream.operator.i0;
import com.annimon.stream.operator.m0;
import com.annimon.stream.operator.o0;
import com.annimon.stream.operator.p0;
import com.annimon.stream.operator.q0;
import com.annimon.stream.operator.r0;
import com.annimon.stream.operator.s0;
import com.annimon.stream.operator.t0;
import com.annimon.stream.operator.w;
import com.annimon.stream.operator.x;
import com.annimon.stream.operator.y;
import com.annimon.stream.operator.z;
import java.io.Closeable;
import java.util.Comparator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: IntStream.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final g f73140c = new g(null, new a());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t1<Integer> f73141d = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.b f73142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.internal.d f73143b;

    /* JADX INFO: compiled from: IntStream.java */
    static class a extends g.b {
        a() {
        }

        @Override // com.annimon.stream.iterator.g.b
        public int b() {
            return 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }
    }

    /* JADX INFO: compiled from: IntStream.java */
    class b implements g0 {
        b() {
        }

        @Override // com.annimon.stream.function.g0
        public int a(int i10, int i11) {
            return i10 < i11 ? i10 : i11;
        }
    }

    /* JADX INFO: compiled from: IntStream.java */
    class c implements g0 {
        c() {
        }

        @Override // com.annimon.stream.function.g0
        public int a(int i10, int i11) {
            return i10 > i11 ? i10 : i11;
        }
    }

    /* JADX INFO: compiled from: IntStream.java */
    class d implements g0 {
        d() {
        }

        @Override // com.annimon.stream.function.g0
        public int a(int i10, int i11) {
            return i11;
        }
    }

    /* JADX INFO: compiled from: IntStream.java */
    static class e implements t1<Integer> {
        e() {
        }

        public int a(Integer num) {
            return num.intValue();
        }

        @Override // com.annimon.stream.function.t1
        public int applyAsInt(Integer num) {
            return num.intValue();
        }
    }

    private g(g.b bVar) {
        this(null, bVar);
    }

    public static g D(k0 k0Var) {
        k0Var.getClass();
        return new g(null, new d0(k0Var));
    }

    public static g H(int i10, j0 j0Var, n0 n0Var) {
        j0Var.getClass();
        return K(i10, n0Var).N0(j0Var);
    }

    public static g K(int i10, n0 n0Var) {
        n0Var.getClass();
        return new g(null, new e0(i10, n0Var));
    }

    public static g c0(int i10) {
        return new g(null, new w(new int[]{i10}));
    }

    public static g d0(g.b bVar) {
        bVar.getClass();
        return new g(null, bVar);
    }

    public static g e(g gVar, g gVar2) {
        gVar.getClass();
        gVar2.getClass();
        return new g(null, new y(gVar.f73142a, gVar2.f73142a)).g0(com.annimon.stream.internal.b.a(gVar, gVar2));
    }

    public static g e0(int... iArr) {
        iArr.getClass();
        return iArr.length == 0 ? f73140c : new g(null, new w(iArr));
    }

    public static g f0(CharSequence charSequence) {
        return new g(null, new x(charSequence));
    }

    public static g k() {
        return f73140c;
    }

    public static g l0(int i10, int i11) {
        return i10 >= i11 ? f73140c : m0(i10, i11 - 1);
    }

    public static g m0(int i10, int i11) {
        return i10 > i11 ? f73140c : i10 == i11 ? c0(i10) : new g(null, new m0(i10, i11));
    }

    public void A(int i10, int i11, com.annimon.stream.function.y yVar) {
        while (this.f73142a.hasNext()) {
            yVar.a(i10, this.f73142a.b());
            i10 += i11;
        }
    }

    public void C(com.annimon.stream.function.y yVar) {
        A(0, 1, yVar);
    }

    public g E0() {
        return new g(this.f73143b, new r0(this.f73142a));
    }

    public g H0(Comparator<Integer> comparator) {
        return c().u2(comparator).n0(f73141d);
    }

    public int K0() {
        int iB = 0;
        while (this.f73142a.hasNext()) {
            iB += this.f73142a.b();
        }
        return iB;
    }

    public g.b L() {
        return this.f73142a;
    }

    public g M0(j0 j0Var) {
        return new g(this.f73143b, new s0(this.f73142a, j0Var));
    }

    public g N(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? f73140c : new g(this.f73143b, new f0(this.f73142a, j10));
        }
        throw new IllegalArgumentException("maxSize cannot be negative");
    }

    public g N0(j0 j0Var) {
        return new g(this.f73143b, new t0(this.f73142a, j0Var));
    }

    public g P(n0 n0Var) {
        return new g(this.f73143b, new com.annimon.stream.operator.g0(this.f73142a, n0Var));
    }

    public g Q(int i10, int i11, g0 g0Var) {
        return new g(this.f73143b, new h0(new f.b(i10, i11, this.f73142a), g0Var));
    }

    public g R(g0 g0Var) {
        return Q(0, 1, g0Var);
    }

    public int[] R0() {
        return com.annimon.stream.internal.c.c(this.f73142a);
    }

    public com.annimon.stream.d T(l0 l0Var) {
        return new com.annimon.stream.d(this.f73143b, new i0(this.f73142a, l0Var));
    }

    public h V(com.annimon.stream.function.m0 m0Var) {
        return new h(this.f73143b, new com.annimon.stream.operator.j0(this.f73142a, m0Var));
    }

    public <R> p<R> W(com.annimon.stream.function.i0<? extends R> i0Var) {
        return new p<>(this.f73143b, new com.annimon.stream.operator.k0(this.f73142a, i0Var));
    }

    public m Z() {
        return o0(new c());
    }

    public boolean a(j0 j0Var) {
        while (this.f73142a.hasNext()) {
            if (!j0Var.a(this.f73142a.b())) {
                return false;
            }
        }
        return true;
    }

    public m a0() {
        return o0(new b());
    }

    public boolean b(j0 j0Var) {
        while (this.f73142a.hasNext()) {
            if (j0Var.a(this.f73142a.b())) {
                return true;
            }
        }
        return false;
    }

    public boolean b0(j0 j0Var) {
        while (this.f73142a.hasNext()) {
            if (j0Var.a(this.f73142a.b())) {
                return false;
            }
        }
        return true;
    }

    public p<Integer> c() {
        return new p<>(this.f73143b, this.f73142a);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Runnable runnable;
        com.annimon.stream.internal.d dVar = this.f73143b;
        if (dVar == null || (runnable = dVar.f73160a) == null) {
            return;
        }
        runnable.run();
        this.f73143b.f73160a = null;
    }

    public <R> R d(a1<R> a1Var, x0<R> x0Var) {
        R r10 = a1Var.get();
        while (this.f73142a.hasNext()) {
            x0Var.a(r10, this.f73142a.b());
        }
        return r10;
    }

    public long f() {
        long j10 = 0;
        while (this.f73142a.hasNext()) {
            this.f73142a.b();
            j10++;
        }
        return j10;
    }

    public <R> R g(q<g, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public g g0(Runnable runnable) {
        runnable.getClass();
        com.annimon.stream.internal.d dVar = this.f73143b;
        if (dVar == null) {
            dVar = new com.annimon.stream.internal.d();
            dVar.f73160a = runnable;
        } else {
            dVar.f73160a = com.annimon.stream.internal.b.b(dVar.f73160a, runnable);
        }
        return new g(dVar, this.f73142a);
    }

    public g h() {
        return c().k().n0(f73141d);
    }

    public g i(j0 j0Var) {
        return new g(this.f73143b, new z(this.f73142a, j0Var));
    }

    public g k0(com.annimon.stream.function.h0 h0Var) {
        return new g(this.f73143b, new com.annimon.stream.operator.l0(this.f73142a, h0Var));
    }

    public int n0(int i10, g0 g0Var) {
        while (this.f73142a.hasNext()) {
            i10 = g0Var.a(i10, this.f73142a.b());
        }
        return i10;
    }

    public g o(j0 j0Var) {
        return new g(this.f73143b, new a0(this.f73142a, j0Var));
    }

    public m o0(g0 g0Var) {
        boolean z10 = false;
        int iA = 0;
        while (this.f73142a.hasNext()) {
            int iB = this.f73142a.b();
            if (z10) {
                iA = g0Var.a(iA, iB);
            } else {
                z10 = true;
                iA = iB;
            }
        }
        return z10 ? m.p(iA) : m.b();
    }

    public g p(int i10, int i11, com.annimon.stream.function.a0 a0Var) {
        return new g(this.f73143b, new b0(new f.b(i10, i11, this.f73142a), a0Var));
    }

    public g p0(int i10) {
        if (i10 > 0) {
            return i10 == 1 ? this : new g(this.f73143b, new com.annimon.stream.operator.n0(this.f73142a, i10));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    public g q0(int i10, g0 g0Var) {
        g0Var.getClass();
        return new g(this.f73143b, new p0(this.f73142a, i10, g0Var));
    }

    public g r(com.annimon.stream.function.a0 a0Var) {
        return p(0, 1, a0Var);
    }

    public g t(j0 j0Var) {
        return o(j0.a.b(j0Var));
    }

    public g t0(g0 g0Var) {
        g0Var.getClass();
        return new g(this.f73143b, new o0(this.f73142a, g0Var));
    }

    public m u() {
        return this.f73142a.hasNext() ? m.p(this.f73142a.b()) : m.b();
    }

    public m v() {
        return o0(new d());
    }

    public int v0() {
        if (!this.f73142a.hasNext()) {
            throw new NoSuchElementException("IntStream contains no element");
        }
        int iB = this.f73142a.b();
        if (this.f73142a.hasNext()) {
            throw new IllegalStateException("IntStream contains more than one element");
        }
        return iB;
    }

    public g w0(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? this : new g(this.f73143b, new q0(this.f73142a, j10));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    public m x() {
        if (!this.f73142a.hasNext()) {
            return m.b();
        }
        int iB = this.f73142a.b();
        if (this.f73142a.hasNext()) {
            throw new IllegalStateException("IntStream contains more than one element");
        }
        return m.p(iB);
    }

    public g y(com.annimon.stream.function.i0<? extends g> i0Var) {
        return new g(this.f73143b, new c0(this.f73142a, i0Var));
    }

    public void z(com.annimon.stream.function.h0 h0Var) {
        while (this.f73142a.hasNext()) {
            h0Var.accept(this.f73142a.b());
        }
    }

    g(com.annimon.stream.internal.d dVar, g.b bVar) {
        this.f73143b = dVar;
        this.f73142a = bVar;
    }
}