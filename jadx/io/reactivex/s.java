package io.reactivex;

import io.reactivex.internal.operators.maybe.a1;
import io.reactivex.internal.operators.maybe.b1;
import io.reactivex.internal.operators.maybe.c1;
import io.reactivex.internal.operators.maybe.d1;
import io.reactivex.internal.operators.maybe.e1;
import io.reactivex.internal.operators.maybe.f1;
import io.reactivex.internal.operators.maybe.g1;
import io.reactivex.internal.operators.maybe.h1;
import io.reactivex.internal.operators.maybe.i1;
import io.reactivex.internal.operators.maybe.j1;
import io.reactivex.internal.operators.maybe.k1;
import io.reactivex.internal.operators.maybe.l1;
import io.reactivex.internal.operators.maybe.m1;
import io.reactivex.internal.operators.maybe.n1;
import io.reactivex.internal.operators.maybe.o1;
import io.reactivex.internal.operators.maybe.p1;
import io.reactivex.internal.operators.maybe.q1;
import io.reactivex.internal.operators.maybe.r1;
import io.reactivex.internal.operators.maybe.s0;
import io.reactivex.internal.operators.maybe.s1;
import io.reactivex.internal.operators.maybe.t0;
import io.reactivex.internal.operators.maybe.t1;
import io.reactivex.internal.operators.maybe.u0;
import io.reactivex.internal.operators.maybe.u1;
import io.reactivex.internal.operators.maybe.v0;
import io.reactivex.internal.operators.maybe.w0;
import io.reactivex.internal.operators.maybe.x0;
import io.reactivex.internal.operators.maybe.y0;
import io.reactivex.internal.operators.maybe.z0;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Maybe.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class s<T> implements y<T> {
    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> amb(Iterable<? extends y<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.b(null, iterable));
    }

    @pb.d
    @pb.h("none")
    public static <T> s<T> ambArray(y<? extends T>... yVarArr) {
        return yVarArr.length == 0 ? empty() : yVarArr.length == 1 ? wrap(yVarArr[0]) : io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.b(yVarArr, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(Iterable<? extends y<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.maybe.g(iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatArray(y<? extends T>... yVarArr) {
        io.reactivex.internal.functions.b.g(yVarArr, "sources is null");
        return yVarArr.length == 0 ? l.empty() : yVarArr.length == 1 ? io.reactivex.plugins.a.P(new m1(yVarArr[0])) : io.reactivex.plugins.a.P(new io.reactivex.internal.operators.maybe.e(yVarArr));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArrayDelayError(y<? extends T>... yVarArr) {
        return yVarArr.length == 0 ? l.empty() : yVarArr.length == 1 ? io.reactivex.plugins.a.P(new m1(yVarArr[0])) : io.reactivex.plugins.a.P(new io.reactivex.internal.operators.maybe.f(yVarArr));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArrayEager(y<? extends T>... yVarArr) {
        return l.fromArray(yVarArr).concatMapEager(o1.INSTANCE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatDelayError(Iterable<? extends y<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return l.fromIterable(iterable).concatMapDelayError(o1.INSTANCE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatEager(Iterable<? extends y<? extends T>> iterable) {
        return l.fromIterable(iterable).concatMapEager(o1.INSTANCE);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> create(w<T> wVar) {
        io.reactivex.internal.functions.b.g(wVar, "onSubscribe is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.j(wVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> defer(Callable<? extends y<? extends T>> callable) {
        io.reactivex.internal.functions.b.g(callable, "maybeSupplier is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.k(callable));
    }

    @pb.d
    @pb.h("none")
    public static <T> s<T> empty() {
        return io.reactivex.plugins.a.Q(io.reactivex.internal.operators.maybe.u.f100912a);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> error(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "exception is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.w(th));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromAction(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "run is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.i0(aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromCallable(@pb.f Callable<? extends T> callable) {
        io.reactivex.internal.functions.b.g(callable, "callable is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.j0(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromCompletable(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "completableSource is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.k0(iVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromFuture(Future<? extends T> future) {
        io.reactivex.internal.functions.b.g(future, "future is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.l0(future, 0L, null));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromRunnable(Runnable runnable) {
        io.reactivex.internal.functions.b.g(runnable, "run is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.m0(runnable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromSingle(q0<T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "singleSource is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.n0(q0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> just(T t10) {
        io.reactivex.internal.functions.b.g(t10, "item is null");
        return io.reactivex.plugins.a.Q(new t0(t10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(Iterable<? extends y<? extends T>> iterable) {
        return merge(l.fromIterable(iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeArray(y<? extends T>... yVarArr) {
        io.reactivex.internal.functions.b.g(yVarArr, "sources is null");
        return yVarArr.length == 0 ? l.empty() : yVarArr.length == 1 ? io.reactivex.plugins.a.P(new m1(yVarArr[0])) : io.reactivex.plugins.a.P(new x0(yVarArr));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeArrayDelayError(y<? extends T>... yVarArr) {
        return yVarArr.length == 0 ? l.empty() : l.fromArray(yVarArr).flatMap((qb.o) o1.INSTANCE, true, yVarArr.length);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(Iterable<? extends y<? extends T>> iterable) {
        return l.fromIterable(iterable).flatMap((qb.o) o1.INSTANCE, true);
    }

    @pb.d
    @pb.h("none")
    public static <T> s<T> never() {
        return io.reactivex.plugins.a.Q(y0.f100955a);
    }

    @pb.d
    @pb.h("none")
    public static <T> k0<Boolean> sequenceEqual(y<? extends T> yVar, y<? extends T> yVar2) {
        return sequenceEqual(yVar, yVar2, io.reactivex.internal.functions.b.d());
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public static s<Long> timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> unsafeCreate(y<T> yVar) {
        if (yVar instanceof s) {
            throw new IllegalArgumentException("unsafeCreate(Maybe) should be upgraded");
        }
        io.reactivex.internal.functions.b.g(yVar, "onSubscribe is null");
        return io.reactivex.plugins.a.Q(new q1(yVar));
    }

    @pb.d
    @pb.h("none")
    public static <T, D> s<T> using(Callable<? extends D> callable, qb.o<? super D, ? extends y<? extends T>> oVar, qb.g<? super D> gVar) {
        return using(callable, oVar, gVar, true);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> wrap(y<T> yVar) {
        if (yVar instanceof s) {
            return io.reactivex.plugins.a.Q((s) yVar);
        }
        io.reactivex.internal.functions.b.g(yVar, "onSubscribe is null");
        return io.reactivex.plugins.a.Q(new q1(yVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T, R> s<R> zip(Iterable<? extends y<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.Q(new u1(iterable, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T, R> s<R> zipArray(qb.o<? super Object[], ? extends R> oVar, y<? extends T>... yVarArr) {
        io.reactivex.internal.functions.b.g(yVarArr, "sources is null");
        if (yVarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        return io.reactivex.plugins.a.Q(new t1(yVarArr, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> ambWith(y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return ambArray(this, yVar);
    }

    @pb.d
    @pb.h("none")
    public final <R> R as(@pb.f t<T, ? extends R> tVar) {
        io.reactivex.internal.functions.b.g(tVar, "converter is null");
        return tVar.a(this);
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
    public final s<T> cache() {
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.c(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> s<U> cast(Class<? extends U> cls) {
        io.reactivex.internal.functions.b.g(cls, "clazz is null");
        return (s<U>) map(io.reactivex.internal.functions.a.e(cls));
    }

    @pb.d
    @pb.h("none")
    public final <R> s<R> compose(z<? super T, ? extends R> zVar) {
        io.reactivex.internal.functions.b.g(zVar, "transformer is null");
        return wrap(zVar.a(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> concatMap(qb.o<? super T, ? extends y<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.h0(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> concatWith(y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return concat(this, yVar);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<Boolean> contains(Object obj) {
        io.reactivex.internal.functions.b.g(obj, "item is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.h(this, obj));
    }

    @pb.d
    @pb.h("none")
    public final k0<Long> count() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.i(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> defaultIfEmpty(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultItem is null");
        return switchIfEmpty(just(t10));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final s<T> delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U> s<T> delaySubscription(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "subscriptionIndicator is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.n(this, uVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doAfterSuccess(qb.g<? super T> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onAfterSuccess is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.q(this, gVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doAfterTerminate(qb.a aVar) {
        qb.g gVarH = io.reactivex.internal.functions.a.h();
        qb.g gVarH2 = io.reactivex.internal.functions.a.h();
        qb.g gVarH3 = io.reactivex.internal.functions.a.h();
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        io.reactivex.internal.functions.b.g(aVar, "onAfterTerminate is null");
        return io.reactivex.plugins.a.Q(new d1(this, gVarH, gVarH2, gVarH3, aVar2, aVar, aVar2));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doFinally(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.r(this, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doOnComplete(qb.a aVar) {
        qb.g gVarH = io.reactivex.internal.functions.a.h();
        qb.g gVarH2 = io.reactivex.internal.functions.a.h();
        qb.g gVarH3 = io.reactivex.internal.functions.a.h();
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        return io.reactivex.plugins.a.Q(new d1(this, gVarH, gVarH2, gVarH3, aVar, aVar2, aVar2));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doOnDispose(qb.a aVar) {
        qb.g gVarH = io.reactivex.internal.functions.a.h();
        qb.g gVarH2 = io.reactivex.internal.functions.a.h();
        qb.g gVarH3 = io.reactivex.internal.functions.a.h();
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        io.reactivex.internal.functions.b.g(aVar, "onDispose is null");
        return io.reactivex.plugins.a.Q(new d1(this, gVarH, gVarH2, gVarH3, aVar2, aVar2, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doOnError(qb.g<? super Throwable> gVar) {
        qb.g gVarH = io.reactivex.internal.functions.a.h();
        qb.g gVarH2 = io.reactivex.internal.functions.a.h();
        io.reactivex.internal.functions.b.g(gVar, "onError is null");
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return io.reactivex.plugins.a.Q(new d1(this, gVarH, gVarH2, gVar, aVar, aVar, aVar));
    }

    @pb.d
    @pb.h("none")
    public final s<T> doOnEvent(qb.b<? super T, ? super Throwable> bVar) {
        io.reactivex.internal.functions.b.g(bVar, "onEvent is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.s(this, bVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doOnSubscribe(qb.g<? super io.reactivex.disposables.c> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onSubscribe is null");
        qb.g gVarH = io.reactivex.internal.functions.a.h();
        qb.g gVarH2 = io.reactivex.internal.functions.a.h();
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return io.reactivex.plugins.a.Q(new d1(this, gVar, gVarH, gVarH2, aVar, aVar, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> doOnSuccess(qb.g<? super T> gVar) {
        qb.g gVarH = io.reactivex.internal.functions.a.h();
        io.reactivex.internal.functions.b.g(gVar, "onSuccess is null");
        qb.g gVarH2 = io.reactivex.internal.functions.a.h();
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return io.reactivex.plugins.a.Q(new d1(this, gVarH, gVar, gVarH2, aVar, aVar, aVar));
    }

    @pb.e
    @pb.f
    @pb.h("none")
    @pb.d
    public final s<T> doOnTerminate(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onTerminate is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.t(this, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> filter(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.y(this, rVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> flatMap(qb.o<? super T, ? extends y<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.h0(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c flatMapCompletable(qb.o<? super T, ? extends i> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.maybe.b0(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> b0<R> flatMapObservable(qb.o<? super T, ? extends g0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.mixed.j(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> flatMapPublisher(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.k(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> k0<R> flatMapSingle(qb.o<? super T, ? extends q0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.f0(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> flatMapSingleElement(qb.o<? super T, ? extends q0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.g0(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<U> flattenAsFlowable(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.maybe.c0(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> b0<U> flattenAsObservable(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.maybe.d0(this, oVar));
    }

    @pb.d
    @pb.h("none")
    public final s<T> hide() {
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.o0(this));
    }

    @pb.d
    @pb.h("none")
    public final c ignoreElement() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.maybe.q0(this));
    }

    @pb.d
    @pb.h("none")
    public final k0<Boolean> isEmpty() {
        return io.reactivex.plugins.a.S(new s0(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> lift(x<? extends R, ? super T> xVar) {
        io.reactivex.internal.functions.b.g(xVar, "lift is null");
        return io.reactivex.plugins.a.Q(new u0(this, xVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> map(qb.o<? super T, ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.Q(new v0(this, oVar));
    }

    @pb.e
    @pb.d
    @pb.h("none")
    public final k0<a0<T>> materialize() {
        return io.reactivex.plugins.a.S(new w0(this));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> mergeWith(y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return merge(this, yVar);
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final s<T> observeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new z0(this, j0Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> s<U> ofType(Class<U> cls) {
        io.reactivex.internal.functions.b.g(cls, "clazz is null");
        return filter(io.reactivex.internal.functions.a.l(cls)).cast(cls);
    }

    @pb.d
    @pb.h("none")
    public final s<T> onErrorComplete() {
        return onErrorComplete(io.reactivex.internal.functions.a.c());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> onErrorResumeNext(y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "next is null");
        return onErrorResumeNext(io.reactivex.internal.functions.a.n(yVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> onErrorReturn(qb.o<? super Throwable, ? extends T> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "valueSupplier is null");
        return io.reactivex.plugins.a.Q(new c1(this, oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> onErrorReturnItem(T t10) {
        io.reactivex.internal.functions.b.g(t10, "item is null");
        return onErrorReturn(io.reactivex.internal.functions.a.n(t10));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> onExceptionResumeNext(y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "next is null");
        return io.reactivex.plugins.a.Q(new b1(this, io.reactivex.internal.functions.a.n(yVar), false));
    }

    @pb.d
    @pb.h("none")
    public final s<T> onTerminateDetach() {
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.p(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeat() {
        return repeat(Long.MAX_VALUE);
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
    public final s<T> retry() {
        return retry(Long.MAX_VALUE, io.reactivex.internal.functions.a.c());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> retryUntil(qb.e eVar) {
        io.reactivex.internal.functions.b.g(eVar, "stop is null");
        return retry(Long.MAX_VALUE, io.reactivex.internal.functions.a.v(eVar));
    }

    @pb.d
    @pb.h("none")
    public final s<T> retryWhen(qb.o<? super l<Throwable>, ? extends org.reactivestreams.u<?>> oVar) {
        return toFlowable().retryWhen(oVar).singleElement();
    }

    @pb.h("none")
    public final io.reactivex.disposables.c subscribe() {
        return subscribe(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c);
    }

    protected abstract void subscribeActual(v<? super T> vVar);

    @pb.f
    @pb.d
    @pb.h("custom")
    public final s<T> subscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new e1(this, j0Var));
    }

    @pb.d
    @pb.h("none")
    public final <E extends v<? super T>> E subscribeWith(E e10) {
        subscribe(e10);
        return e10;
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> switchIfEmpty(y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return io.reactivex.plugins.a.Q(new f1(this, yVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> s<T> takeUntil(y<U> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return io.reactivex.plugins.a.Q(new h1(this, yVar));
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
    public final s<T> timeout(long j10, TimeUnit timeUnit) {
        return timeout(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> R to(qb.o<? super s<T>, R> oVar) {
        try {
            io.reactivex.internal.functions.b.g(oVar, "convert is null");
            return oVar.apply(this);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> toFlowable() {
        return this instanceof rb.b ? ((rb.b) this).c() : io.reactivex.plugins.a.P(new m1(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.d
    @pb.h("none")
    public final b0<T> toObservable() {
        return this instanceof rb.d ? ((rb.d) this).a() : io.reactivex.plugins.a.R(new n1(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> toSingle(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultValue is null");
        return io.reactivex.plugins.a.S(new p1(this, t10));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final s<T> unsubscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new r1(this, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U, R> s<R> zipWith(y<? extends U> yVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return zip(this, yVar, cVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(org.reactivestreams.u<? extends y<? extends T>> uVar) {
        return merge(uVar, Integer.MAX_VALUE);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> k0<Boolean> sequenceEqual(y<? extends T> yVar, y<? extends T> yVar2, qb.d<? super T, ? super T> dVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(dVar, "isEqual is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.maybe.v(yVar, yVar2, dVar));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public static s<Long> timer(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new l1(Math.max(0L, j10), timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T, D> s<T> using(Callable<? extends D> callable, qb.o<? super D, ? extends y<? extends T>> oVar, qb.g<? super D> gVar, boolean z10) {
        io.reactivex.internal.functions.b.g(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.b.g(oVar, "sourceSupplier is null");
        io.reactivex.internal.functions.b.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.Q(new s1(callable, oVar, gVar, z10));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final s<T> delay(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.l(this, Math.max(0L, j10), timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> onErrorComplete(qb.r<? super Throwable> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.Q(new a1(this, rVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeat(long j10) {
        return toFlowable().repeat(j10);
    }

    @pb.d
    @pb.h("none")
    public final s<T> retry(qb.d<? super Integer, ? super Throwable> dVar) {
        return toFlowable().retry(dVar).singleElement();
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar) {
        return subscribe(gVar, io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.f
    @pb.d
    @pb.h("io.reactivex:computation")
    public final s<T> timeout(long j10, TimeUnit timeUnit, y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "fallback is null");
        return timeout(j10, timeUnit, io.reactivex.schedulers.b.a(), yVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(y<? extends T> yVar, y<? extends T> yVar2) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        return concatArray(yVar, yVar2);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> error(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.b.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.x(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.b.g(future, "future is null");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.l0(future, j10, timeUnit));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(org.reactivestreams.u<? extends y<? extends T>> uVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "source is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.e1(uVar, o1.INSTANCE, false, i10, 1));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final s<T> delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <R> s<R> flatMap(qb.o<? super T, ? extends y<? extends R>> oVar, qb.o<? super Throwable, ? extends y<? extends R>> oVar2, Callable<? extends y<? extends R>> callable) {
        io.reactivex.internal.functions.b.g(oVar, "onSuccessMapper is null");
        io.reactivex.internal.functions.b.g(oVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.b.g(callable, "onCompleteSupplier is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.e0(this, oVar, oVar2, callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final s<T> onErrorResumeNext(qb.o<? super Throwable, ? extends y<? extends T>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.Q(new b1(this, oVar, true));
    }

    @pb.d
    @pb.h("none")
    public final s<T> retry(long j10) {
        return retry(j10, io.reactivex.internal.functions.a.c());
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2) {
        return subscribe(gVar, gVar2, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final k0<T> switchIfEmpty(q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return io.reactivex.plugins.a.S(new g1(this, q0Var));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U> s<T> takeUntil(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return io.reactivex.plugins.a.Q(new i1(this, uVar));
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

    @pb.d
    @pb.h("none")
    public final k0<T> toSingle() {
        return io.reactivex.plugins.a.S(new p1(this, null));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatEager(org.reactivestreams.u<? extends y<? extends T>> uVar) {
        return l.fromPublisher(uVar).concatMapEager(o1.INSTANCE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends y<? extends T>> uVar) {
        return mergeDelayError(uVar, Integer.MAX_VALUE);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, qb.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        return zipArray(io.reactivex.internal.functions.a.x(cVar), yVar, yVar2);
    }

    @pb.d
    @pb.h("custom")
    public final s<T> delaySubscription(long j10, TimeUnit timeUnit, j0 j0Var) {
        return delaySubscription(l.timer(j10, timeUnit, j0Var));
    }

    @pb.d
    @pb.h("none")
    public final s<T> retry(long j10, qb.r<? super Throwable> rVar) {
        return toFlowable().retry(j10, rVar).singleElement();
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar) {
        io.reactivex.internal.functions.b.g(gVar, "onSuccess is null");
        io.reactivex.internal.functions.b.g(gVar2, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        return (io.reactivex.disposables.c) subscribeWith(new io.reactivex.internal.operators.maybe.d(gVar, gVar2, aVar));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final s<T> timeout(long j10, TimeUnit timeUnit, j0 j0Var, y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "fallback is null");
        return timeout(timer(j10, timeUnit, j0Var), yVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatDelayError(org.reactivestreams.u<? extends y<? extends T>> uVar) {
        return l.fromPublisher(uVar).concatMapDelayError(o1.INSTANCE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends y<? extends T>> uVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "source is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.e1(uVar, o1.INSTANCE, true, i10, 1));
    }

    @pb.d
    @pb.h("none")
    public final T blockingGet(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultValue is null");
        io.reactivex.internal.observers.h hVar = new io.reactivex.internal.observers.h(1);
        subscribe(hVar);
        return (T) hVar.c(t10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U, V> s<T> delay(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "delayIndicator is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.m(this, uVar));
    }

    @pb.d
    @pb.h("none")
    public final s<T> retry(qb.r<? super Throwable> rVar) {
        return retry(Long.MAX_VALUE, rVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(y<? extends T> yVar, y<? extends T> yVar2, y<? extends T> yVar3) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        return concatArray(yVar, yVar2, yVar3);
    }

    @pb.d
    @pb.h("custom")
    public final s<T> timeout(long j10, TimeUnit timeUnit, j0 j0Var) {
        return timeout(timer(j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, qb.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        return zipArray(io.reactivex.internal.functions.a.y(hVar), yVar, yVar2, yVar3);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U, R> s<R> flatMap(qb.o<? super T, ? extends y<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.a0(this, oVar, cVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <U> s<T> timeout(y<U> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "timeoutIndicator is null");
        return io.reactivex.plugins.a.Q(new j1(this, yVar, null));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> s<T> merge(y<? extends y<? extends T>> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "source is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.h0(yVar, io.reactivex.internal.functions.a.k()));
    }

    @Override // io.reactivex.y
    @pb.h("none")
    public final void subscribe(v<? super T> vVar) {
        io.reactivex.internal.functions.b.g(vVar, "observer is null");
        v<? super T> vVarE0 = io.reactivex.plugins.a.e0(this, vVar);
        io.reactivex.internal.functions.b.g(vVarE0, "The RxJavaPlugins.onSubscribe hook returned a null MaybeObserver. Please check the handler provided to RxJavaPlugins.setOnMaybeSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
        try {
            subscribeActual(vVarE0);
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
    @pb.d
    @pb.h("none")
    public final <U> s<T> timeout(y<U> yVar, y<? extends T> yVar2) {
        io.reactivex.internal.functions.b.g(yVar, "timeoutIndicator is null");
        io.reactivex.internal.functions.b.g(yVar2, "fallback is null");
        return io.reactivex.plugins.a.Q(new j1(this, yVar, yVar2));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(y<? extends T> yVar, y<? extends T> yVar2, y<? extends T> yVar3, y<? extends T> yVar4) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        return concatArray(yVar, yVar2, yVar3, yVar4);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(y<? extends T> yVar, y<? extends T> yVar2) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        return mergeArray(yVar, yVar2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(y<? extends T> yVar, y<? extends T> yVar2) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        return mergeArrayDelayError(yVar, yVar2);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, y<? extends T4> yVar4, qb.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        return zipArray(io.reactivex.internal.functions.a.z(iVar), yVar, yVar2, yVar3, yVar4);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U> s<T> timeout(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "timeoutIndicator is null");
        return io.reactivex.plugins.a.Q(new k1(this, uVar, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(y<? extends T> yVar, y<? extends T> yVar2, y<? extends T> yVar3) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        return mergeArray(yVar, yVar2, yVar3);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(y<? extends T> yVar, y<? extends T> yVar2, y<? extends T> yVar3) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        return mergeArrayDelayError(yVar, yVar2, yVar3);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U> s<T> timeout(org.reactivestreams.u<U> uVar, y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(uVar, "timeoutIndicator is null");
        io.reactivex.internal.functions.b.g(yVar, "fallback is null");
        return io.reactivex.plugins.a.Q(new k1(this, uVar, yVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concat(org.reactivestreams.u<? extends y<? extends T>> uVar) {
        return concat(uVar, 2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(org.reactivestreams.u<? extends y<? extends T>> uVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.a0(uVar, o1.INSTANCE, i10, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, y<? extends T4> yVar4, y<? extends T5> yVar5, qb.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(yVar5, "source5 is null");
        return zipArray(io.reactivex.internal.functions.a.A(jVar), yVar, yVar2, yVar3, yVar4, yVar5);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(y<? extends T> yVar, y<? extends T> yVar2, y<? extends T> yVar3, y<? extends T> yVar4) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        return mergeArray(yVar, yVar2, yVar3, yVar4);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(y<? extends T> yVar, y<? extends T> yVar2, y<? extends T> yVar3, y<? extends T> yVar4) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        return mergeArrayDelayError(yVar, yVar2, yVar3, yVar4);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, y<? extends T4> yVar4, y<? extends T5> yVar5, y<? extends T6> yVar6, qb.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(yVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(yVar6, "source6 is null");
        return zipArray(io.reactivex.internal.functions.a.B(kVar), yVar, yVar2, yVar3, yVar4, yVar5, yVar6);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, T7, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, y<? extends T4> yVar4, y<? extends T5> yVar5, y<? extends T6> yVar6, y<? extends T7> yVar7, qb.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(yVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(yVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(yVar7, "source7 is null");
        return zipArray(io.reactivex.internal.functions.a.C(lVar), yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, y<? extends T4> yVar4, y<? extends T5> yVar5, y<? extends T6> yVar6, y<? extends T7> yVar7, y<? extends T8> yVar8, qb.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(yVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(yVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(yVar7, "source7 is null");
        io.reactivex.internal.functions.b.g(yVar8, "source8 is null");
        return zipArray(io.reactivex.internal.functions.a.D(mVar), yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> s<R> zip(y<? extends T1> yVar, y<? extends T2> yVar2, y<? extends T3> yVar3, y<? extends T4> yVar4, y<? extends T5> yVar5, y<? extends T6> yVar6, y<? extends T7> yVar7, y<? extends T8> yVar8, y<? extends T9> yVar9, qb.n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        io.reactivex.internal.functions.b.g(yVar, "source1 is null");
        io.reactivex.internal.functions.b.g(yVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(yVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(yVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(yVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(yVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(yVar7, "source7 is null");
        io.reactivex.internal.functions.b.g(yVar8, "source8 is null");
        io.reactivex.internal.functions.b.g(yVar9, "source9 is null");
        return zipArray(io.reactivex.internal.functions.a.E(nVar), yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9);
    }
}