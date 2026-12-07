package io.reactivex;

import io.reactivex.internal.operators.flowable.e1;
import io.reactivex.internal.operators.flowable.u3;
import io.reactivex.internal.operators.observable.g3;
import io.reactivex.internal.operators.single.s0;
import io.reactivex.internal.operators.single.t0;
import io.reactivex.internal.operators.single.u0;
import io.reactivex.internal.operators.single.v0;
import io.reactivex.internal.operators.single.w0;
import io.reactivex.internal.operators.single.x0;
import io.reactivex.internal.operators.single.y0;
import io.reactivex.internal.operators.single.z0;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Single.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class k0<T> implements q0<T> {
    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> amb(Iterable<? extends q0<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.a(null, iterable));
    }

    @pb.d
    @pb.h("none")
    public static <T> k0<T> ambArray(q0<? extends T>... q0VarArr) {
        return q0VarArr.length == 0 ? error(io.reactivex.internal.operators.single.h0.a()) : q0VarArr.length == 1 ? wrap(q0VarArr[0]) : io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.a(q0VarArr, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(Iterable<? extends q0<? extends T>> iterable) {
        return concat(l.fromIterable(iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatArray(q0<? extends T>... q0VarArr) {
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.x(l.fromArray(q0VarArr), io.reactivex.internal.operators.single.h0.c(), 2, io.reactivex.internal.util.j.BOUNDARY));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatArrayEager(q0<? extends T>... q0VarArr) {
        return l.fromArray(q0VarArr).concatMapEager(io.reactivex.internal.operators.single.h0.c());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatEager(org.reactivestreams.u<? extends q0<? extends T>> uVar) {
        return l.fromPublisher(uVar).concatMapEager(io.reactivex.internal.operators.single.h0.c());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> create(o0<T> o0Var) {
        io.reactivex.internal.functions.b.g(o0Var, "source is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.d(o0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> defer(Callable<? extends q0<? extends T>> callable) {
        io.reactivex.internal.functions.b.g(callable, "singleSupplier is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.e(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<Boolean> equals(q0<? extends T> q0Var, q0<? extends T> q0Var2) {
        io.reactivex.internal.functions.b.g(q0Var, "first is null");
        io.reactivex.internal.functions.b.g(q0Var2, "second is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.v(q0Var, q0Var2));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> error(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.b.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.w(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> fromCallable(Callable<? extends T> callable) {
        io.reactivex.internal.functions.b.g(callable, "callable is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.d0(callable));
    }

    @pb.d
    @pb.h("none")
    public static <T> k0<T> fromFuture(Future<? extends T> future) {
        return toSingle(l.fromFuture(future));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> fromObservable(g0<? extends T> g0Var) {
        io.reactivex.internal.functions.b.g(g0Var, "observableSource is null");
        return io.reactivex.plugins.a.S(new g3(g0Var, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public static <T> k0<T> fromPublisher(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "publisher is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.e0(uVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> just(T t10) {
        io.reactivex.internal.functions.b.g(t10, "item is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.i0(t10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(Iterable<? extends q0<? extends T>> iterable) {
        return merge(l.fromIterable(iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(Iterable<? extends q0<? extends T>> iterable) {
        return mergeDelayError(l.fromIterable(iterable));
    }

    @pb.d
    @pb.h("none")
    public static <T> k0<T> never() {
        return io.reactivex.plugins.a.S(io.reactivex.internal.operators.single.m0.f102887a);
    }

    private k0<T> timeout0(long j10, TimeUnit timeUnit, j0 j0Var, q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new s0(this, j10, timeUnit, j0Var, q0Var));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public static k0<Long> timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    private static <T> k0<T> toSingle(l<T> lVar) {
        return io.reactivex.plugins.a.S(new u3(lVar, null));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> unsafeCreate(q0<T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "onSubscribe is null");
        if (q0Var instanceof k0) {
            throw new IllegalArgumentException("unsafeCreate(Single) should be upgraded");
        }
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.f0(q0Var));
    }

    @pb.d
    @pb.h("none")
    public static <T, U> k0<T> using(Callable<U> callable, qb.o<? super U, ? extends q0<? extends T>> oVar, qb.g<? super U> gVar) {
        return using(callable, oVar, gVar, true);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> wrap(q0<T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "source is null");
        return q0Var instanceof k0 ? io.reactivex.plugins.a.S((k0) q0Var) : io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.f0(q0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T, R> k0<R> zip(Iterable<? extends q0<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.S(new z0(iterable, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T, R> k0<R> zipArray(qb.o<? super Object[], ? extends R> oVar, q0<? extends T>... q0VarArr) {
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        io.reactivex.internal.functions.b.g(q0VarArr, "sources is null");
        return q0VarArr.length == 0 ? error(new NoSuchElementException()) : io.reactivex.plugins.a.S(new y0(q0VarArr, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> ambWith(q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return ambArray(this, q0Var);
    }

    @pb.d
    @pb.h("none")
    public final <R> R as(@pb.f l0<T, ? extends R> l0Var) {
        io.reactivex.internal.functions.b.g(l0Var, "converter is null");
        return l0Var.a(this);
    }

    @pb.d
    @pb.h("none")
    public final T blockingGet() {
        io.reactivex.internal.observers.h hVar = new io.reactivex.internal.observers.h(1);
        subscribe(hVar);
        return (T) hVar.b();
    }

    @pb.d
    @pb.h("none")
    public final k0<T> cache() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.b(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> k0<U> cast(Class<? extends U> cls) {
        io.reactivex.internal.functions.b.g(cls, "clazz is null");
        return (k0<U>) map(io.reactivex.internal.functions.a.e(cls));
    }

    @pb.d
    @pb.h("none")
    public final <R> k0<R> compose(r0<? super T, ? extends R> r0Var) {
        io.reactivex.internal.functions.b.g(r0Var, "transformer is null");
        return wrap(r0Var.a(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> concatWith(q0<? extends T> q0Var) {
        return concat(this, q0Var);
    }

    @pb.d
    @pb.h("none")
    public final k0<Boolean> contains(Object obj) {
        return contains(obj, io.reactivex.internal.functions.b.d());
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final k0<T> delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> delaySubscription(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.g(this, iVar));
    }

    @pb.e
    @pb.f
    @pb.h("none")
    @pb.d
    public final <R> s<R> dematerialize(qb.o<? super T, a0<R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.single.k(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doAfterSuccess(qb.g<? super T> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onAfterSuccess is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.m(this, gVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doAfterTerminate(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onAfterTerminate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.n(this, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doFinally(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.o(this, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doOnDispose(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onDispose is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.p(this, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doOnError(qb.g<? super Throwable> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onError is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.q(this, gVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doOnEvent(qb.b<? super T, ? super Throwable> bVar) {
        io.reactivex.internal.functions.b.g(bVar, "onEvent is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.r(this, bVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doOnSubscribe(qb.g<? super io.reactivex.disposables.c> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onSubscribe is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.s(this, gVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> doOnSuccess(qb.g<? super T> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onSuccess is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.t(this, gVar));
    }

    @pb.e
    @pb.f
    @pb.h("none")
    @pb.d
    public final k0<T> doOnTerminate(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onTerminate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.u(this, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> filter(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.z(this, rVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> k0<R> flatMap(qb.o<? super T, ? extends q0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.x(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c flatMapCompletable(qb.o<? super T, ? extends i> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.single.y(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> flatMapMaybe(qb.o<? super T, ? extends y<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.single.b0(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> b0<R> flatMapObservable(qb.o<? super T, ? extends g0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.mixed.s(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> flatMapPublisher(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.single.c0(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<U> flattenAsFlowable(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.single.z(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> b0<U> flattenAsObservable(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.single.a0(this, oVar));
    }

    @pb.d
    @pb.h("none")
    public final k0<T> hide() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.g0(this));
    }

    @pb.d
    @pb.h("none")
    public final c ignoreElement() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.v(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> k0<R> lift(p0<? extends R, ? super T> p0Var) {
        io.reactivex.internal.functions.b.g(p0Var, "lift is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.j0(this, p0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> k0<R> map(qb.o<? super T, ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.k0(this, oVar));
    }

    @pb.e
    @pb.d
    @pb.h("none")
    public final k0<a0<T>> materialize() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.l0(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> mergeWith(q0<? extends T> q0Var) {
        return merge(this, q0Var);
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final k0<T> observeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.n0(this, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> onErrorResumeNext(k0<? extends T> k0Var) {
        io.reactivex.internal.functions.b.g(k0Var, "resumeSingleInCaseOfError is null");
        return onErrorResumeNext(io.reactivex.internal.functions.a.n(k0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> onErrorReturn(qb.o<Throwable, ? extends T> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.o0(this, oVar, null));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> onErrorReturnItem(T t10) {
        io.reactivex.internal.functions.b.g(t10, "value is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.o0(this, null, t10));
    }

    @pb.d
    @pb.h("none")
    public final k0<T> onTerminateDetach() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.l(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeat() {
        return toFlowable().repeat();
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeatUntil(qb.e eVar) {
        return toFlowable().repeatUntil(eVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeatWhen(qb.o<? super l<Object>, ? extends org.reactivestreams.u<?>> oVar) {
        return toFlowable().repeatWhen(oVar);
    }

    @pb.d
    @pb.h("none")
    public final k0<T> retry() {
        return toSingle(toFlowable().retry());
    }

    @pb.d
    @pb.h("none")
    public final k0<T> retryWhen(qb.o<? super l<Throwable>, ? extends org.reactivestreams.u<?>> oVar) {
        return toSingle(toFlowable().retryWhen(oVar));
    }

    @pb.h("none")
    public final io.reactivex.disposables.c subscribe() {
        return subscribe(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.f98618f);
    }

    protected abstract void subscribeActual(@pb.f n0<? super T> n0Var);

    @pb.f
    @pb.d
    @pb.h("custom")
    public final k0<T> subscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.q0(this, j0Var));
    }

    @pb.d
    @pb.h("none")
    public final <E extends n0<? super T>> E subscribeWith(E e10) {
        subscribe(e10);
        return e10;
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> takeUntil(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return takeUntil(new io.reactivex.internal.operators.completable.o0(iVar));
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.observers.n<T> test() {
        io.reactivex.observers.n<T> nVar = new io.reactivex.observers.n<>();
        subscribe(nVar);
        return nVar;
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final k0<T> timeout(long j10, TimeUnit timeUnit) {
        return timeout0(j10, timeUnit, io.reactivex.schedulers.b.a(), null);
    }

    @pb.d
    @pb.h("none")
    public final <R> R to(qb.o<? super k0<T>, R> oVar) {
        try {
            io.reactivex.internal.functions.b.g(oVar, "convert is null");
            return oVar.apply(this);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Deprecated
    @pb.d
    @pb.h("none")
    public final c toCompletable() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.v(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> toFlowable() {
        return this instanceof rb.b ? ((rb.b) this).c() : io.reactivex.plugins.a.P(new u0(this));
    }

    @pb.d
    @pb.h("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new io.reactivex.internal.observers.r());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.d
    @pb.h("none")
    public final s<T> toMaybe() {
        return this instanceof rb.c ? ((rb.c) this).b() : io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.n0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.d
    @pb.h("none")
    public final b0<T> toObservable() {
        return this instanceof rb.d ? ((rb.d) this).a() : io.reactivex.plugins.a.R(new v0(this));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final k0<T> unsubscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new w0(this, j0Var));
    }

    @pb.d
    @pb.h("none")
    public final <U, R> k0<R> zipWith(q0<U> q0Var, qb.c<? super T, ? super U, ? extends R> cVar) {
        return zip(this, q0Var, cVar);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> b0<T> concat(g0<? extends q0<? extends T>> g0Var) {
        io.reactivex.internal.functions.b.g(g0Var, "sources is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.observable.v(g0Var, io.reactivex.internal.operators.single.h0.d(), 2, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatEager(Iterable<? extends q0<? extends T>> iterable) {
        return l.fromIterable(iterable).concatMapEager(io.reactivex.internal.operators.single.h0.c());
    }

    @pb.d
    @pb.h("none")
    public static <T> k0<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        return toSingle(l.fromFuture(future, j10, timeUnit));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(org.reactivestreams.u<? extends q0<? extends T>> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        return io.reactivex.plugins.a.P(new e1(uVar, io.reactivex.internal.operators.single.h0.c(), false, Integer.MAX_VALUE, l.bufferSize()));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends q0<? extends T>> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        return io.reactivex.plugins.a.P(new e1(uVar, io.reactivex.internal.operators.single.h0.c(), true, Integer.MAX_VALUE, l.bufferSize()));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public static k0<Long> timer(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new t0(j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T, U> k0<T> using(Callable<U> callable, qb.o<? super U, ? extends q0<? extends T>> oVar, qb.g<? super U> gVar, boolean z10) {
        io.reactivex.internal.functions.b.g(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.b.g(oVar, "singleFunction is null");
        io.reactivex.internal.functions.b.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.S(new x0(callable, oVar, gVar, z10));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<Boolean> contains(Object obj, qb.d<Object, Object> dVar) {
        io.reactivex.internal.functions.b.g(obj, "value is null");
        io.reactivex.internal.functions.b.g(dVar, "comparer is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.c(this, obj, dVar));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final k0<T> delay(long j10, TimeUnit timeUnit, boolean z10) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeat(long j10) {
        return toFlowable().repeat(j10);
    }

    @pb.d
    @pb.h("none")
    public final k0<T> retry(long j10) {
        return toSingle(toFlowable().retry(j10));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.b<? super T, ? super Throwable> bVar) {
        io.reactivex.internal.functions.b.g(bVar, "onCallback is null");
        io.reactivex.internal.observers.d dVar = new io.reactivex.internal.observers.d(bVar);
        subscribe(dVar);
        return dVar;
    }

    @pb.d
    @pb.h("custom")
    public final k0<T> timeout(long j10, TimeUnit timeUnit, j0 j0Var) {
        return timeout0(j10, timeUnit, j0Var, null);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> error(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "exception is null");
        return error((Callable<? extends Throwable>) io.reactivex.internal.functions.a.m(th));
    }

    @pb.d
    @pb.h("custom")
    public static <T> k0<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit, j0 j0Var) {
        return toSingle(l.fromFuture(future, j10, timeUnit, j0Var));
    }

    @pb.d
    @pb.h("custom")
    public final k0<T> delay(long j10, TimeUnit timeUnit, j0 j0Var) {
        return delay(j10, timeUnit, j0Var, false);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> k0<T> delaySubscription(q0<U> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.j(this, q0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> onErrorResumeNext(qb.o<? super Throwable, ? extends q0<? extends T>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "resumeFunctionInCaseOfError is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.p0(this, oVar));
    }

    @pb.d
    @pb.h("none")
    public final k0<T> retry(qb.d<? super Integer, ? super Throwable> dVar) {
        return toSingle(toFlowable().retry(dVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <E> k0<T> takeUntil(org.reactivestreams.u<E> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.r0(this, uVar));
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.observers.n<T> test(boolean z10) {
        io.reactivex.observers.n<T> nVar = new io.reactivex.observers.n<>();
        if (z10) {
            nVar.dispose();
        }
        subscribe(nVar);
        return nVar;
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final k0<T> timeout(long j10, TimeUnit timeUnit, j0 j0Var, q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return timeout0(j10, timeUnit, j0Var, q0Var);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(org.reactivestreams.u<? extends q0<? extends T>> uVar) {
        return concat(uVar, 2);
    }

    @pb.d
    @pb.h("custom")
    public static <T> k0<T> fromFuture(Future<? extends T> future, j0 j0Var) {
        return toSingle(l.fromFuture(future, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<T> merge(q0<? extends q0<? extends T>> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "source is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.x(q0Var, io.reactivex.internal.functions.a.k()));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(q0<? extends T> q0Var, q0<? extends T> q0Var2) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        return mergeDelayError(l.fromArray(q0Var, q0Var2));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, qb.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        return zipArray(io.reactivex.internal.functions.a.x(cVar), q0Var, q0Var2);
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final k0<T> delay(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.f(this, j10, timeUnit, j0Var, z10));
    }

    @pb.d
    @pb.h("none")
    public final k0<T> retry(long j10, qb.r<? super Throwable> rVar) {
        return toSingle(toFlowable().retry(j10, rVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(org.reactivestreams.u<? extends q0<? extends T>> uVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.a0(uVar, io.reactivex.internal.operators.single.h0.c(), i10, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> k0<T> delaySubscription(g0<U> g0Var) {
        io.reactivex.internal.functions.b.g(g0Var, "other is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.h(this, g0Var));
    }

    @pb.d
    @pb.h("none")
    public final k0<T> retry(qb.r<? super Throwable> rVar) {
        return toSingle(toFlowable().retry(rVar));
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar) {
        return subscribe(gVar, io.reactivex.internal.functions.a.f98618f);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <E> k0<T> takeUntil(q0<? extends E> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return takeUntil(new u0(q0Var));
    }

    @pb.f
    @pb.d
    @pb.h("io.reactivex:computation")
    public final k0<T> timeout(long j10, TimeUnit timeUnit, q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return timeout0(j10, timeUnit, io.reactivex.schedulers.b.a(), q0Var);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(q0<? extends T> q0Var, q0<? extends T> q0Var2) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        return merge(l.fromArray(q0Var, q0Var2));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2) {
        io.reactivex.internal.functions.b.g(gVar, "onSuccess is null");
        io.reactivex.internal.functions.b.g(gVar2, "onError is null");
        io.reactivex.internal.observers.k kVar = new io.reactivex.internal.observers.k(gVar, gVar2);
        subscribe(kVar);
        return kVar;
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(q0<? extends T> q0Var, q0<? extends T> q0Var2, q0<? extends T> q0Var3) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        return mergeDelayError(l.fromArray(q0Var, q0Var2, q0Var3));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, qb.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        return zipArray(io.reactivex.internal.functions.a.y(hVar), q0Var, q0Var2, q0Var3);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> k0<T> delaySubscription(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.i(this, uVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(q0<? extends T> q0Var, q0<? extends T> q0Var2) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        return concat(l.fromArray(q0Var, q0Var2));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(q0<? extends T> q0Var, q0<? extends T> q0Var2, q0<? extends T> q0Var3) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        return merge(l.fromArray(q0Var, q0Var2, q0Var3));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final k0<T> delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.d
    @pb.h("custom")
    public final k0<T> delaySubscription(long j10, TimeUnit timeUnit, j0 j0Var) {
        return delaySubscription(b0.P6(j10, timeUnit, j0Var));
    }

    @Override // io.reactivex.q0
    @pb.h("none")
    public final void subscribe(n0<? super T> n0Var) {
        io.reactivex.internal.functions.b.g(n0Var, "observer is null");
        n0<? super T> n0VarG0 = io.reactivex.plugins.a.g0(this, n0Var);
        io.reactivex.internal.functions.b.g(n0VarG0, "The RxJavaPlugins.onSubscribe hook returned a null SingleObserver. Please check the handler provided to RxJavaPlugins.setOnSingleSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(n0VarG0);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(q0<? extends T> q0Var, q0<? extends T> q0Var2, q0<? extends T> q0Var3) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        return concat(l.fromArray(q0Var, q0Var2, q0Var3));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(q0<? extends T> q0Var, q0<? extends T> q0Var2, q0<? extends T> q0Var3, q0<? extends T> q0Var4) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        return mergeDelayError(l.fromArray(q0Var, q0Var2, q0Var3, q0Var4));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, q0<? extends T4> q0Var4, qb.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        return zipArray(io.reactivex.internal.functions.a.z(iVar), q0Var, q0Var2, q0Var3, q0Var4);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(q0<? extends T> q0Var, q0<? extends T> q0Var2, q0<? extends T> q0Var3, q0<? extends T> q0Var4) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        return merge(l.fromArray(q0Var, q0Var2, q0Var3, q0Var4));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(q0<? extends T> q0Var, q0<? extends T> q0Var2, q0<? extends T> q0Var3, q0<? extends T> q0Var4) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        return concat(l.fromArray(q0Var, q0Var2, q0Var3, q0Var4));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, q0<? extends T4> q0Var4, q0<? extends T5> q0Var5, qb.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        io.reactivex.internal.functions.b.g(q0Var5, "source5 is null");
        return zipArray(io.reactivex.internal.functions.a.A(jVar), q0Var, q0Var2, q0Var3, q0Var4, q0Var5);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, q0<? extends T4> q0Var4, q0<? extends T5> q0Var5, q0<? extends T6> q0Var6, qb.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        io.reactivex.internal.functions.b.g(q0Var5, "source5 is null");
        io.reactivex.internal.functions.b.g(q0Var6, "source6 is null");
        return zipArray(io.reactivex.internal.functions.a.B(kVar), q0Var, q0Var2, q0Var3, q0Var4, q0Var5, q0Var6);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, q0<? extends T4> q0Var4, q0<? extends T5> q0Var5, q0<? extends T6> q0Var6, q0<? extends T7> q0Var7, qb.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        io.reactivex.internal.functions.b.g(q0Var5, "source5 is null");
        io.reactivex.internal.functions.b.g(q0Var6, "source6 is null");
        io.reactivex.internal.functions.b.g(q0Var7, "source7 is null");
        return zipArray(io.reactivex.internal.functions.a.C(lVar), q0Var, q0Var2, q0Var3, q0Var4, q0Var5, q0Var6, q0Var7);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, q0<? extends T4> q0Var4, q0<? extends T5> q0Var5, q0<? extends T6> q0Var6, q0<? extends T7> q0Var7, q0<? extends T8> q0Var8, qb.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        io.reactivex.internal.functions.b.g(q0Var5, "source5 is null");
        io.reactivex.internal.functions.b.g(q0Var6, "source6 is null");
        io.reactivex.internal.functions.b.g(q0Var7, "source7 is null");
        io.reactivex.internal.functions.b.g(q0Var8, "source8 is null");
        return zipArray(io.reactivex.internal.functions.a.D(mVar), q0Var, q0Var2, q0Var3, q0Var4, q0Var5, q0Var6, q0Var7, q0Var8);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> k0<R> zip(q0<? extends T1> q0Var, q0<? extends T2> q0Var2, q0<? extends T3> q0Var3, q0<? extends T4> q0Var4, q0<? extends T5> q0Var5, q0<? extends T6> q0Var6, q0<? extends T7> q0Var7, q0<? extends T8> q0Var8, q0<? extends T9> q0Var9, qb.n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        io.reactivex.internal.functions.b.g(q0Var, "source1 is null");
        io.reactivex.internal.functions.b.g(q0Var2, "source2 is null");
        io.reactivex.internal.functions.b.g(q0Var3, "source3 is null");
        io.reactivex.internal.functions.b.g(q0Var4, "source4 is null");
        io.reactivex.internal.functions.b.g(q0Var5, "source5 is null");
        io.reactivex.internal.functions.b.g(q0Var6, "source6 is null");
        io.reactivex.internal.functions.b.g(q0Var7, "source7 is null");
        io.reactivex.internal.functions.b.g(q0Var8, "source8 is null");
        io.reactivex.internal.functions.b.g(q0Var9, "source9 is null");
        return zipArray(io.reactivex.internal.functions.a.E(nVar), q0Var, q0Var2, q0Var3, q0Var4, q0Var5, q0Var6, q0Var7, q0Var8, q0Var9);
    }
}