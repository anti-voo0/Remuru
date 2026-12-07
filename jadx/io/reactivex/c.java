package io.reactivex;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Completable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class c implements i {
    @pb.f
    @pb.d
    @pb.h("none")
    public static c amb(Iterable<? extends i> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.a(null, iterable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c ambArray(i... iVarArr) {
        io.reactivex.internal.functions.b.g(iVarArr, "sources is null");
        return iVarArr.length == 0 ? complete() : iVarArr.length == 1 ? wrap(iVarArr[0]) : io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.a(iVarArr, null));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c complete() {
        return io.reactivex.plugins.a.O(io.reactivex.internal.operators.completable.n.f98913a);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c concat(Iterable<? extends i> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.f(iterable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c concatArray(i... iVarArr) {
        io.reactivex.internal.functions.b.g(iVarArr, "sources is null");
        return iVarArr.length == 0 ? complete() : iVarArr.length == 1 ? wrap(iVarArr[0]) : io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.e(iVarArr));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c create(g gVar) {
        io.reactivex.internal.functions.b.g(gVar, "source is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.g(gVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c defer(Callable<? extends i> callable) {
        io.reactivex.internal.functions.b.g(callable, "completableSupplier");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.h(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    private c doOnLifecycle(qb.g<? super io.reactivex.disposables.c> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2, qb.a aVar3, qb.a aVar4) {
        io.reactivex.internal.functions.b.g(gVar, "onSubscribe is null");
        io.reactivex.internal.functions.b.g(gVar2, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.b.g(aVar2, "onTerminate is null");
        io.reactivex.internal.functions.b.g(aVar3, "onAfterTerminate is null");
        io.reactivex.internal.functions.b.g(aVar4, "onDispose is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.i0(this, gVar, gVar2, aVar, aVar2, aVar3, aVar4));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c error(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.b.g(callable, "errorSupplier is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.p(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c fromAction(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "run is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.q(aVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c fromCallable(Callable<?> callable) {
        io.reactivex.internal.functions.b.g(callable, "callable is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.r(callable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c fromFuture(Future<?> future) {
        io.reactivex.internal.functions.b.g(future, "future is null");
        return fromAction(io.reactivex.internal.functions.a.j(future));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> c fromMaybe(y<T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "maybe is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.maybe.q0(yVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> c fromObservable(g0<T> g0Var) {
        io.reactivex.internal.functions.b.g(g0Var, "observable is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.s(g0Var));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public static <T> c fromPublisher(org.reactivestreams.u<T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "publisher is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.t(uVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c fromRunnable(Runnable runnable) {
        io.reactivex.internal.functions.b.g(runnable, "run is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.u(runnable));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <T> c fromSingle(q0<T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "single is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.v(q0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c merge(Iterable<? extends i> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.e0(iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    private static c merge0(org.reactivestreams.u<? extends i> uVar, int i10, boolean z10) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.a0(uVar, i10, z10));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c mergeArray(i... iVarArr) {
        io.reactivex.internal.functions.b.g(iVarArr, "sources is null");
        return iVarArr.length == 0 ? complete() : iVarArr.length == 1 ? wrap(iVarArr[0]) : io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.b0(iVarArr));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c mergeArrayDelayError(i... iVarArr) {
        io.reactivex.internal.functions.b.g(iVarArr, "sources is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.c0(iVarArr));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c mergeDelayError(Iterable<? extends i> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.d0(iterable));
    }

    @pb.d
    @pb.h("none")
    public static c never() {
        return io.reactivex.plugins.a.O(io.reactivex.internal.operators.completable.f0.f98824a);
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    private c timeout0(long j10, TimeUnit timeUnit, j0 j0Var, i iVar) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.m0(this, j10, timeUnit, j0Var, iVar));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public static c timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    private static NullPointerException toNpe(Throwable th) {
        NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
        nullPointerException.initCause(th);
        return nullPointerException;
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c unsafeCreate(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "source is null");
        if (iVar instanceof c) {
            throw new IllegalArgumentException("Use of unsafeCreate(Completable)!");
        }
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.w(iVar));
    }

    @pb.d
    @pb.h("none")
    public static <R> c using(Callable<R> callable, qb.o<? super R, ? extends i> oVar, qb.g<? super R> gVar) {
        return using(callable, oVar, gVar, true);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c wrap(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "source is null");
        return iVar instanceof c ? io.reactivex.plugins.a.O((c) iVar) : io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.w(iVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c ambWith(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return ambArray(this, iVar);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <T> b0<T> andThen(g0<T> g0Var) {
        io.reactivex.internal.functions.b.g(g0Var, "next is null");
        return io.reactivex.plugins.a.R(new io.reactivex.internal.operators.mixed.a(this, g0Var));
    }

    @pb.d
    @pb.h("none")
    public final <R> R as(@pb.f d<? extends R> dVar) {
        io.reactivex.internal.functions.b.g(dVar, "converter is null");
        return dVar.a(this);
    }

    @pb.h("none")
    public final void blockingAwait() {
        io.reactivex.internal.observers.h hVar = new io.reactivex.internal.observers.h(1);
        subscribe(hVar);
        hVar.b();
    }

    @pb.g
    @pb.d
    @pb.h("none")
    public final Throwable blockingGet() {
        io.reactivex.internal.observers.h hVar = new io.reactivex.internal.observers.h(1);
        subscribe(hVar);
        return hVar.d();
    }

    @pb.d
    @pb.h("none")
    public final c cache() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.c(this));
    }

    @pb.d
    @pb.h("none")
    public final c compose(j jVar) {
        io.reactivex.internal.functions.b.g(jVar, "transformer is null");
        return wrap(jVar.a(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c concatWith(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.b(this, iVar));
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final c delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @pb.e
    @pb.d
    @pb.h("io.reactivex:computation")
    public final c delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.d
    @pb.h("none")
    public final c doAfterTerminate(qb.a aVar) {
        qb.g<? super io.reactivex.disposables.c> gVarH = io.reactivex.internal.functions.a.h();
        qb.g<? super Throwable> gVarH2 = io.reactivex.internal.functions.a.h();
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        return doOnLifecycle(gVarH, gVarH2, aVar2, aVar2, aVar, aVar2);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c doFinally(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.l(this, aVar));
    }

    @pb.d
    @pb.h("none")
    public final c doOnComplete(qb.a aVar) {
        qb.g<? super io.reactivex.disposables.c> gVarH = io.reactivex.internal.functions.a.h();
        qb.g<? super Throwable> gVarH2 = io.reactivex.internal.functions.a.h();
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        return doOnLifecycle(gVarH, gVarH2, aVar, aVar2, aVar2, aVar2);
    }

    @pb.d
    @pb.h("none")
    public final c doOnDispose(qb.a aVar) {
        qb.g<? super io.reactivex.disposables.c> gVarH = io.reactivex.internal.functions.a.h();
        qb.g<? super Throwable> gVarH2 = io.reactivex.internal.functions.a.h();
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        return doOnLifecycle(gVarH, gVarH2, aVar2, aVar2, aVar2, aVar);
    }

    @pb.d
    @pb.h("none")
    public final c doOnError(qb.g<? super Throwable> gVar) {
        qb.g<? super io.reactivex.disposables.c> gVarH = io.reactivex.internal.functions.a.h();
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return doOnLifecycle(gVarH, gVar, aVar, aVar, aVar, aVar);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c doOnEvent(qb.g<? super Throwable> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onEvent is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.m(this, gVar));
    }

    @pb.d
    @pb.h("none")
    public final c doOnSubscribe(qb.g<? super io.reactivex.disposables.c> gVar) {
        qb.g<? super Throwable> gVarH = io.reactivex.internal.functions.a.h();
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return doOnLifecycle(gVar, gVarH, aVar, aVar, aVar, aVar);
    }

    @pb.d
    @pb.h("none")
    public final c doOnTerminate(qb.a aVar) {
        qb.g<? super io.reactivex.disposables.c> gVarH = io.reactivex.internal.functions.a.h();
        qb.g<? super Throwable> gVarH2 = io.reactivex.internal.functions.a.h();
        qb.a aVar2 = io.reactivex.internal.functions.a.f98615c;
        return doOnLifecycle(gVarH, gVarH2, aVar2, aVar, aVar2, aVar2);
    }

    @pb.d
    @pb.h("none")
    public final c hide() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.x(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c lift(h hVar) {
        io.reactivex.internal.functions.b.g(hVar, "onLift is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.y(this, hVar));
    }

    @pb.e
    @pb.d
    @pb.h("none")
    public final <T> k0<a0<T>> materialize() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.completable.z(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c mergeWith(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return mergeArray(this, iVar);
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final c observeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.g0(this, j0Var));
    }

    @pb.d
    @pb.h("none")
    public final c onErrorComplete() {
        return onErrorComplete(io.reactivex.internal.functions.a.c());
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c onErrorResumeNext(qb.o<? super Throwable, ? extends i> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "errorMapper is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.j0(this, oVar));
    }

    @pb.d
    @pb.h("none")
    public final c onTerminateDetach() {
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.j(this));
    }

    @pb.d
    @pb.h("none")
    public final c repeat() {
        return fromPublisher(toFlowable().repeat());
    }

    @pb.d
    @pb.h("none")
    public final c repeatUntil(qb.e eVar) {
        return fromPublisher(toFlowable().repeatUntil(eVar));
    }

    @pb.d
    @pb.h("none")
    public final c repeatWhen(qb.o<? super l<Object>, ? extends org.reactivestreams.u<?>> oVar) {
        return fromPublisher(toFlowable().repeatWhen(oVar));
    }

    @pb.d
    @pb.h("none")
    public final c retry() {
        return fromPublisher(toFlowable().retry());
    }

    @pb.d
    @pb.h("none")
    public final c retryWhen(qb.o<? super l<Throwable>, ? extends org.reactivestreams.u<?>> oVar) {
        return fromPublisher(toFlowable().retryWhen(oVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c startWith(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return concatArray(iVar, this);
    }

    @pb.h("none")
    public final io.reactivex.disposables.c subscribe() {
        io.reactivex.internal.observers.o oVar = new io.reactivex.internal.observers.o();
        subscribe(oVar);
        return oVar;
    }

    protected abstract void subscribeActual(f fVar);

    @pb.f
    @pb.d
    @pb.h("custom")
    public final c subscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.k0(this, j0Var));
    }

    @pb.d
    @pb.h("none")
    public final <E extends f> E subscribeWith(E e10) {
        subscribe(e10);
        return e10;
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c takeUntil(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.l0(this, iVar));
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.observers.n<Void> test() {
        io.reactivex.observers.n<Void> nVar = new io.reactivex.observers.n<>();
        subscribe(nVar);
        return nVar;
    }

    @pb.d
    @pb.h("io.reactivex:computation")
    public final c timeout(long j10, TimeUnit timeUnit) {
        return timeout0(j10, timeUnit, io.reactivex.schedulers.b.a(), null);
    }

    @pb.d
    @pb.h("none")
    public final <U> U to(qb.o<? super c, U> oVar) {
        try {
            io.reactivex.internal.functions.b.g(oVar, "converter is null");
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
    public final <T> l<T> toFlowable() {
        return this instanceof rb.b ? ((rb.b) this).c() : io.reactivex.plugins.a.P(new io.reactivex.internal.operators.completable.o0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.d
    @pb.h("none")
    public final <T> s<T> toMaybe() {
        return this instanceof rb.c ? ((rb.c) this).b() : io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.k0(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.d
    @pb.h("none")
    public final <T> b0<T> toObservable() {
        return this instanceof rb.d ? ((rb.d) this).a() : io.reactivex.plugins.a.R(new io.reactivex.internal.operators.completable.p0(this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <T> k0<T> toSingle(Callable<? extends T> callable) {
        io.reactivex.internal.functions.b.g(callable, "completionValueSupplier is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.completable.q0(this, callable, null));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <T> k0<T> toSingleDefault(T t10) {
        io.reactivex.internal.functions.b.g(t10, "completionValue is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.completable.q0(this, null, t10));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final c unsubscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.k(this, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public static c timer(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.n0(j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static <R> c using(Callable<R> callable, qb.o<? super R, ? extends i> oVar, qb.g<? super R> gVar, boolean z10) {
        io.reactivex.internal.functions.b.g(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.b.g(oVar, "completableFunction is null");
        io.reactivex.internal.functions.b.g(gVar, "disposer is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.r0(callable, oVar, gVar, z10));
    }

    @pb.d
    @pb.h("custom")
    public final c delay(long j10, TimeUnit timeUnit, j0 j0Var) {
        return delay(j10, timeUnit, j0Var, false);
    }

    @pb.e
    @pb.d
    @pb.h("custom")
    public final c delaySubscription(long j10, TimeUnit timeUnit, j0 j0Var) {
        return timer(j10, timeUnit, j0Var).andThen(this);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final c onErrorComplete(qb.r<? super Throwable> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.h0(this, rVar));
    }

    @pb.d
    @pb.h("none")
    public final c repeat(long j10) {
        return fromPublisher(toFlowable().repeat(j10));
    }

    @pb.d
    @pb.h("none")
    public final c retry(qb.d<? super Integer, ? super Throwable> dVar) {
        return fromPublisher(toFlowable().retry(dVar));
    }

    @pb.f
    @pb.d
    @pb.h("io.reactivex:computation")
    public final c timeout(long j10, TimeUnit timeUnit, i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return timeout0(j10, timeUnit, io.reactivex.schedulers.b.a(), iVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static c concat(org.reactivestreams.u<? extends i> uVar) {
        return concat(uVar, 2);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public static c error(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "error is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.o(th));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public static c merge(org.reactivestreams.u<? extends i> uVar) {
        return merge0(uVar, Integer.MAX_VALUE, false);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public static c mergeDelayError(org.reactivestreams.u<? extends i> uVar) {
        return merge0(uVar, Integer.MAX_VALUE, true);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <T> l<T> andThen(org.reactivestreams.u<T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "next is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.b(this, uVar));
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final c delay(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.i(this, j10, timeUnit, j0Var, z10));
    }

    @pb.d
    @pb.h("none")
    public final c retry(long j10) {
        return fromPublisher(toFlowable().retry(j10));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <T> b0<T> startWith(b0<T> b0Var) {
        io.reactivex.internal.functions.b.g(b0Var, "other is null");
        return b0Var.m1(toObservable());
    }

    @pb.d
    @pb.h("none")
    public final io.reactivex.observers.n<Void> test(boolean z10) {
        io.reactivex.observers.n<Void> nVar = new io.reactivex.observers.n<>();
        if (z10) {
            nVar.dispose();
        }
        subscribe(nVar);
        return nVar;
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static c concat(org.reactivestreams.u<? extends i> uVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.d(uVar, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static c merge(org.reactivestreams.u<? extends i> uVar, int i10) {
        return merge0(uVar, i10, false);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static c mergeDelayError(org.reactivestreams.u<? extends i> uVar, int i10) {
        return merge0(uVar, i10, true);
    }

    @pb.d
    @pb.h("none")
    public final c retry(long j10, qb.r<? super Throwable> rVar) {
        return fromPublisher(toFlowable().retry(j10, rVar));
    }

    @Override // io.reactivex.i
    @pb.h("none")
    public final void subscribe(f fVar) {
        io.reactivex.internal.functions.b.g(fVar, "observer is null");
        try {
            f fVarD0 = io.reactivex.plugins.a.d0(this, fVar);
            io.reactivex.internal.functions.b.g(fVarD0, "The RxJavaPlugins.onSubscribe hook returned a null CompletableObserver. Please check the handler provided to RxJavaPlugins.setOnCompletableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(fVarD0);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
            throw toNpe(th);
        }
    }

    @pb.d
    @pb.h("custom")
    public final c timeout(long j10, TimeUnit timeUnit, j0 j0Var) {
        return timeout0(j10, timeUnit, j0Var, null);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <T> k0<T> andThen(q0<T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "next is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.single.g(q0Var, this));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final boolean blockingAwait(long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.observers.h hVar = new io.reactivex.internal.observers.h(1);
        subscribe(hVar);
        return hVar.a(j10, timeUnit);
    }

    @pb.g
    @pb.d
    @pb.h("none")
    public final Throwable blockingGet(long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.observers.h hVar = new io.reactivex.internal.observers.h(1);
        subscribe(hVar);
        return hVar.e(j10, timeUnit);
    }

    @pb.d
    @pb.h("none")
    public final c retry(qb.r<? super Throwable> rVar) {
        return fromPublisher(toFlowable().retry(rVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <T> l<T> startWith(org.reactivestreams.u<T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return toFlowable().startWith((org.reactivestreams.u) uVar);
    }

    @pb.f
    @pb.d
    @pb.h("custom")
    public final c timeout(long j10, TimeUnit timeUnit, j0 j0Var, i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return timeout0(j10, timeUnit, j0Var, iVar);
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final <T> s<T> andThen(y<T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "next is null");
        return io.reactivex.plugins.a.Q(new io.reactivex.internal.operators.maybe.o(yVar, this));
    }

    @pb.d
    @pb.h("none")
    public final c andThen(i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "next is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.completable.b(this, iVar));
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.a aVar, qb.g<? super Throwable> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        io.reactivex.internal.observers.j jVar = new io.reactivex.internal.observers.j(gVar, aVar);
        subscribe(jVar);
        return jVar;
    }

    @pb.f
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        io.reactivex.internal.observers.j jVar = new io.reactivex.internal.observers.j(aVar);
        subscribe(jVar);
        return jVar;
    }
}