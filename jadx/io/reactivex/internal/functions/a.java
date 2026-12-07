package io.reactivex.internal.functions;

import io.reactivex.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Functions.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final qb.o<Object, Object> f98613a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Runnable f98614b = new r();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final qb.a f98615c = new o();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final qb.g<Object> f98616d = new p();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final qb.g<Throwable> f98617e = new t();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final qb.g<Throwable> f98618f = new h0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final qb.q f98619g = new q();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final qb.r<Object> f98620h = new m0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final qb.r<Object> f98621i = new u();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final Callable<Object> f98622j = new g0();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Comparator<Object> f98623k = new c0();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final qb.g<org.reactivestreams.w> f98624l = new a0();

    /* JADX INFO: renamed from: io.reactivex.internal.functions.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Functions.java */
    static final class C1064a<T> implements qb.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.a f98625a;

        C1064a(qb.a aVar) {
            this.f98625a = aVar;
        }

        @Override // qb.g
        public void accept(T t10) throws Exception {
            this.f98625a.run();
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class a0 implements qb.g<org.reactivestreams.w> {
        a0() {
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(org.reactivestreams.w wVar) throws Exception {
            wVar.request(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class b<T1, T2, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.c<? super T1, ? super T2, ? extends R> f98626a;

        b(qb.c<? super T1, ? super T2, ? extends R> cVar) {
            this.f98626a = cVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.f98626a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    enum b0 implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class c<T1, T2, T3, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.h<T1, T2, T3, R> f98627a;

        c(qb.h<T1, T2, T3, R> hVar) {
            this.f98627a = hVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 3) {
                throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
            }
            return this.f98627a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class c0 implements Comparator<Object> {
        c0() {
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class d<T1, T2, T3, T4, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.i<T1, T2, T3, T4, R> f98628a;

        d(qb.i<T1, T2, T3, T4, R> iVar) {
            this.f98628a = iVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
            }
            return this.f98628a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class d0<T> implements qb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.g<? super io.reactivex.a0<T>> f98629a;

        d0(qb.g<? super io.reactivex.a0<T>> gVar) {
            this.f98629a = gVar;
        }

        @Override // qb.a
        public void run() throws Exception {
            this.f98629a.accept(io.reactivex.a0.a());
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class e<T1, T2, T3, T4, T5, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.j<T1, T2, T3, T4, T5, R> f98630a;

        e(qb.j<T1, T2, T3, T4, T5, R> jVar) {
            this.f98630a = jVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 5) {
                throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
            }
            return this.f98630a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class e0<T> implements qb.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.g<? super io.reactivex.a0<T>> f98631a;

        e0(qb.g<? super io.reactivex.a0<T>> gVar) {
            this.f98631a = gVar;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            this.f98631a.accept(io.reactivex.a0.b(th));
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class f<T1, T2, T3, T4, T5, T6, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.k<T1, T2, T3, T4, T5, T6, R> f98632a;

        f(qb.k<T1, T2, T3, T4, T5, T6, R> kVar) {
            this.f98632a = kVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 6) {
                throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
            }
            return this.f98632a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class f0<T> implements qb.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.g<? super io.reactivex.a0<T>> f98633a;

        f0(qb.g<? super io.reactivex.a0<T>> gVar) {
            this.f98633a = gVar;
        }

        @Override // qb.g
        public void accept(T t10) throws Exception {
            this.f98633a.accept(io.reactivex.a0.c(t10));
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.l<T1, T2, T3, T4, T5, T6, T7, R> f98634a;

        g(qb.l<T1, T2, T3, T4, T5, T6, T7, R> lVar) {
            this.f98634a = lVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 7) {
                throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
            }
            return this.f98634a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class g0 implements Callable<Object> {
        g0() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.m<T1, T2, T3, T4, T5, T6, T7, T8, R> f98635a;

        h(qb.m<T1, T2, T3, T4, T5, T6, T7, T8, R> mVar) {
            this.f98635a = mVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 8) {
                throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
            }
            return this.f98635a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6], (T8) objArr[7]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class h0 implements qb.g<Throwable> {
        h0() {
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) {
            io.reactivex.plugins.a.Y(new OnErrorNotImplementedException(th));
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements qb.o<Object[], R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f98636a;

        i(qb.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> nVar) {
            this.f98636a = nVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 9) {
                throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
            }
            return this.f98636a.a((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6], (T8) objArr[7], (T9) objArr[8]);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class i0<T> implements qb.o<T, io.reactivex.schedulers.d<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final TimeUnit f98637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f98638b;

        i0(TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f98637a = timeUnit;
            this.f98638b = j0Var;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.schedulers.d<T> apply(T t10) throws Exception {
            return new io.reactivex.schedulers.d<>(t10, this.f98638b.e(this.f98637a), this.f98637a);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class j<T> implements Callable<List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f98639a;

        j(int i10) {
            this.f98639a = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> call() throws Exception {
            return new ArrayList(this.f98639a);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class j0<K, T> implements qb.b<Map<K, T>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super T, ? extends K> f98640a;

        j0(qb.o<? super T, ? extends K> oVar) {
            this.f98640a = oVar;
        }

        @Override // qb.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, T> map, T t10) throws Exception {
            map.put(this.f98640a.apply(t10), t10);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class k<T> implements qb.r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.e f98641a;

        k(qb.e eVar) {
            this.f98641a = eVar;
        }

        @Override // qb.r
        public boolean test(T t10) throws Exception {
            return !this.f98641a.getAsBoolean();
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class k0<K, V, T> implements qb.b<Map<K, V>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super T, ? extends V> f98642a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qb.o<? super T, ? extends K> f98643b;

        k0(qb.o<? super T, ? extends V> oVar, qb.o<? super T, ? extends K> oVar2) {
            this.f98642a = oVar;
            this.f98643b = oVar2;
        }

        @Override // qb.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, V> map, T t10) throws Exception {
            map.put(this.f98643b.apply(t10), this.f98642a.apply(t10));
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    public static class l implements qb.g<org.reactivestreams.w> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f98644a;

        l(int i10) {
            this.f98644a = i10;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(org.reactivestreams.w wVar) throws Exception {
            wVar.request(this.f98644a);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class l0<K, V, T> implements qb.b<Map<K, Collection<V>>, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super K, ? extends Collection<? super V>> f98645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qb.o<? super T, ? extends V> f98646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final qb.o<? super T, ? extends K> f98647c;

        l0(qb.o<? super K, ? extends Collection<? super V>> oVar, qb.o<? super T, ? extends V> oVar2, qb.o<? super T, ? extends K> oVar3) {
            this.f98645a = oVar;
            this.f98646b = oVar2;
            this.f98647c = oVar3;
        }

        @Override // qb.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, Collection<V>> map, T t10) throws Exception {
            K kApply = this.f98647c.apply(t10);
            Collection<? super V> collectionApply = (Collection) map.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.f98645a.apply(kApply);
                map.put(kApply, collectionApply);
            }
            collectionApply.add(this.f98646b.apply(t10));
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class m<T, U> implements qb.o<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<U> f98648a;

        m(Class<U> cls) {
            this.f98648a = cls;
        }

        @Override // qb.o
        public U apply(T t10) throws Exception {
            return this.f98648a.cast(t10);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class m0 implements qb.r<Object> {
        m0() {
        }

        @Override // qb.r
        public boolean test(Object obj) {
            return true;
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class n<T, U> implements qb.r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class<U> f98649a;

        n(Class<U> cls) {
            this.f98649a = cls;
        }

        @Override // qb.r
        public boolean test(T t10) throws Exception {
            return this.f98649a.isInstance(t10);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class o implements qb.a {
        o() {
        }

        @Override // qb.a
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class p implements qb.g<Object> {
        p() {
        }

        @Override // qb.g
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class q implements qb.q {
        q() {
        }

        @Override // qb.q
        public void b(long j10) {
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class r implements Runnable {
        r() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class s<T> implements qb.r<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f98650a;

        s(T t10) {
            this.f98650a = t10;
        }

        @Override // qb.r
        public boolean test(T t10) throws Exception {
            return io.reactivex.internal.functions.b.c(t10, this.f98650a);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class t implements qb.g<Throwable> {
        t() {
        }

        public void a(Throwable th) {
            io.reactivex.plugins.a.Y(th);
        }

        @Override // qb.g
        public void accept(Throwable th) throws Exception {
            io.reactivex.plugins.a.Y(th);
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class u implements qb.r<Object> {
        u() {
        }

        @Override // qb.r
        public boolean test(Object obj) {
            return false;
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class v implements qb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<?> f98651a;

        v(Future<?> future) {
            this.f98651a = future;
        }

        @Override // qb.a
        public void run() throws Exception {
            this.f98651a.get();
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    enum w implements Callable<Set<Object>> {
        INSTANCE;

        public Set<Object> a() throws Exception {
            return new HashSet();
        }

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class x implements qb.o<Object, Object> {
        x() {
        }

        @Override // qb.o
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class y<T, U> implements Callable<U>, qb.o<T, U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final U f98652a;

        y(U u10) {
            this.f98652a = u10;
        }

        @Override // qb.o
        public U apply(T t10) throws Exception {
            return this.f98652a;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.f98652a;
        }
    }

    /* JADX INFO: compiled from: Functions.java */
    static final class z<T> implements qb.o<List<T>, List<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Comparator<? super T> f98653a;

        z(Comparator<? super T> comparator) {
            this.f98653a = comparator;
        }

        public List<T> a(List<T> list) {
            Collections.sort(list, this.f98653a);
            return list;
        }

        @Override // qb.o
        public Object apply(Object obj) throws Exception {
            List list = (List) obj;
            Collections.sort(list, this.f98653a);
            return list;
        }
    }

    private a() {
        throw new IllegalStateException("No instances!");
    }

    public static <T1, T2, T3, T4, T5, R> qb.o<Object[], R> A(qb.j<T1, T2, T3, T4, T5, R> jVar) {
        io.reactivex.internal.functions.b.g(jVar, "f is null");
        return new e(jVar);
    }

    public static <T1, T2, T3, T4, T5, T6, R> qb.o<Object[], R> B(qb.k<T1, T2, T3, T4, T5, T6, R> kVar) {
        io.reactivex.internal.functions.b.g(kVar, "f is null");
        return new f(kVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> qb.o<Object[], R> C(qb.l<T1, T2, T3, T4, T5, T6, T7, R> lVar) {
        io.reactivex.internal.functions.b.g(lVar, "f is null");
        return new g(lVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> qb.o<Object[], R> D(qb.m<T1, T2, T3, T4, T5, T6, T7, T8, R> mVar) {
        io.reactivex.internal.functions.b.g(mVar, "f is null");
        return new h(mVar);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> qb.o<Object[], R> E(qb.n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> nVar) {
        io.reactivex.internal.functions.b.g(nVar, "f is null");
        return new i(nVar);
    }

    public static <T, K> qb.b<Map<K, T>, T> F(qb.o<? super T, ? extends K> oVar) {
        return new j0(oVar);
    }

    public static <T, K, V> qb.b<Map<K, V>, T> G(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2) {
        return new k0(oVar2, oVar);
    }

    public static <T, K, V> qb.b<Map<K, Collection<V>>, T> H(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, qb.o<? super K, ? extends Collection<? super V>> oVar3) {
        return new l0(oVar3, oVar2, oVar);
    }

    public static <T> qb.g<T> a(qb.a aVar) {
        return new C1064a(aVar);
    }

    public static <T> qb.r<T> b() {
        return (qb.r<T>) f98621i;
    }

    public static <T> qb.r<T> c() {
        return (qb.r<T>) f98620h;
    }

    public static <T> qb.g<T> d(int i10) {
        return new l(i10);
    }

    public static <T, U> qb.o<T, U> e(Class<U> cls) {
        return new m(cls);
    }

    public static <T> Callable<List<T>> f(int i10) {
        return new j(i10);
    }

    public static <T> Callable<Set<T>> g() {
        return w.INSTANCE;
    }

    public static <T> qb.g<T> h() {
        return (qb.g<T>) f98616d;
    }

    public static <T> qb.r<T> i(T t10) {
        return new s(t10);
    }

    public static qb.a j(Future<?> future) {
        return new v(future);
    }

    public static <T> qb.o<T, T> k() {
        return (qb.o<T, T>) f98613a;
    }

    public static <T, U> qb.r<T> l(Class<U> cls) {
        return new n(cls);
    }

    public static <T> Callable<T> m(T t10) {
        return new y(t10);
    }

    public static <T, U> qb.o<T, U> n(U u10) {
        return new y(u10);
    }

    public static <T> qb.o<List<T>, List<T>> o(Comparator<? super T> comparator) {
        return new z(comparator);
    }

    public static <T> Comparator<T> p() {
        return b0.INSTANCE;
    }

    public static <T> Comparator<T> q() {
        return (Comparator<T>) f98623k;
    }

    public static <T> qb.a r(qb.g<? super io.reactivex.a0<T>> gVar) {
        return new d0(gVar);
    }

    public static <T> qb.g<Throwable> s(qb.g<? super io.reactivex.a0<T>> gVar) {
        return new e0(gVar);
    }

    public static <T> qb.g<T> t(qb.g<? super io.reactivex.a0<T>> gVar) {
        return new f0(gVar);
    }

    public static <T> Callable<T> u() {
        return (Callable<T>) f98622j;
    }

    public static <T> qb.r<T> v(qb.e eVar) {
        return new k(eVar);
    }

    public static <T> qb.o<T, io.reactivex.schedulers.d<T>> w(TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return new i0(timeUnit, j0Var);
    }

    public static <T1, T2, R> qb.o<Object[], R> x(qb.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(cVar, "f is null");
        return new b(cVar);
    }

    public static <T1, T2, T3, R> qb.o<Object[], R> y(qb.h<T1, T2, T3, R> hVar) {
        io.reactivex.internal.functions.b.g(hVar, "f is null");
        return new c(hVar);
    }

    public static <T1, T2, T3, T4, R> qb.o<Object[], R> z(qb.i<T1, T2, T3, T4, R> iVar) {
        io.reactivex.internal.functions.b.g(iVar, "f is null");
        return new d(iVar);
    }
}