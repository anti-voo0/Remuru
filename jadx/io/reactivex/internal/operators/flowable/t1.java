package io.reactivex.internal.operators.flowable;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FlowableInternalHelper.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t1 {

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class a<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.l<T> f100154a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f100155b;

        a(io.reactivex.l<T> lVar, int i10) {
            this.f100154a = lVar;
            this.f100155b = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.flowables.a<T> call() {
            return this.f100154a.replay(this.f100155b);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class b<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.l<T> f100156a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f100157b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f100158c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TimeUnit f100159d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final io.reactivex.j0 f100160e;

        b(io.reactivex.l<T> lVar, int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f100156a = lVar;
            this.f100157b = i10;
            this.f100158c = j10;
            this.f100159d = timeUnit;
            this.f100160e = j0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.flowables.a<T> call() {
            return this.f100156a.replay(this.f100157b, this.f100158c, this.f100159d, this.f100160e);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class c<T, U> implements qb.o<T, org.reactivestreams.u<U>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super T, ? extends Iterable<? extends U>> f100161a;

        c(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
            this.f100161a = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.reactivestreams.u<U> apply(T t10) throws Exception {
            Iterable<? extends U> iterableApply = this.f100161a.apply(t10);
            io.reactivex.internal.functions.b.g(iterableApply, "The mapper returned a null Iterable");
            return new k1(iterableApply);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class d<U, R, T> implements qb.o<U, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.c<? super T, ? super U, ? extends R> f100162a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f100163b;

        d(qb.c<? super T, ? super U, ? extends R> cVar, T t10) {
            this.f100162a = cVar;
            this.f100163b = t10;
        }

        @Override // qb.o
        public R apply(U u10) throws Exception {
            return this.f100162a.apply(this.f100163b, u10);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class e<T, R, U> implements qb.o<T, org.reactivestreams.u<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.c<? super T, ? super U, ? extends R> f100164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> f100165b;

        e(qb.c<? super T, ? super U, ? extends R> cVar, qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar) {
            this.f100164a = cVar;
            this.f100165b = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.reactivestreams.u<R> apply(T t10) throws Exception {
            org.reactivestreams.u<? extends U> uVarApply = this.f100165b.apply(t10);
            io.reactivex.internal.functions.b.g(uVarApply, "The mapper returned a null Publisher");
            return new e2(uVarApply, new d(this.f100164a, t10));
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class f<T, U> implements qb.o<T, org.reactivestreams.u<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<U>> f100166a;

        f(qb.o<? super T, ? extends org.reactivestreams.u<U>> oVar) {
            this.f100166a = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.reactivestreams.u<T> apply(T t10) throws Exception {
            org.reactivestreams.u<U> uVarApply = this.f100166a.apply(t10);
            io.reactivex.internal.functions.b.g(uVarApply, "The itemDelay returned a null Publisher");
            return new h4(uVarApply, 1L).map(io.reactivex.internal.functions.a.n(t10)).defaultIfEmpty(t10);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class g<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.l<T> f100167a;

        g(io.reactivex.l<T> lVar) {
            this.f100167a = lVar;
        }

        public io.reactivex.flowables.a<T> a() {
            return this.f100167a.replay();
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            return this.f100167a.replay();
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class h<T, R> implements qb.o<io.reactivex.l<T>, org.reactivestreams.u<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super io.reactivex.l<T>, ? extends org.reactivestreams.u<R>> f100168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.j0 f100169b;

        h(qb.o<? super io.reactivex.l<T>, ? extends org.reactivestreams.u<R>> oVar, io.reactivex.j0 j0Var) {
            this.f100168a = oVar;
            this.f100169b = j0Var;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.reactivestreams.u<R> apply(io.reactivex.l<T> lVar) throws Exception {
            org.reactivestreams.u<R> uVarApply = this.f100168a.apply(lVar);
            io.reactivex.internal.functions.b.g(uVarApply, "The selector returned a null Publisher");
            return io.reactivex.l.fromPublisher(uVarApply).observeOn(this.f100169b);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    public enum i implements qb.g<org.reactivestreams.w> {
        INSTANCE;

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(org.reactivestreams.w wVar) throws Exception {
            wVar.request(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class j<T, S> implements qb.c<S, io.reactivex.k<T>, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.b<S, io.reactivex.k<T>> f100170a;

        j(qb.b<S, io.reactivex.k<T>> bVar) {
            this.f100170a = bVar;
        }

        public S a(S s10, io.reactivex.k<T> kVar) throws Exception {
            this.f100170a.accept(s10, kVar);
            return s10;
        }

        @Override // qb.c
        public Object apply(Object obj, Object obj2) throws Exception {
            this.f100170a.accept(obj, (io.reactivex.k) obj2);
            return obj;
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class k<T, S> implements qb.c<S, io.reactivex.k<T>, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.g<io.reactivex.k<T>> f100171a;

        k(qb.g<io.reactivex.k<T>> gVar) {
            this.f100171a = gVar;
        }

        public S a(S s10, io.reactivex.k<T> kVar) throws Exception {
            this.f100171a.accept(kVar);
            return s10;
        }

        @Override // qb.c
        public Object apply(Object obj, Object obj2) throws Exception {
            this.f100171a.accept((io.reactivex.k) obj2);
            return obj;
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class l<T> implements qb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<T> f100172a;

        l(org.reactivestreams.v<T> vVar) {
            this.f100172a = vVar;
        }

        @Override // qb.a
        public void run() throws Exception {
            this.f100172a.onComplete();
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class m<T> implements qb.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<T> f100173a;

        m(org.reactivestreams.v<T> vVar) {
            this.f100173a = vVar;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            this.f100173a.onError(th);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class n<T> implements qb.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<T> f100174a;

        n(org.reactivestreams.v<T> vVar) {
            this.f100174a = vVar;
        }

        @Override // qb.g
        public void accept(T t10) throws Exception {
            this.f100174a.onNext(t10);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class o<T> implements Callable<io.reactivex.flowables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.l<T> f100175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f100176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f100177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.reactivex.j0 f100178d;

        o(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f100175a = lVar;
            this.f100176b = j10;
            this.f100177c = timeUnit;
            this.f100178d = j0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.flowables.a<T> call() {
            return this.f100175a.replay(this.f100176b, this.f100177c, this.f100178d);
        }
    }

    /* JADX INFO: compiled from: FlowableInternalHelper.java */
    static final class p<T, R> implements qb.o<List<org.reactivestreams.u<? extends T>>, org.reactivestreams.u<? extends R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super Object[], ? extends R> f100179a;

        p(qb.o<? super Object[], ? extends R> oVar) {
            this.f100179a = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public org.reactivestreams.u<? extends R> apply(List<org.reactivestreams.u<? extends T>> list) {
            return io.reactivex.l.zipIterable(list, this.f100179a, false, io.reactivex.l.bufferSize());
        }
    }

    private t1() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> qb.o<T, org.reactivestreams.u<U>> a(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return new c(oVar);
    }

    public static <T, U, R> qb.o<T, org.reactivestreams.u<R>> b(qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        return new e(cVar, oVar);
    }

    public static <T, U> qb.o<T, org.reactivestreams.u<T>> c(qb.o<? super T, ? extends org.reactivestreams.u<U>> oVar) {
        return new f(oVar);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> d(io.reactivex.l<T> lVar) {
        return new g(lVar);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> e(io.reactivex.l<T> lVar, int i10) {
        return new a(lVar, i10);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> f(io.reactivex.l<T> lVar, int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return new b(lVar, i10, j10, timeUnit, j0Var);
    }

    public static <T> Callable<io.reactivex.flowables.a<T>> g(io.reactivex.l<T> lVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return new o(lVar, j10, timeUnit, j0Var);
    }

    public static <T, R> qb.o<io.reactivex.l<T>, org.reactivestreams.u<R>> h(qb.o<? super io.reactivex.l<T>, ? extends org.reactivestreams.u<R>> oVar, io.reactivex.j0 j0Var) {
        return new h(oVar, j0Var);
    }

    public static <T, S> qb.c<S, io.reactivex.k<T>, S> i(qb.b<S, io.reactivex.k<T>> bVar) {
        return new j(bVar);
    }

    public static <T, S> qb.c<S, io.reactivex.k<T>, S> j(qb.g<io.reactivex.k<T>> gVar) {
        return new k(gVar);
    }

    public static <T> qb.a k(org.reactivestreams.v<T> vVar) {
        return new l(vVar);
    }

    public static <T> qb.g<Throwable> l(org.reactivestreams.v<T> vVar) {
        return new m(vVar);
    }

    public static <T> qb.g<T> m(org.reactivestreams.v<T> vVar) {
        return new n(vVar);
    }

    public static <T, R> qb.o<List<org.reactivestreams.u<? extends T>>, org.reactivestreams.u<? extends R>> n(qb.o<? super Object[], ? extends R> oVar) {
        return new p(oVar);
    }
}