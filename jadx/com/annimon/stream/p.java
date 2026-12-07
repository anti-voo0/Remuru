package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.c;
import com.annimon.stream.function.f0;
import com.annimon.stream.function.i0;
import com.annimon.stream.function.q;
import com.annimon.stream.function.r;
import com.annimon.stream.function.s;
import com.annimon.stream.function.v1;
import com.annimon.stream.function.x;
import com.annimon.stream.function.z0;
import com.annimon.stream.operator.a2;
import com.annimon.stream.operator.b2;
import com.annimon.stream.operator.c2;
import com.annimon.stream.operator.d2;
import com.annimon.stream.operator.e2;
import com.annimon.stream.operator.f2;
import com.annimon.stream.operator.g2;
import com.annimon.stream.operator.h2;
import com.annimon.stream.operator.i2;
import com.annimon.stream.operator.j2;
import com.annimon.stream.operator.k2;
import com.annimon.stream.operator.l2;
import com.annimon.stream.operator.m2;
import com.annimon.stream.operator.n2;
import com.annimon.stream.operator.o2;
import com.annimon.stream.operator.p2;
import com.annimon.stream.operator.q2;
import com.annimon.stream.operator.r1;
import com.annimon.stream.operator.r2;
import com.annimon.stream.operator.s1;
import com.annimon.stream.operator.s2;
import com.annimon.stream.operator.t1;
import com.annimon.stream.operator.t2;
import com.annimon.stream.operator.u1;
import com.annimon.stream.operator.u2;
import com.annimon.stream.operator.v2;
import com.annimon.stream.operator.w1;
import com.annimon.stream.operator.w2;
import com.annimon.stream.operator.x1;
import com.annimon.stream.operator.x2;
import com.annimon.stream.operator.y1;
import com.annimon.stream.operator.z1;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: Stream.java */
/* JADX INFO: loaded from: classes3.dex */
public class p<T> implements Closeable, AutoCloseable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f73505c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f73506d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f73507e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<? extends T> f73508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.annimon.stream.internal.d f73509b;

    /* JADX INFO: compiled from: Stream.java */
    class a implements z0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f73510a;

        a(Class cls) {
            this.f73510a = cls;
        }

        @Override // com.annimon.stream.function.z0
        public boolean test(T t10) {
            return this.f73510a.isInstance(t10);
        }
    }

    /* JADX INFO: compiled from: Stream.java */
    class b implements z0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f73512a;

        b(Object obj) {
            this.f73512a = obj;
        }

        @Override // com.annimon.stream.function.z0
        public boolean test(T t10) {
            return i.e(t10, this.f73512a);
        }
    }

    /* JADX INFO: compiled from: Stream.java */
    class c implements x<T, com.annimon.stream.f<T>> {
        c() {
        }

        @Override // com.annimon.stream.function.x
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.annimon.stream.f<T> a(int i10, T t10) {
            return new com.annimon.stream.f<>(i10, t10);
        }
    }

    /* JADX INFO: compiled from: Stream.java */
    class d implements Comparator<T> {
        d() {
        }

        @Override // java.util.Comparator
        public int compare(T t10, T t11) {
            return ((Comparable) t10).compareTo((Comparable) t11);
        }
    }

    /* JADX INFO: compiled from: Stream.java */
    class e implements q<List<T>, T> {
        e() {
        }

        @Override // com.annimon.stream.function.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T apply(List<T> list) {
            return list.get(0);
        }
    }

    /* JADX INFO: compiled from: Stream.java */
    class f implements i0<Object[]> {
        f() {
        }

        @Override // com.annimon.stream.function.i0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object[] apply(int i10) {
            return new Object[i10];
        }
    }

    /* JADX INFO: compiled from: Stream.java */
    class g implements com.annimon.stream.function.c<T> {
        g() {
        }

        @Override // com.annimon.stream.function.b
        public T apply(T t10, T t11) {
            return t11;
        }
    }

    private p(Iterator<? extends T> it) {
        this((com.annimon.stream.internal.d) null, it);
    }

    public static <T> p<T> K0(Iterable<? extends T> iterable) {
        iterable.getClass();
        return new p<>(iterable);
    }

    public static <T> p<T> M0(Iterator<? extends T> it) {
        it.getClass();
        return new p<>((com.annimon.stream.internal.d) null, it);
    }

    public static <K, V> p<Map.Entry<K, V>> N0(Map<K, V> map) {
        map.getClass();
        return new p<>(map.entrySet());
    }

    public static <T> p<T> R0(T... tArr) {
        tArr.getClass();
        return tArr.length == 0 ? K0(Collections.EMPTY_LIST) : new p<>((com.annimon.stream.internal.d) null, new r1(tArr));
    }

    public static <T> p<T> S0(Iterable<? extends T> iterable) {
        return iterable == null ? K0(Collections.EMPTY_LIST) : new p<>(iterable);
    }

    public static <T> p<T> U0(T t10) {
        return t10 == null ? K0(Collections.EMPTY_LIST) : R0(t10);
    }

    public static <T> p<T> V0(Iterator<? extends T> it) {
        return it == null ? K0(Collections.EMPTY_LIST) : new p<>((com.annimon.stream.internal.d) null, it);
    }

    public static <K, V> p<Map.Entry<K, V>> W0(Map<K, V> map) {
        return map == null ? K0(Collections.EMPTY_LIST) : N0(map);
    }

    public static <T> p<T> Z(a1<T> a1Var) {
        a1Var.getClass();
        return new p<>((com.annimon.stream.internal.d) null, new e2(a1Var));
    }

    public static <T> p<T> b1(T[] tArr) {
        return tArr == null ? K0(Collections.EMPTY_LIST) : R0(tArr);
    }

    public static <T> p<T> d0(T t10, z0<? super T> z0Var, v1<T> v1Var) {
        z0Var.getClass();
        return e0(t10, v1Var).I2(z0Var);
    }

    public static <T> p<T> e0(T t10, v1<T> v1Var) {
        v1Var.getClass();
        return new p<>((com.annimon.stream.internal.d) null, new f2(t10, v1Var));
    }

    public static <T> p<T> f(p<? extends T> pVar, p<? extends T> pVar2) {
        pVar.getClass();
        pVar2.getClass();
        return new p((com.annimon.stream.internal.d) null, new t1(((p) pVar).f73508a, ((p) pVar2).f73508a)).g1(com.annimon.stream.internal.b.a(pVar, pVar2));
    }

    public static <T> p<T> g(Iterator<? extends T> it, Iterator<? extends T> it2) {
        it.getClass();
        it2.getClass();
        return new p<>((com.annimon.stream.internal.d) null, new t1(it, it2));
    }

    public static p<Integer> m1(int i10, int i11) {
        return com.annimon.stream.g.l0(i10, i11).c();
    }

    private boolean p0(z0<? super T> z0Var, int i10) {
        boolean z10 = i10 == 0;
        boolean z11 = i10 == 1;
        while (this.f73508a.hasNext()) {
            boolean zTest = z0Var.test(this.f73508a.next());
            if (zTest ^ z11) {
                return z10 && zTest;
            }
        }
        return !z10;
    }

    public static <F, S, R> p<R> q3(p<? extends F> pVar, p<? extends S> pVar2, com.annimon.stream.function.b<? super F, ? super S, ? extends R> bVar) {
        pVar.getClass();
        pVar2.getClass();
        return s3(((p) pVar).f73508a, ((p) pVar2).f73508a, bVar);
    }

    public static p<Long> r1(long j10, long j11) {
        return h.k0(j10, j11).c();
    }

    public static <F, S, R> p<R> s3(Iterator<? extends F> it, Iterator<? extends S> it2, com.annimon.stream.function.b<? super F, ? super S, ? extends R> bVar) {
        it.getClass();
        it2.getClass();
        return new p<>((com.annimon.stream.internal.d) null, new x2(it, it2, bVar));
    }

    public static <T> p<T> t0(p<? extends T> pVar, p<? extends T> pVar2, com.annimon.stream.function.b<? super T, ? super T, m2.b> bVar) {
        pVar.getClass();
        pVar2.getClass();
        return v0(((p) pVar).f73508a, ((p) pVar2).f73508a, bVar);
    }

    public static <T> p<T> u() {
        return K0(Collections.EMPTY_LIST);
    }

    public static p<Integer> u1(int i10, int i11) {
        return com.annimon.stream.g.m0(i10, i11).c();
    }

    public static <T> p<T> v0(Iterator<? extends T> it, Iterator<? extends T> it2, com.annimon.stream.function.b<? super T, ? super T, m2.b> bVar) {
        it.getClass();
        it2.getClass();
        return new p<>((com.annimon.stream.internal.d) null, new m2(it, it2, bVar));
    }

    public static p<Long> y1(long j10, long j11) {
        return h.l0(j10, j11).c();
    }

    public p<T> A(z0<? super T> z0Var) {
        return x(z0.a.c(z0Var));
    }

    public j<T> B1(com.annimon.stream.function.b<T, T, T> bVar) {
        boolean z10 = false;
        T tApply = null;
        while (this.f73508a.hasNext()) {
            T next = this.f73508a.next();
            if (z10) {
                tApply = bVar.apply(tApply, next);
            } else {
                z10 = true;
                tApply = next;
            }
        }
        return z10 ? j.r(tApply) : j.b();
    }

    public j<T> C() {
        return this.f73508a.hasNext() ? j.r(this.f73508a.next()) : j.b();
    }

    public j<com.annimon.stream.f<T>> D(int i10, int i11, f0<? super T> f0Var) {
        while (this.f73508a.hasNext()) {
            T next = this.f73508a.next();
            if (f0Var.a(i10, next)) {
                return j.r(new com.annimon.stream.f(i10, next));
            }
            i10 += i11;
        }
        return j.b();
    }

    public boolean E0(z0<? super T> z0Var) {
        return p0(z0Var, 2);
    }

    public p<T> E2(int i10, int i11, f0<? super T> f0Var) {
        return new p<>(this.f73509b, new u2(new com.annimon.stream.iterator.a(i10, i11, this.f73508a), f0Var));
    }

    public <R> R F1(R r10, com.annimon.stream.function.b<? super R, ? super T, ? extends R> bVar) {
        while (this.f73508a.hasNext()) {
            r10 = bVar.apply(r10, this.f73508a.next());
        }
        return r10;
    }

    public p<T> G2(f0<? super T> f0Var) {
        return E2(0, 1, f0Var);
    }

    public j<com.annimon.stream.f<T>> H(f0<? super T> f0Var) {
        return D(0, 1, f0Var);
    }

    public p<T> H0() {
        return A(z0.a.d());
    }

    public <R> R I1(int i10, int i11, R r10, r<? super R, ? super T, ? extends R> rVar) {
        while (this.f73508a.hasNext()) {
            r10 = rVar.a(i10, r10, this.f73508a.next());
            i10 += i11;
        }
        return r10;
    }

    public p<T> I2(z0<? super T> z0Var) {
        return new p<>(this.f73509b, new v2(this.f73508a, z0Var));
    }

    public <R> R J1(R r10, r<? super R, ? super T, ? extends R> rVar) {
        return (R) I1(0, 1, r10, rVar);
    }

    public j<T> K() {
        return B1(new g());
    }

    public p<T> K1(int i10) {
        if (i10 > 0) {
            return i10 == 1 ? this : (p<T>) a2(1, i10).g0(new e());
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    public j<T> L() {
        if (!this.f73508a.hasNext()) {
            return j.b();
        }
        T next = this.f73508a.next();
        if (this.f73508a.hasNext()) {
            throw new IllegalStateException("Stream contains more than one element");
        }
        return j.r(next);
    }

    public <R> p<R> N(q<? super T, ? extends p<? extends R>> qVar) {
        return new p<>(this.f73509b, new a2(this.f73508a, qVar));
    }

    public p<T> N1(com.annimon.stream.function.b<T, T, T> bVar) {
        bVar.getClass();
        return new p<>(this.f73509b, new o2(this.f73508a, bVar));
    }

    public p<T> O2(int i10, int i11, f0<? super T> f0Var) {
        return new p<>(this.f73509b, new w2(new com.annimon.stream.iterator.a(i10, i11, this.f73508a), f0Var));
    }

    public com.annimon.stream.d P(q<? super T, ? extends com.annimon.stream.d> qVar) {
        return new com.annimon.stream.d(this.f73509b, new b2(this.f73508a, qVar));
    }

    public p<T> P2(f0<? super T> f0Var) {
        return O2(0, 1, f0Var);
    }

    public com.annimon.stream.g Q(q<? super T, ? extends com.annimon.stream.g> qVar) {
        return new com.annimon.stream.g(this.f73509b, new c2(this.f73508a, qVar));
    }

    public <R> p<R> Q1(R r10, com.annimon.stream.function.b<? super R, ? super T, ? extends R> bVar) {
        bVar.getClass();
        return new p<>(this.f73509b, new p2(this.f73508a, r10, bVar));
    }

    public h R(q<? super T, ? extends h> qVar) {
        return new h(this.f73509b, new d2(this.f73508a, qVar));
    }

    public <TT> p<TT> R1(Class<TT> cls) {
        return x(new a(cls));
    }

    public void T(com.annimon.stream.function.h<? super T> hVar) {
        while (this.f73508a.hasNext()) {
            hVar.accept(this.f73508a.next());
        }
    }

    public T T1() {
        if (!this.f73508a.hasNext()) {
            throw new NoSuchElementException("Stream contains no element");
        }
        T next = this.f73508a.next();
        if (this.f73508a.hasNext()) {
            throw new IllegalStateException("Stream contains more than one element");
        }
        return next;
    }

    public p<T> U1(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? this : new p<>(this.f73509b, new q2(this.f73508a, j10));
        }
        throw new IllegalArgumentException("n cannot be negative");
    }

    public void V(int i10, int i11, s<? super T> sVar) {
        while (this.f73508a.hasNext()) {
            sVar.a(i10, this.f73508a.next());
            i10 += i11;
        }
    }

    public Object[] V2() {
        return Y2(new f());
    }

    public void W(s<? super T> sVar) {
        V(0, 1, sVar);
    }

    public p<List<T>> X1(int i10) {
        return a2(i10, 1);
    }

    public <R> R[] Y2(i0<R[]> i0Var) {
        return (R[]) com.annimon.stream.internal.c.a(this.f73508a, i0Var);
    }

    public List<T> Z2() {
        ArrayList arrayList = new ArrayList();
        while (this.f73508a.hasNext()) {
            arrayList.add(this.f73508a.next());
        }
        return arrayList;
    }

    public boolean a(z0<? super T> z0Var) {
        return p0(z0Var, 1);
    }

    public <K> p<Map.Entry<K, List<T>>> a0(q<? super T, ? extends K> qVar) {
        return new p<>(this.f73509b, ((Map) d(com.annimon.stream.b.n(qVar))).entrySet());
    }

    public p<List<T>> a2(int i10, int i11) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("windowSize cannot be zero or negative");
        }
        if (i11 > 0) {
            return new p<>(this.f73509b, new r2(this.f73508a, i10, i11));
        }
        throw new IllegalArgumentException("stepWidth cannot be zero or negative");
    }

    public boolean b(z0<? super T> z0Var) {
        return p0(z0Var, 0);
    }

    public p<com.annimon.stream.f<T>> b0() {
        return c0(0, 1);
    }

    public <K> p<List<T>> c(q<? super T, ? extends K> qVar) {
        return new p<>(this.f73509b, new s1(this.f73508a, qVar));
    }

    public p<com.annimon.stream.f<T>> c0(int i10, int i11) {
        return (p<com.annimon.stream.f<T>>) k0(i10, i11, new c());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Runnable runnable;
        com.annimon.stream.internal.d dVar = this.f73509b;
        if (dVar == null || (runnable = dVar.f73160a) == null) {
            return;
        }
        runnable.run();
        this.f73509b.f73160a = null;
    }

    public <R, A> R d(com.annimon.stream.a<? super T, A, R> aVar) {
        R r10 = (R) aVar.b().get();
        while (this.f73508a.hasNext()) {
            aVar.c().accept(r10, this.f73508a.next());
        }
        return aVar.a() != null ? (R) aVar.a().apply(r10) : r10;
    }

    public <R> R e(a1<R> a1Var, com.annimon.stream.function.a<R, ? super T> aVar) {
        R r10 = a1Var.get();
        while (this.f73508a.hasNext()) {
            aVar.accept(r10, this.f73508a.next());
        }
        return r10;
    }

    public p<T> f0(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? K0(Collections.EMPTY_LIST) : new p<>(this.f73509b, new g2(this.f73508a, j10));
        }
        throw new IllegalArgumentException("maxSize cannot be negative");
    }

    public <R> p<R> g0(q<? super T, ? extends R> qVar) {
        return new p<>(this.f73509b, new h2(this.f73508a, qVar));
    }

    public p<T> g1(Runnable runnable) {
        runnable.getClass();
        com.annimon.stream.internal.d dVar = this.f73509b;
        if (dVar == null) {
            dVar = new com.annimon.stream.internal.d();
            dVar.f73160a = runnable;
        } else {
            dVar.f73160a = com.annimon.stream.internal.b.b(dVar.f73160a, runnable);
        }
        return new p<>(dVar, this.f73508a);
    }

    public long h() {
        long j10 = 0;
        while (this.f73508a.hasNext()) {
            this.f73508a.next();
            j10++;
        }
        return j10;
    }

    public p<T> h1(com.annimon.stream.function.h<? super T> hVar) {
        return new p<>(this.f73509b, new n2(this.f73508a, hVar));
    }

    public <R> R i(q<p<T>, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public Iterator<? extends T> iterator() {
        return this.f73508a;
    }

    public p<T> k() {
        return new p<>(this.f73509b, new u1(this.f73508a));
    }

    public <R> p<R> k0(int i10, int i11, x<? super T, ? extends R> xVar) {
        return new p<>(this.f73509b, new i2(new com.annimon.stream.iterator.a(i10, i11, this.f73508a), xVar));
    }

    public <R extends Comparable<? super R>> p<T> k2(q<? super T, ? extends R> qVar) {
        return u2(com.annimon.stream.c.h(qVar));
    }

    public <R> p<R> l0(x<? super T, ? extends R> xVar) {
        return k0(0, 1, xVar);
    }

    public com.annimon.stream.d m0(com.annimon.stream.function.s1<? super T> s1Var) {
        return new com.annimon.stream.d(this.f73509b, new j2(this.f73508a, s1Var));
    }

    public com.annimon.stream.g n0(com.annimon.stream.function.t1<? super T> t1Var) {
        return new com.annimon.stream.g(this.f73509b, new k2(this.f73508a, t1Var));
    }

    public <K> p<T> o(q<? super T, ? extends K> qVar) {
        return new p<>(this.f73509b, new com.annimon.stream.operator.v1(this.f73508a, qVar));
    }

    public h o0(com.annimon.stream.function.u1<? super T> u1Var) {
        return new h(this.f73509b, new l2(this.f73508a, u1Var));
    }

    public p<T> p(z0<? super T> z0Var) {
        return new p<>(this.f73509b, new w1(this.f73508a, z0Var));
    }

    public p<T> p2() {
        return u2(new d());
    }

    public p<T> p3() {
        return x(z0.a.d());
    }

    public j<T> q0(Comparator<? super T> comparator) {
        return B1(c.a.a(comparator));
    }

    public p<T> r(int i10, int i11, f0<? super T> f0Var) {
        return new p<>(this.f73509b, new x1(new com.annimon.stream.iterator.a(i10, i11, this.f73508a), f0Var));
    }

    public p<T> t(f0<? super T> f0Var) {
        return r(0, 1, f0Var);
    }

    public p<T> u2(Comparator<? super T> comparator) {
        return new p<>(this.f73509b, new s2(this.f73508a, comparator));
    }

    public p<T> v(T t10) {
        return x(new b(t10));
    }

    public j<T> w0(Comparator<? super T> comparator) {
        return B1(c.a.b(comparator));
    }

    public p<T> w2(z0<? super T> z0Var) {
        return new p<>(this.f73509b, new t2(this.f73508a, z0Var));
    }

    public p<T> x(z0<? super T> z0Var) {
        return new p<>(this.f73509b, new y1(this.f73508a, z0Var));
    }

    public p<T> y(int i10, int i11, f0<? super T> f0Var) {
        return new p<>(this.f73509b, new z1(new com.annimon.stream.iterator.a(i10, i11, this.f73508a), f0Var));
    }

    public p<T> z(f0<? super T> f0Var) {
        return y(0, 1, f0Var);
    }

    private p(Iterable<? extends T> iterable) {
        this((com.annimon.stream.internal.d) null, new com.annimon.stream.iterator.b(iterable));
    }

    private p(com.annimon.stream.internal.d dVar, Iterable<? extends T> iterable) {
        this(dVar, new com.annimon.stream.iterator.b(iterable));
    }

    p(com.annimon.stream.internal.d dVar, Iterator<? extends T> it) {
        this.f73509b = dVar;
        this.f73508a = it;
    }
}