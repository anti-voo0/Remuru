package io.reactivex.internal.operators.observable;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableInternalHelper.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o1 {

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class a<T> implements Callable<io.reactivex.observables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.b0<T> f101959a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f101960b;

        a(io.reactivex.b0<T> b0Var, int i10) {
            this.f101959a = b0Var;
            this.f101960b = i10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.observables.a<T> call() {
            return this.f101959a.E4(this.f101960b);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class b<T> implements Callable<io.reactivex.observables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.b0<T> f101961a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f101962b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f101963c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TimeUnit f101964d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final io.reactivex.j0 f101965e;

        b(io.reactivex.b0<T> b0Var, int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f101961a = b0Var;
            this.f101962b = i10;
            this.f101963c = j10;
            this.f101964d = timeUnit;
            this.f101965e = j0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.observables.a<T> call() {
            return this.f101961a.G4(this.f101962b, this.f101963c, this.f101964d, this.f101965e);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class c<T, U> implements qb.o<T, io.reactivex.g0<U>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super T, ? extends Iterable<? extends U>> f101966a;

        c(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
            this.f101966a = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.g0<U> apply(T t10) throws Exception {
            Iterable<? extends U> iterableApply = this.f101966a.apply(t10);
            io.reactivex.internal.functions.b.g(iterableApply, "The mapper returned a null Iterable");
            return new f1(iterableApply);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class d<U, R, T> implements qb.o<U, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.c<? super T, ? super U, ? extends R> f101967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f101968b;

        d(qb.c<? super T, ? super U, ? extends R> cVar, T t10) {
            this.f101967a = cVar;
            this.f101968b = t10;
        }

        @Override // qb.o
        public R apply(U u10) throws Exception {
            return this.f101967a.apply(this.f101968b, u10);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class e<T, R, U> implements qb.o<T, io.reactivex.g0<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.c<? super T, ? super U, ? extends R> f101969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final qb.o<? super T, ? extends io.reactivex.g0<? extends U>> f101970b;

        e(qb.c<? super T, ? super U, ? extends R> cVar, qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar) {
            this.f101969a = cVar;
            this.f101970b = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.g0<R> apply(T t10) throws Exception {
            io.reactivex.g0<? extends U> g0VarApply = this.f101970b.apply(t10);
            io.reactivex.internal.functions.b.g(g0VarApply, "The mapper returned a null ObservableSource");
            return new w1(g0VarApply, new d(this.f101969a, t10));
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class f<T, U> implements qb.o<T, io.reactivex.g0<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<U>> f101971a;

        f(qb.o<? super T, ? extends io.reactivex.g0<U>> oVar) {
            this.f101971a = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.g0<T> apply(T t10) throws Exception {
            io.reactivex.g0<U> g0VarApply = this.f101971a.apply(t10);
            io.reactivex.internal.functions.b.g(g0VarApply, "The itemDelay returned a null ObservableSource");
            return new p3(g0VarApply, 1L).z3(io.reactivex.internal.functions.a.n(t10)).u1(t10);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    enum g implements qb.o<Object, Object> {
        INSTANCE;

        @Override // qb.o
        public Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class h<T> implements qb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<T> f101972a;

        h(io.reactivex.i0<T> i0Var) {
            this.f101972a = i0Var;
        }

        @Override // qb.a
        public void run() throws Exception {
            this.f101972a.onComplete();
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class i<T> implements qb.g<Throwable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<T> f101973a;

        i(io.reactivex.i0<T> i0Var) {
            this.f101973a = i0Var;
        }

        @Override // qb.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th) throws Exception {
            this.f101973a.onError(th);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class j<T> implements qb.g<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<T> f101974a;

        j(io.reactivex.i0<T> i0Var) {
            this.f101974a = i0Var;
        }

        @Override // qb.g
        public void accept(T t10) throws Exception {
            this.f101974a.onNext(t10);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class k<T> implements Callable<io.reactivex.observables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.b0<T> f101975a;

        k(io.reactivex.b0<T> b0Var) {
            this.f101975a = b0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.observables.a<T> call() {
            io.reactivex.b0<T> b0Var = this.f101975a;
            b0Var.getClass();
            return t2.x8(b0Var);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class l<T, R> implements qb.o<io.reactivex.b0<T>, io.reactivex.g0<R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super io.reactivex.b0<T>, ? extends io.reactivex.g0<R>> f101976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final io.reactivex.j0 f101977b;

        l(qb.o<? super io.reactivex.b0<T>, ? extends io.reactivex.g0<R>> oVar, io.reactivex.j0 j0Var) {
            this.f101976a = oVar;
            this.f101977b = j0Var;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.g0<R> apply(io.reactivex.b0<T> b0Var) throws Exception {
            io.reactivex.g0<R> g0VarApply = this.f101976a.apply(b0Var);
            io.reactivex.internal.functions.b.g(g0VarApply, "The selector returned a null ObservableSource");
            return io.reactivex.b0.O7(g0VarApply).a4(this.f101977b);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class m<T, S> implements qb.c<S, io.reactivex.k<T>, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.b<S, io.reactivex.k<T>> f101978a;

        m(qb.b<S, io.reactivex.k<T>> bVar) {
            this.f101978a = bVar;
        }

        public S a(S s10, io.reactivex.k<T> kVar) throws Exception {
            this.f101978a.accept(s10, kVar);
            return s10;
        }

        @Override // qb.c
        public Object apply(Object obj, Object obj2) throws Exception {
            this.f101978a.accept(obj, (io.reactivex.k) obj2);
            return obj;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class n<T, S> implements qb.c<S, io.reactivex.k<T>, S> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.g<io.reactivex.k<T>> f101979a;

        n(qb.g<io.reactivex.k<T>> gVar) {
            this.f101979a = gVar;
        }

        public S a(S s10, io.reactivex.k<T> kVar) throws Exception {
            this.f101979a.accept(kVar);
            return s10;
        }

        @Override // qb.c
        public Object apply(Object obj, Object obj2) throws Exception {
            this.f101979a.accept((io.reactivex.k) obj2);
            return obj;
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class o<T> implements Callable<io.reactivex.observables.a<T>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.b0<T> f101980a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f101981b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TimeUnit f101982c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final io.reactivex.j0 f101983d;

        o(io.reactivex.b0<T> b0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f101980a = b0Var;
            this.f101981b = j10;
            this.f101982c = timeUnit;
            this.f101983d = j0Var;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.observables.a<T> call() {
            return this.f101980a.J4(this.f101981b, this.f101982c, this.f101983d);
        }
    }

    /* JADX INFO: compiled from: ObservableInternalHelper.java */
    static final class p<T, R> implements qb.o<List<io.reactivex.g0<? extends T>>, io.reactivex.g0<? extends R>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final qb.o<? super Object[], ? extends R> f101984a;

        p(qb.o<? super Object[], ? extends R> oVar) {
            this.f101984a = oVar;
        }

        @Override // qb.o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public io.reactivex.g0<? extends R> apply(List<io.reactivex.g0<? extends T>> list) {
            return io.reactivex.b0.c8(list, this.f101984a, false, io.reactivex.l.bufferSize());
        }
    }

    private o1() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, U> qb.o<T, io.reactivex.g0<U>> a(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return new c(oVar);
    }

    public static <T, U, R> qb.o<T, io.reactivex.g0<R>> b(qb.o<? super T, ? extends io.reactivex.g0<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        return new e(cVar, oVar);
    }

    public static <T, U> qb.o<T, io.reactivex.g0<T>> c(qb.o<? super T, ? extends io.reactivex.g0<U>> oVar) {
        return new f(oVar);
    }

    public static <T> qb.a d(io.reactivex.i0<T> i0Var) {
        return new h(i0Var);
    }

    public static <T> qb.g<Throwable> e(io.reactivex.i0<T> i0Var) {
        return new i(i0Var);
    }

    public static <T> qb.g<T> f(io.reactivex.i0<T> i0Var) {
        return new j(i0Var);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> g(io.reactivex.b0<T> b0Var) {
        return new k(b0Var);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> h(io.reactivex.b0<T> b0Var, int i10) {
        return new a(b0Var, i10);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> i(io.reactivex.b0<T> b0Var, int i10, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return new b(b0Var, i10, j10, timeUnit, j0Var);
    }

    public static <T> Callable<io.reactivex.observables.a<T>> j(io.reactivex.b0<T> b0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        return new o(b0Var, j10, timeUnit, j0Var);
    }

    public static <T, R> qb.o<io.reactivex.b0<T>, io.reactivex.g0<R>> k(qb.o<? super io.reactivex.b0<T>, ? extends io.reactivex.g0<R>> oVar, io.reactivex.j0 j0Var) {
        return new l(oVar, j0Var);
    }

    public static <T, S> qb.c<S, io.reactivex.k<T>, S> l(qb.b<S, io.reactivex.k<T>> bVar) {
        return new m(bVar);
    }

    public static <T, S> qb.c<S, io.reactivex.k<T>, S> m(qb.g<io.reactivex.k<T>> gVar) {
        return new n(gVar);
    }

    public static <T, R> qb.o<List<io.reactivex.g0<? extends T>>, io.reactivex.g0<? extends R>> n(qb.o<? super Object[], ? extends R> oVar) {
        return new p(oVar);
    }
}