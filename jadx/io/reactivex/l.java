package io.reactivex;

import androidx.collection.n3;
import io.reactivex.internal.operators.flowable.a1;
import io.reactivex.internal.operators.flowable.a2;
import io.reactivex.internal.operators.flowable.a3;
import io.reactivex.internal.operators.flowable.a4;
import io.reactivex.internal.operators.flowable.a5;
import io.reactivex.internal.operators.flowable.b2;
import io.reactivex.internal.operators.flowable.b3;
import io.reactivex.internal.operators.flowable.b4;
import io.reactivex.internal.operators.flowable.b5;
import io.reactivex.internal.operators.flowable.c1;
import io.reactivex.internal.operators.flowable.c2;
import io.reactivex.internal.operators.flowable.c4;
import io.reactivex.internal.operators.flowable.c5;
import io.reactivex.internal.operators.flowable.d1;
import io.reactivex.internal.operators.flowable.d2;
import io.reactivex.internal.operators.flowable.d3;
import io.reactivex.internal.operators.flowable.d4;
import io.reactivex.internal.operators.flowable.d5;
import io.reactivex.internal.operators.flowable.e3;
import io.reactivex.internal.operators.flowable.e4;
import io.reactivex.internal.operators.flowable.f1;
import io.reactivex.internal.operators.flowable.f2;
import io.reactivex.internal.operators.flowable.f3;
import io.reactivex.internal.operators.flowable.f4;
import io.reactivex.internal.operators.flowable.g2;
import io.reactivex.internal.operators.flowable.g3;
import io.reactivex.internal.operators.flowable.g4;
import io.reactivex.internal.operators.flowable.h1;
import io.reactivex.internal.operators.flowable.h2;
import io.reactivex.internal.operators.flowable.h3;
import io.reactivex.internal.operators.flowable.i1;
import io.reactivex.internal.operators.flowable.i2;
import io.reactivex.internal.operators.flowable.i3;
import io.reactivex.internal.operators.flowable.i4;
import io.reactivex.internal.operators.flowable.j1;
import io.reactivex.internal.operators.flowable.j2;
import io.reactivex.internal.operators.flowable.j3;
import io.reactivex.internal.operators.flowable.j4;
import io.reactivex.internal.operators.flowable.k1;
import io.reactivex.internal.operators.flowable.k2;
import io.reactivex.internal.operators.flowable.k3;
import io.reactivex.internal.operators.flowable.k4;
import io.reactivex.internal.operators.flowable.l2;
import io.reactivex.internal.operators.flowable.l3;
import io.reactivex.internal.operators.flowable.l4;
import io.reactivex.internal.operators.flowable.m1;
import io.reactivex.internal.operators.flowable.m2;
import io.reactivex.internal.operators.flowable.m3;
import io.reactivex.internal.operators.flowable.m4;
import io.reactivex.internal.operators.flowable.n1;
import io.reactivex.internal.operators.flowable.n2;
import io.reactivex.internal.operators.flowable.n4;
import io.reactivex.internal.operators.flowable.o1;
import io.reactivex.internal.operators.flowable.o3;
import io.reactivex.internal.operators.flowable.o4;
import io.reactivex.internal.operators.flowable.p1;
import io.reactivex.internal.operators.flowable.p2;
import io.reactivex.internal.operators.flowable.p4;
import io.reactivex.internal.operators.flowable.q1;
import io.reactivex.internal.operators.flowable.q2;
import io.reactivex.internal.operators.flowable.q3;
import io.reactivex.internal.operators.flowable.q4;
import io.reactivex.internal.operators.flowable.r1;
import io.reactivex.internal.operators.flowable.r2;
import io.reactivex.internal.operators.flowable.r3;
import io.reactivex.internal.operators.flowable.s0;
import io.reactivex.internal.operators.flowable.s1;
import io.reactivex.internal.operators.flowable.s2;
import io.reactivex.internal.operators.flowable.s4;
import io.reactivex.internal.operators.flowable.t0;
import io.reactivex.internal.operators.flowable.t1;
import io.reactivex.internal.operators.flowable.t3;
import io.reactivex.internal.operators.flowable.t4;
import io.reactivex.internal.operators.flowable.u1;
import io.reactivex.internal.operators.flowable.u3;
import io.reactivex.internal.operators.flowable.u4;
import io.reactivex.internal.operators.flowable.v0;
import io.reactivex.internal.operators.flowable.v1;
import io.reactivex.internal.operators.flowable.v2;
import io.reactivex.internal.operators.flowable.v3;
import io.reactivex.internal.operators.flowable.v4;
import io.reactivex.internal.operators.flowable.w0;
import io.reactivex.internal.operators.flowable.w1;
import io.reactivex.internal.operators.flowable.w2;
import io.reactivex.internal.operators.flowable.w3;
import io.reactivex.internal.operators.flowable.w4;
import io.reactivex.internal.operators.flowable.x0;
import io.reactivex.internal.operators.flowable.x1;
import io.reactivex.internal.operators.flowable.x2;
import io.reactivex.internal.operators.flowable.x3;
import io.reactivex.internal.operators.flowable.x4;
import io.reactivex.internal.operators.flowable.y0;
import io.reactivex.internal.operators.flowable.y1;
import io.reactivex.internal.operators.flowable.y3;
import io.reactivex.internal.operators.flowable.y4;
import io.reactivex.internal.operators.flowable.z0;
import io.reactivex.internal.operators.flowable.z1;
import io.reactivex.internal.operators.flowable.z2;
import io.reactivex.internal.operators.flowable.z3;
import io.reactivex.internal.operators.flowable.z4;
import io.reactivex.internal.operators.observable.g1;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Flowable.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class l<T> implements org.reactivestreams.u<T> {
    static final int BUFFER_SIZE = Math.max(1, Integer.getInteger("rx2.buffer-size", 128).intValue());

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T> l<T> amb(Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.h(null, iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T> l<T> ambArray(org.reactivestreams.u<? extends T>... uVarArr) {
        io.reactivex.internal.functions.b.g(uVarArr, "sources is null");
        int length = uVarArr.length;
        return length == 0 ? empty() : length == 1 ? fromPublisher(uVarArr[0]) : io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.h(uVarArr, null));
    }

    public static int bufferSize() {
        return BUFFER_SIZE;
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatest(org.reactivestreams.u<? extends T>[] uVarArr, qb.o<? super Object[], ? extends R> oVar) {
        return combineLatest(uVarArr, oVar, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatestDelayError(org.reactivestreams.u<? extends T>[] uVarArr, qb.o<? super Object[], ? extends R> oVar) {
        return combineLatestDelayError(uVarArr, oVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(io.reactivex.internal.functions.a.k(), 2, false);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArray(org.reactivestreams.u<? extends T>... uVarArr) {
        return uVarArr.length == 0 ? empty() : uVarArr.length == 1 ? fromPublisher(uVarArr[0]) : io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.w(uVarArr, false));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArrayDelayError(org.reactivestreams.u<? extends T>... uVarArr) {
        return uVarArr.length == 0 ? empty() : uVarArr.length == 1 ? fromPublisher(uVarArr[0]) : io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.w(uVarArr, true));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArrayEager(org.reactivestreams.u<? extends T>... uVarArr) {
        return concatArrayEager(bufferSize(), bufferSize(), uVarArr);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArrayEagerDelayError(org.reactivestreams.u<? extends T>... uVarArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), uVarArr);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatDelayError(Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(io.reactivex.internal.functions.a.k());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatEager(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return concatEager(uVar, bufferSize(), bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.SPECIAL)
    @pb.d
    public static <T> l<T> create(o<T> oVar, b bVar) {
        io.reactivex.internal.functions.b.g(oVar, "source is null");
        io.reactivex.internal.functions.b.g(bVar, "mode is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.g0(oVar, bVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T> l<T> defer(Callable<? extends org.reactivestreams.u<? extends T>> callable) {
        io.reactivex.internal.functions.b.g(callable, "supplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.j0(callable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    private l<T> doOnEach(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.a aVar2) {
        io.reactivex.internal.functions.b.g(gVar, "onNext is null");
        io.reactivex.internal.functions.b.g(gVar2, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.b.g(aVar2, "onAfterTerminate is null");
        return io.reactivex.plugins.a.P(new s0(this, gVar, gVar2, aVar, aVar2));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public static <T> l<T> empty() {
        return io.reactivex.plugins.a.P(x0.f100466a);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T> l<T> error(Callable<? extends Throwable> callable) {
        io.reactivex.internal.functions.b.g(callable, "supplier is null");
        return io.reactivex.plugins.a.P(new y0(callable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromArray(T... tArr) {
        io.reactivex.internal.functions.b.g(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : io.reactivex.plugins.a.P(new h1(tArr));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromCallable(Callable<? extends T> callable) {
        io.reactivex.internal.functions.b.g(callable, "supplier is null");
        return io.reactivex.plugins.a.P(new i1(callable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromFuture(Future<? extends T> future) {
        io.reactivex.internal.functions.b.g(future, "future is null");
        return io.reactivex.plugins.a.P(new j1(future, 0L, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromIterable(Iterable<? extends T> iterable) {
        io.reactivex.internal.functions.b.g(iterable, "source is null");
        return io.reactivex.plugins.a.P(new k1(iterable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T> l<T> fromPublisher(org.reactivestreams.u<? extends T> uVar) {
        if (uVar instanceof l) {
            return io.reactivex.plugins.a.P((l) uVar);
        }
        io.reactivex.internal.functions.b.g(uVar, "source is null");
        return io.reactivex.plugins.a.P(new m1(uVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> generate(qb.g<k<T>> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "generator is null");
        return generate(io.reactivex.internal.functions.a.u(), t1.j(gVar), io.reactivex.internal.functions.a.h());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public static l<Long> interval(long j10, long j11, TimeUnit timeUnit) {
        return interval(j10, j11, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public static l<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit) {
        return intervalRange(j10, j11, j12, j13, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10) {
        io.reactivex.internal.functions.b.g(t10, "item is null");
        return io.reactivex.plugins.a.P(new x1(t10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap(io.reactivex.internal.functions.a.k(), false, i10, i11);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeArray(int i10, int i11, org.reactivestreams.u<? extends T>... uVarArr) {
        return fromArray(uVarArr).flatMap(io.reactivex.internal.functions.a.k(), false, i10, i11);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeArrayDelayError(int i10, int i11, org.reactivestreams.u<? extends T>... uVarArr) {
        return fromArray(uVarArr).flatMap(io.reactivex.internal.functions.a.k(), true, i10, i11);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(io.reactivex.internal.functions.a.k(), true);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public static <T> l<T> never() {
        return io.reactivex.plugins.a.P(j2.f99567a);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static l<Integer> range(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("count >= 0 required but it was ", i11));
        }
        if (i11 == 0) {
            return empty();
        }
        if (i11 == 1) {
            return just(Integer.valueOf(i10));
        }
        if (((long) i10) + ((long) (i11 - 1)) <= n3.f6103c) {
            return io.reactivex.plugins.a.P(new w2(i10, i11));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static l<Long> rangeLong(long j10, long j11) {
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("count >= 0 required but it was ", j11));
        }
        if (j11 == 0) {
            return empty();
        }
        if (j11 == 1) {
            return just(Long.valueOf(j10));
        }
        long j12 = (j11 - 1) + j10;
        if (j10 <= 0 || j12 >= 0) {
            return io.reactivex.plugins.a.P(new x2(j10, j11));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> k0<Boolean> sequenceEqual(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2) {
        return sequenceEqual(uVar, uVar2, io.reactivex.internal.functions.b.d(), bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> switchOnNext(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10) {
        return fromPublisher(uVar).switchMap(io.reactivex.internal.functions.a.k(), i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> switchOnNextDelayError(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return switchOnNextDelayError(uVar, bufferSize());
    }

    private l<T> timeout0(long j10, TimeUnit timeUnit, org.reactivestreams.u<? extends T> uVar, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "timeUnit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new p4(this, j10, timeUnit, j0Var, uVar));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public static l<Long> timer(long j10, TimeUnit timeUnit) {
        return timer(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.NONE)
    @pb.d
    public static <T> l<T> unsafeCreate(org.reactivestreams.u<T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "onSubscribe is null");
        if (uVar instanceof l) {
            throw new IllegalArgumentException("unsafeCreate(Flowable) should be upgraded");
        }
        return io.reactivex.plugins.a.P(new m1(uVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public static <T, D> l<T> using(Callable<? extends D> callable, qb.o<? super D, ? extends org.reactivestreams.u<? extends T>> oVar, qb.g<? super D> gVar) {
        return using(callable, oVar, gVar, true);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> zip(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        return io.reactivex.plugins.a.P(new c5(null, iterable, oVar, bufferSize(), false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> zipArray(qb.o<? super Object[], ? extends R> oVar, boolean z10, int i10, org.reactivestreams.u<? extends T>... uVarArr) {
        if (uVarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new c5(uVarArr, null, oVar, i10, z10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> zipIterable(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new c5(null, iterable, oVar, i10, z10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<Boolean> all(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.g(this, rVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> ambWith(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return ambArray(this, uVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<Boolean> any(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.j(this, rVar));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final <R> R as(@pb.f m<T, ? extends R> mVar) {
        io.reactivex.internal.functions.b.g(mVar, "converter is null");
        return mVar.a(this);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final T blockingFirst() {
        io.reactivex.internal.subscribers.d dVar = new io.reactivex.internal.subscribers.d(1);
        subscribe((q) dVar);
        T tA = dVar.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.h("none")
    public final void blockingForEach(qb.g<? super T> gVar) {
        Iterator<T> it = blockingIterable().iterator();
        while (it.hasNext()) {
            try {
                gVar.accept(it.next());
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                ((io.reactivex.disposables.c) it).dispose();
                throw io.reactivex.internal.util.k.f(th);
            }
        }
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final T blockingLast() {
        io.reactivex.internal.subscribers.e eVar = new io.reactivex.internal.subscribers.e(1);
        subscribe((q) eVar);
        T tA = eVar.a();
        if (tA != null) {
            return tA;
        }
        throw new NoSuchElementException();
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final Iterable<T> blockingLatest() {
        return new io.reactivex.internal.operators.flowable.c(this);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final Iterable<T> blockingMostRecent(T t10) {
        return new io.reactivex.internal.operators.flowable.d(this, t10);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final Iterable<T> blockingNext() {
        return new io.reactivex.internal.operators.flowable.e(this);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final T blockingSingle() {
        return singleOrError().blockingGet();
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.h("none")
    public final void blockingSubscribe() {
        io.reactivex.internal.operators.flowable.l.a(this);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<List<T>> buffer(int i10, int i11) {
        return (l<List<T>>) buffer(i10, i11, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> cacheWithInitialCapacity(int i10) {
        io.reactivex.internal.functions.b.h(i10, "initialCapacity");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.s(this, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <U> l<U> cast(Class<U> cls) {
        io.reactivex.internal.functions.b.g(cls, "clazz is null");
        return (l<U>) map(io.reactivex.internal.functions.a.e(cls));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U> k0<U> collect(Callable<? extends U> callable, qb.b<? super U, ? super T> bVar) {
        io.reactivex.internal.functions.b.g(callable, "initialItemSupplier is null");
        io.reactivex.internal.functions.b.g(bVar, "collector is null");
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.u(this, callable, bVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <U> k0<U> collectInto(U u10, qb.b<? super U, ? super T> bVar) {
        io.reactivex.internal.functions.b.g(u10, "initialItem is null");
        return collect(io.reactivex.internal.functions.a.m(u10), bVar);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final <R> l<R> compose(r<? super T, ? extends R> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "composer is null");
        return fromPublisher(rVar.a(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        return concatMap(oVar, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final c concatMapCompletable(qb.o<? super T, ? extends i> oVar) {
        return concatMapCompletable(oVar, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final c concatMapCompletableDelayError(qb.o<? super T, ? extends i> oVar) {
        return concatMapCompletableDelayError(oVar, true, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapDelayError(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        return concatMapDelayError(oVar, 2, true);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapEager(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        return concatMapEager(oVar, bufferSize(), bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapEagerDelayError(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, boolean z10) {
        return concatMapEagerDelayError(oVar, bufferSize(), bufferSize(), z10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U> l<U> concatMapIterable(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return concatMapIterable(oVar, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapMaybe(qb.o<? super T, ? extends y<? extends R>> oVar) {
        return concatMapMaybe(oVar, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapMaybeDelayError(qb.o<? super T, ? extends y<? extends R>> oVar) {
        return concatMapMaybeDelayError(oVar, true, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapSingle(qb.o<? super T, ? extends q0<? extends R>> oVar) {
        return concatMapSingle(oVar, 2);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapSingleDelayError(qb.o<? super T, ? extends q0<? extends R>> oVar) {
        return concatMapSingleDelayError(oVar, true, 2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> concatWith(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return concat(this, uVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<Boolean> contains(Object obj) {
        io.reactivex.internal.functions.b.g(obj, "item is null");
        return any(io.reactivex.internal.functions.a.i(obj));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<Long> count() {
        return io.reactivex.plugins.a.S(new io.reactivex.internal.operators.flowable.f0(this));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <U> l<T> debounce(qb.o<? super T, ? extends org.reactivestreams.u<U>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "debounceIndicator is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.h0(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> defaultIfEmpty(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultItem is null");
        return switchIfEmpty(just(t10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<T> delay(qb.o<? super T, ? extends org.reactivestreams.u<U>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "itemDelayIndicator is null");
        return (l<T>) flatMap(t1.c(oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<T> delaySubscription(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "subscriptionIndicator is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.l0(this, uVar));
    }

    @Deprecated
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <T2> l<T2> dematerialize() {
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.m0(this, io.reactivex.internal.functions.a.k()));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> distinct() {
        return distinct(io.reactivex.internal.functions.a.k(), io.reactivex.internal.functions.a.g());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> distinctUntilChanged() {
        return distinctUntilChanged(io.reactivex.internal.functions.a.k());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doAfterNext(qb.g<? super T> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onAfterNext is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.q0(this, gVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doAfterTerminate(qb.a aVar) {
        return doOnEach(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.f98615c, aVar);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doFinally(qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onFinally is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.r0(this, aVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnCancel(qb.a aVar) {
        return doOnLifecycle(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.f98619g, aVar);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnComplete(qb.a aVar) {
        return doOnEach(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.h(), aVar, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnError(qb.g<? super Throwable> gVar) {
        qb.g<? super T> gVarH = io.reactivex.internal.functions.a.h();
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return doOnEach(gVarH, gVar, aVar, aVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> doOnLifecycle(qb.g<? super org.reactivestreams.w> gVar, qb.q qVar, qb.a aVar) {
        io.reactivex.internal.functions.b.g(gVar, "onSubscribe is null");
        io.reactivex.internal.functions.b.g(qVar, "onRequest is null");
        io.reactivex.internal.functions.b.g(aVar, "onCancel is null");
        return io.reactivex.plugins.a.P(new t0(this, gVar, qVar, aVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnNext(qb.g<? super T> gVar) {
        qb.g<? super Throwable> gVarH = io.reactivex.internal.functions.a.h();
        qb.a aVar = io.reactivex.internal.functions.a.f98615c;
        return doOnEach(gVar, gVarH, aVar, aVar);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnRequest(qb.q qVar) {
        return doOnLifecycle(io.reactivex.internal.functions.a.h(), qVar, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnSubscribe(qb.g<? super org.reactivestreams.w> gVar) {
        return doOnLifecycle(gVar, io.reactivex.internal.functions.a.f98619g, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> doOnTerminate(qb.a aVar) {
        return doOnEach(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.a(aVar), aVar, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final s<T> elementAt(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.Q(new v0(this, j10));
        }
        throw new IndexOutOfBoundsException(androidx.camera.camera2.internal.u.a("index >= 0 required but it was ", j10));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<T> elementAtOrError(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.S(new w0(this, j10, null));
        }
        throw new IndexOutOfBoundsException(androidx.camera.camera2.internal.u.a("index >= 0 required but it was ", j10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> filter(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.P(new z0(this, rVar));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final k0<T> first(T t10) {
        return elementAt(0L, t10);
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final s<T> firstElement() {
        return elementAt(0L);
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final k0<T> firstOrError() {
        return elementAtOrError(0L);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        return flatMap((qb.o) oVar, false, bufferSize(), bufferSize());
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final c flatMapCompletable(qb.o<? super T, ? extends i> oVar) {
        return flatMapCompletable(oVar, false, Integer.MAX_VALUE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U> l<U> flatMapIterable(qb.o<? super T, ? extends Iterable<? extends U>> oVar) {
        return flatMapIterable(oVar, bufferSize());
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final <R> l<R> flatMapMaybe(qb.o<? super T, ? extends y<? extends R>> oVar) {
        return flatMapMaybe(oVar, false, Integer.MAX_VALUE);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final <R> l<R> flatMapSingle(qb.o<? super T, ? extends q0<? extends R>> oVar) {
        return flatMapSingle(oVar, false, Integer.MAX_VALUE);
    }

    @pb.b(pb.a.NONE)
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c forEach(qb.g<? super T> gVar) {
        return subscribe(gVar);
    }

    @pb.b(pb.a.NONE)
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c forEachWhile(qb.r<? super T> rVar) {
        return forEachWhile(rVar, io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K> l<io.reactivex.flowables.b<K, T>> groupBy(qb.o<? super T, ? extends K> oVar) {
        return (l<io.reactivex.flowables.b<K, T>>) groupBy(oVar, io.reactivex.internal.functions.a.k(), false, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <TRight, TLeftEnd, TRightEnd, R> l<R> groupJoin(org.reactivestreams.u<? extends TRight> uVar, qb.o<? super T, ? extends org.reactivestreams.u<TLeftEnd>> oVar, qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> oVar2, qb.c<? super T, ? super l<TRight>, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        io.reactivex.internal.functions.b.g(oVar, "leftEnd is null");
        io.reactivex.internal.functions.b.g(oVar2, "rightEnd is null");
        io.reactivex.internal.functions.b.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.P(new p1(this, uVar, oVar, oVar2, cVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> hide() {
        return io.reactivex.plugins.a.P(new q1(this));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final c ignoreElements() {
        return io.reactivex.plugins.a.O(new s1(this));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<Boolean> isEmpty() {
        return all(io.reactivex.internal.functions.a.b());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <TRight, TLeftEnd, TRightEnd, R> l<R> join(org.reactivestreams.u<? extends TRight> uVar, qb.o<? super T, ? extends org.reactivestreams.u<TLeftEnd>> oVar, qb.o<? super TRight, ? extends org.reactivestreams.u<TRightEnd>> oVar2, qb.c<? super T, ? super TRight, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        io.reactivex.internal.functions.b.g(oVar, "leftEnd is null");
        io.reactivex.internal.functions.b.g(oVar2, "rightEnd is null");
        io.reactivex.internal.functions.b.g(cVar, "resultSelector is null");
        return io.reactivex.plugins.a.P(new w1(this, uVar, oVar, oVar2, cVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<T> last(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultItem");
        return io.reactivex.plugins.a.S(new z1(this, t10));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final s<T> lastElement() {
        return io.reactivex.plugins.a.Q(new y1(this));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<T> lastOrError() {
        return io.reactivex.plugins.a.S(new z1(this, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.SPECIAL)
    @pb.d
    public final <R> l<R> lift(p<? extends R, ? super T> pVar) {
        io.reactivex.internal.functions.b.g(pVar, "lifter is null");
        return io.reactivex.plugins.a.P(new a2(this, pVar));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final l<T> limit(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.P(new b2(this, j10));
        }
        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("count >= 0 required but it was ", j10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <R> l<R> map(qb.o<? super T, ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new c2(this, oVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<a0<T>> materialize() {
        return io.reactivex.plugins.a.P(new f2(this));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> mergeWith(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return merge(this, uVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> observeOn(j0 j0Var) {
        return observeOn(j0Var, false, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <U> l<U> ofType(Class<U> cls) {
        io.reactivex.internal.functions.b.g(cls, "clazz is null");
        return filter(io.reactivex.internal.functions.a.l(cls)).cast(cls);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureBuffer() {
        return onBackpressureBuffer(bufferSize(), false, true);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureDrop() {
        return io.reactivex.plugins.a.P(new n2(this));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureLatest() {
        return io.reactivex.plugins.a.P(new p2(this));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> onErrorResumeNext(qb.o<? super Throwable, ? extends org.reactivestreams.u<? extends T>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "resumeFunction is null");
        return io.reactivex.plugins.a.P(new q2(this, oVar, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> onErrorReturn(qb.o<? super Throwable, ? extends T> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "valueSupplier is null");
        return io.reactivex.plugins.a.P(new r2(this, oVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> onErrorReturnItem(T t10) {
        io.reactivex.internal.functions.b.g(t10, "item is null");
        return onErrorReturn(io.reactivex.internal.functions.a.n(t10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> onExceptionResumeNext(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "next is null");
        return io.reactivex.plugins.a.P(new q2(this, io.reactivex.internal.functions.a.n(uVar), true));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> onTerminateDetach() {
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.n0(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.parallel.b<T> parallel() {
        return io.reactivex.parallel.b.y(this);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.flowables.a<T> publish() {
        return publish(bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> rebatchRequests(int i10) {
        return observeOn(io.reactivex.internal.schedulers.e.f103111c, true, i10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final s<T> reduce(qb.c<T, T, T> cVar) {
        io.reactivex.internal.functions.b.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.Q(new z2(this, cVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> k0<R> reduceWith(Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.b.g(callable, "seedSupplier is null");
        io.reactivex.internal.functions.b.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.S(new b3(this, callable, cVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> repeatUntil(qb.e eVar) {
        io.reactivex.internal.functions.b.g(eVar, "stop is null");
        return io.reactivex.plugins.a.P(new e3(this, eVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> repeatWhen(qb.o<? super l<Object>, ? extends org.reactivestreams.u<?>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "handler is null");
        return io.reactivex.plugins.a.P(new f3(this, oVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.flowables.a<T> replay() {
        return g3.t(this);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> retry() {
        return retry(Long.MAX_VALUE, io.reactivex.internal.functions.a.c());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> retryUntil(qb.e eVar) {
        io.reactivex.internal.functions.b.g(eVar, "stop is null");
        return retry(Long.MAX_VALUE, io.reactivex.internal.functions.a.v(eVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> retryWhen(qb.o<? super l<Throwable>, ? extends org.reactivestreams.u<?>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "handler is null");
        return io.reactivex.plugins.a.P(new j3(this, oVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.h("none")
    public final void safeSubscribe(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.functions.b.g(vVar, "s is null");
        if (vVar instanceof io.reactivex.subscribers.d) {
            subscribe((q) vVar);
        } else {
            subscribe((q) new io.reactivex.subscribers.d(vVar));
        }
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> sample(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> scan(qb.c<T, T, T> cVar) {
        io.reactivex.internal.functions.b.g(cVar, "accumulator is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.n3(this, cVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> scanWith(Callable<R> callable, qb.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.b.g(callable, "seedSupplier is null");
        io.reactivex.internal.functions.b.g(cVar, "accumulator is null");
        return io.reactivex.plugins.a.P(new o3(this, callable, cVar));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> serialize() {
        return io.reactivex.plugins.a.P(new r3(this));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> share() {
        return publish().j();
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<T> single(T t10) {
        io.reactivex.internal.functions.b.g(t10, "defaultItem is null");
        return io.reactivex.plugins.a.S(new u3(this, t10));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final s<T> singleElement() {
        return io.reactivex.plugins.a.Q(new t3(this));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<T> singleOrError() {
        return io.reactivex.plugins.a.S(new u3(this, null));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> skip(long j10) {
        return j10 <= 0 ? io.reactivex.plugins.a.P(this) : io.reactivex.plugins.a.P(new v3(this, j10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> skipLast(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? io.reactivex.plugins.a.P(this) : io.reactivex.plugins.a.P(new w3(this, i10));
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.a.a("count >= 0 required but it was ", i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<T> skipUntil(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return io.reactivex.plugins.a.P(new y3(this, uVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> skipWhile(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.P(new z3(this, rVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> sorted() {
        return toList().toFlowable().map(io.reactivex.internal.functions.a.o(io.reactivex.internal.functions.a.p())).flatMapIterable(io.reactivex.internal.functions.a.k());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> startWith(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> startWithArray(T... tArr) {
        l lVarFromArray = fromArray(tArr);
        return lVarFromArray == empty() ? io.reactivex.plugins.a.P(this) : concatArray(lVarFromArray, this);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe() {
        return subscribe(io.reactivex.internal.functions.a.h(), io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c, t1.i.INSTANCE);
    }

    protected abstract void subscribeActual(org.reactivestreams.v<? super T> vVar);

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> subscribeOn(@pb.f j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return subscribeOn(j0Var, !(this instanceof io.reactivex.internal.operators.flowable.g0));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final <E extends org.reactivestreams.v<? super T>> E subscribeWith(E e10) {
        subscribe(e10);
        return e10;
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> switchIfEmpty(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return io.reactivex.plugins.a.P(new b4(this, uVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> switchMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        return switchMap(oVar, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    <R> l<R> switchMap0(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, boolean z10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        if (!(this instanceof rb.m)) {
            return io.reactivex.plugins.a.P(new c4(this, oVar, i10, z10));
        }
        Object objCall = ((rb.m) this).call();
        return objCall == null ? empty() : m3.a(objCall, oVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final c switchMapCompletable(@pb.f qb.o<? super T, ? extends i> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.mixed.f(this, oVar, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final c switchMapCompletableDelayError(@pb.f qb.o<? super T, ? extends i> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.mixed.f(this, oVar, true));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> switchMapDelayError(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar) {
        return switchMapDelayError(oVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> l<R> switchMapMaybe(@pb.f qb.o<? super T, ? extends y<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.g(this, oVar, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> l<R> switchMapMaybeDelayError(@pb.f qb.o<? super T, ? extends y<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.g(this, oVar, true));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> l<R> switchMapSingle(@pb.f qb.o<? super T, ? extends q0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.h(this, oVar, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> l<R> switchMapSingleDelayError(@pb.f qb.o<? super T, ? extends q0<? extends R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.h(this, oVar, true));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final l<T> take(long j10) {
        if (j10 >= 0) {
            return io.reactivex.plugins.a.P(new d4(this, j10));
        }
        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("count >= 0 required but it was ", j10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> takeLast(int i10) {
        if (i10 >= 0) {
            return i10 == 0 ? io.reactivex.plugins.a.P(new r1(this)) : i10 == 1 ? io.reactivex.plugins.a.P(new f4(this)) : io.reactivex.plugins.a.P(new e4(this, i10));
        }
        throw new IndexOutOfBoundsException(android.support.v4.media.a.a("count >= 0 required but it was ", i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> takeUntil(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "stopPredicate is null");
        return io.reactivex.plugins.a.P(new j4(this, rVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> takeWhile(qb.r<? super T> rVar) {
        io.reactivex.internal.functions.b.g(rVar, "predicate is null");
        return io.reactivex.plugins.a.P(new k4(this, rVar));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final io.reactivex.subscribers.f<T> test() {
        io.reactivex.subscribers.f<T> fVar = new io.reactivex.subscribers.f<>();
        subscribe((q) fVar);
        return fVar;
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> throttleFirst(long j10, TimeUnit timeUnit) {
        return throttleFirst(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> throttleLast(long j10, TimeUnit timeUnit) {
        return sample(j10, timeUnit);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> throttleLatest(long j10, TimeUnit timeUnit) {
        return throttleLatest(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> throttleWithTimeout(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final <V> l<T> timeout(qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar) {
        return timeout0(null, oVar, null);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final <R> R to(qb.o<? super l<T>, R> oVar) {
        try {
            io.reactivex.internal.functions.b.g(oVar, "converter is null");
            return oVar.apply(this);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final Future<T> toFuture() {
        return (Future) subscribeWith(new io.reactivex.internal.subscribers.j());
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<List<T>> toList() {
        return io.reactivex.plugins.a.S(new s4(this));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <K> k0<Map<K, T>> toMap(qb.o<? super T, ? extends K> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        return (k0<Map<K, T>>) collect(io.reactivex.internal.util.m.INSTANCE, io.reactivex.internal.functions.a.F(oVar));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final <K, V> k0<Map<K, Collection<V>>> toMultimap(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2) {
        return toMultimap(oVar, oVar2, io.reactivex.internal.util.m.INSTANCE, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final b0<T> toObservable() {
        return io.reactivex.plugins.a.R(new g1(this));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<List<T>> toSortedList() {
        return toSortedList(io.reactivex.internal.functions.a.p());
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> unsubscribeOn(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new t4(this, j0Var));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<l<T>> window(long j10) {
        return window(j10, j10, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <U, R> l<R> withLatestFrom(org.reactivestreams.u<? extends U> uVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        io.reactivex.internal.functions.b.g(cVar, "combiner is null");
        return io.reactivex.plugins.a.P(new a5(this, cVar, uVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U, R> l<R> zipWith(Iterable<U> iterable, qb.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(iterable, "other is null");
        io.reactivex.internal.functions.b.g(cVar, "zipper is null");
        return io.reactivex.plugins.a.P(new d5(this, iterable, cVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatest(qb.o<? super Object[], ? extends R> oVar, org.reactivestreams.u<? extends T>... uVarArr) {
        return combineLatest(uVarArr, oVar, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatestDelayError(qb.o<? super Object[], ? extends R> oVar, org.reactivestreams.u<? extends T>... uVarArr) {
        return combineLatestDelayError(uVarArr, oVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatArrayEager(int i10, int i11, org.reactivestreams.u<? extends T>... uVarArr) {
        io.reactivex.internal.functions.b.g(uVarArr, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.y(new h1(uVarArr), io.reactivex.internal.functions.a.k(), i10, i11, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatArrayEagerDelayError(int i10, int i11, org.reactivestreams.u<? extends T>... uVarArr) {
        return fromArray(uVarArr).concatMapEagerDelayError(io.reactivex.internal.functions.a.k(), i10, i11, true);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatEager(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10, int i11) {
        io.reactivex.internal.functions.b.g(uVar, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.z(uVar, io.reactivex.internal.functions.a.k(), i10, i11, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public static l<Long> interval(long j10, long j11, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new u1(Math.max(0L, j10), Math.max(0L, j11), timeUnit, j0Var));
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public static l<Long> intervalRange(long j10, long j11, long j12, long j13, TimeUnit timeUnit, j0 j0Var) {
        if (j11 < 0) {
            throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("count >= 0 required but it was ", j11));
        }
        if (j11 == 0) {
            return empty().delay(j12, timeUnit, j0Var);
        }
        long j14 = (j11 - 1) + j10;
        if (j10 > 0 && j14 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new v1(j10, j14, Math.max(0L, j12), Math.max(0L, j13), timeUnit, j0Var));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(io.reactivex.internal.functions.a.k());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeArray(org.reactivestreams.u<? extends T>... uVarArr) {
        return fromArray(uVarArr).flatMap(io.reactivex.internal.functions.a.k(), uVarArr.length);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeArrayDelayError(org.reactivestreams.u<? extends T>... uVarArr) {
        return fromArray(uVarArr).flatMap(io.reactivex.internal.functions.a.k(), true, uVarArr.length);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, int i10, int i11) {
        return fromIterable(iterable).flatMap(io.reactivex.internal.functions.a.k(), true, i10, i11);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> k0<Boolean> sequenceEqual(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, qb.d<? super T, ? super T> dVar) {
        return sequenceEqual(uVar, uVar2, dVar, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> switchOnNext(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return fromPublisher(uVar).switchMap(io.reactivex.internal.functions.a.k());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> switchOnNextDelayError(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10) {
        return fromPublisher(uVar).switchMapDelayError(io.reactivex.internal.functions.a.k(), i10);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public static l<Long> timer(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new q4(Math.max(0L, j10), timeUnit, j0Var));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T, D> l<T> using(Callable<? extends D> callable, qb.o<? super D, ? extends org.reactivestreams.u<? extends T>> oVar, qb.g<? super D> gVar, boolean z10) {
        io.reactivex.internal.functions.b.g(callable, "resourceSupplier is null");
        io.reactivex.internal.functions.b.g(oVar, "sourceSupplier is null");
        io.reactivex.internal.functions.b.g(gVar, "resourceDisposer is null");
        return io.reactivex.plugins.a.P(new u4(callable, oVar, gVar, z10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final Iterable<T> blockingIterable(int i10) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return new io.reactivex.internal.operators.flowable.b(this, i10);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final T blockingSingle(T t10) {
        return single(t10).blockingGet();
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.h("none")
    public final void blockingSubscribe(qb.g<? super T> gVar) {
        io.reactivex.internal.operators.flowable.l.c(this, gVar, io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        if (!(this instanceof rb.m)) {
            return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.x(this, oVar, i10, io.reactivex.internal.util.j.IMMEDIATE));
        }
        Object objCall = ((rb.m) this).call();
        return objCall == null ? empty() : m3.a(objCall, oVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final c concatMapCompletable(qb.o<? super T, ? extends i> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.mixed.c(this, oVar, io.reactivex.internal.util.j.IMMEDIATE, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final c concatMapCompletableDelayError(qb.o<? super T, ? extends i> oVar, boolean z10) {
        return concatMapCompletableDelayError(oVar, z10, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapDelayError(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, boolean z10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        if (!(this instanceof rb.m)) {
            return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.x(this, oVar, i10, z10 ? io.reactivex.internal.util.j.END : io.reactivex.internal.util.j.BOUNDARY));
        }
        Object objCall = ((rb.m) this).call();
        return objCall == null ? empty() : m3.a(objCall, oVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapEager(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, int i11) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.y(this, oVar, i10, i11, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapEagerDelayError(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10, int i11, boolean z10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.y(this, oVar, i10, i11, z10 ? io.reactivex.internal.util.j.END : io.reactivex.internal.util.j.BOUNDARY));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<U> concatMapIterable(qb.o<? super T, ? extends Iterable<? extends U>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.g1(this, oVar, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapMaybe(qb.o<? super T, ? extends y<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.d(this, oVar, io.reactivex.internal.util.j.IMMEDIATE, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapMaybeDelayError(qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10) {
        return concatMapMaybeDelayError(oVar, z10, 2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapSingle(qb.o<? super T, ? extends q0<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.e(this, oVar, io.reactivex.internal.util.j.IMMEDIATE, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> concatMapSingleDelayError(qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10) {
        return concatMapSingleDelayError(oVar, z10, 2);
    }

    @pb.e
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <R> l<R> dematerialize(qb.o<? super T, a0<R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.m0(this, oVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K> l<T> distinct(qb.o<? super T, K> oVar) {
        return distinct(oVar, io.reactivex.internal.functions.a.g());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K> l<T> distinctUntilChanged(qb.o<? super T, K> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.p0(this, oVar, io.reactivex.internal.functions.b.d()));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, boolean z10) {
        return flatMap(oVar, z10, bufferSize(), bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final c flatMapCompletable(qb.o<? super T, ? extends i> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.O(new c1(this, oVar, z10, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U> l<U> flatMapIterable(qb.o<? super T, ? extends Iterable<? extends U>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.g1(this, oVar, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> l<R> flatMapMaybe(qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new d1(this, oVar, z10, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> l<R> flatMapSingle(qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        return io.reactivex.plugins.a.P(new f1(this, oVar, z10, i10));
    }

    @pb.b(pb.a.NONE)
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c forEachWhile(qb.r<? super T> rVar, qb.g<? super Throwable> gVar) {
        return forEachWhile(rVar, gVar, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K> l<io.reactivex.flowables.b<K, T>> groupBy(qb.o<? super T, ? extends K> oVar, boolean z10) {
        return (l<io.reactivex.flowables.b<K, T>>) groupBy(oVar, io.reactivex.internal.functions.a.k(), z10, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> observeOn(j0 j0Var, boolean z10) {
        return observeOn(j0Var, z10, bufferSize());
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureBuffer(boolean z10) {
        return onBackpressureBuffer(bufferSize(), z10, true);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final l<T> onBackpressureDrop(qb.g<? super T> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onDrop is null");
        return io.reactivex.plugins.a.P(new n2(this, gVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.parallel.b<T> parallel(int i10) {
        io.reactivex.internal.functions.b.h(i10, "parallelism");
        return io.reactivex.parallel.b.z(this, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> publish(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar) {
        return publish(oVar, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> repeat(long j10) {
        if (j10 >= 0) {
            return j10 == 0 ? empty() : io.reactivex.plugins.a.P(new d3(this, j10));
        }
        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("times >= 0 required but it was ", j10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        return g3.u(t1.d(this), oVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> retry(qb.d<? super Integer, ? super Throwable> dVar) {
        io.reactivex.internal.functions.b.g(dVar, "predicate is null");
        return io.reactivex.plugins.a.P(new h3(this, dVar));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> sample(long j10, TimeUnit timeUnit, boolean z10) {
        return sample(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> sorted(Comparator<? super T> comparator) {
        io.reactivex.internal.functions.b.g(comparator, "sortFunction");
        return toList().toFlowable().map(io.reactivex.internal.functions.a.o(comparator)).flatMapIterable(io.reactivex.internal.functions.a.k());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> startWith(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return concatArray(uVar, this);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar) {
        return subscribe(gVar, io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c, t1.i.INSTANCE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> switchMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
        return switchMap0(oVar, i10, false);
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> switchMapDelayError(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
        return switchMap0(oVar, i10, true);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<T> throttleFirst(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new l4(this, j10, timeUnit, j0Var));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<T> throttleLast(long j10, TimeUnit timeUnit, j0 j0Var) {
        return sample(j10, timeUnit, j0Var);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> throttleLatest(long j10, TimeUnit timeUnit, boolean z10) {
        return throttleLatest(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<T> throttleWithTimeout(long j10, TimeUnit timeUnit, j0 j0Var) {
        return debounce(j10, timeUnit, j0Var);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timeInterval(j0 j0Var) {
        return timeInterval(TimeUnit.MILLISECONDS, j0Var);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <V> l<T> timeout(qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar, l<? extends T> lVar) {
        io.reactivex.internal.functions.b.g(lVar, "other is null");
        return timeout0(null, oVar, lVar);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timestamp(j0 j0Var) {
        return timestamp(TimeUnit.MILLISECONDS, j0Var);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<List<T>> toList(int i10) {
        io.reactivex.internal.functions.b.h(i10, "capacityHint");
        return io.reactivex.plugins.a.S(new s4(this, io.reactivex.internal.functions.a.f(i10)));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<List<T>> toSortedList(Comparator<? super T> comparator) {
        io.reactivex.internal.functions.b.g(comparator, "comparator is null");
        return (k0<List<T>>) toList().map(io.reactivex.internal.functions.a.o(comparator));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<l<T>> window(long j10, long j11) {
        return window(j10, j11, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> combineLatest(org.reactivestreams.u<? extends T>[] uVarArr, qb.o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.b.g(uVarArr, "sources is null");
        if (uVarArr.length == 0) {
            return empty();
        }
        io.reactivex.internal.functions.b.g(oVar, "combiner is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.v((org.reactivestreams.u[]) uVarArr, (qb.o) oVar, i10, false));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatestDelayError(qb.o<? super Object[], ? extends R> oVar, int i10, org.reactivestreams.u<? extends T>... uVarArr) {
        return combineLatestDelayError(uVarArr, oVar, i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concat(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return concat(uVar, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatDelayError(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return concatDelayError(uVar, bufferSize(), true);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public static <T> l<T> error(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "throwable is null");
        return error((Callable<? extends Throwable>) io.reactivex.internal.functions.a.m(th));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit) {
        io.reactivex.internal.functions.b.g(future, "future is null");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        return io.reactivex.plugins.a.P(new j1(future, j10, timeUnit));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        return fromArray(t10, t11);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, int i10) {
        return fromIterable(iterable).flatMap(io.reactivex.internal.functions.a.k(), i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, int i10) {
        return fromIterable(iterable).flatMap(io.reactivex.internal.functions.a.k(), true, i10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> k0<Boolean> sequenceEqual(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, qb.d<? super T, ? super T> dVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(dVar, "isEqual is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.S(new q3(uVar, uVar2, dVar, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.h("none")
    public final void blockingSubscribe(qb.g<? super T> gVar, int i10) {
        io.reactivex.internal.operators.flowable.l.d(this, gVar, io.reactivex.internal.functions.a.f98618f, io.reactivex.internal.functions.a.f98615c, i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<List<T>> buffer(long j10, long j11, TimeUnit timeUnit, j0 j0Var) {
        return (l<List<T>>) buffer(j10, j11, timeUnit, j0Var, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final c concatMapCompletableDelayError(qb.o<? super T, ? extends i> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.O(new io.reactivex.internal.operators.mixed.c(this, oVar, z10 ? io.reactivex.internal.util.j.END : io.reactivex.internal.util.j.BOUNDARY, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapMaybeDelayError(qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.d(this, oVar, z10 ? io.reactivex.internal.util.j.END : io.reactivex.internal.util.j.BOUNDARY, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> concatMapSingleDelayError(qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.mixed.e(this, oVar, z10 ? io.reactivex.internal.util.j.END : io.reactivex.internal.util.j.BOUNDARY, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> concatWith(@pb.f q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.d0(this, q0Var));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> debounce(long j10, TimeUnit timeUnit) {
        return debounce(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> delay(long j10, TimeUnit timeUnit) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), false);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> delaySubscription(long j10, TimeUnit timeUnit) {
        return delaySubscription(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K> l<T> distinct(qb.o<? super T, K> oVar, Callable<? extends Collection<? super K>> callable) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.b.g(callable, "collectionSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.o0(this, oVar, callable));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
        return flatMap((qb.o) oVar, false, i10, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.NONE)
    @pb.d
    public final io.reactivex.disposables.c forEachWhile(qb.r<? super T> rVar, qb.g<? super Throwable> gVar, qb.a aVar) {
        io.reactivex.internal.functions.b.g(rVar, "onNext is null");
        io.reactivex.internal.functions.b.g(gVar, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        io.reactivex.internal.subscribers.i iVar = new io.reactivex.internal.subscribers.i(rVar, gVar, aVar);
        subscribe((q) iVar);
        return iVar;
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K, V> l<io.reactivex.flowables.b<K, V>> groupBy(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2) {
        return groupBy(oVar, oVar2, false, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> mergeWith(@pb.f q0<? extends T> q0Var) {
        io.reactivex.internal.functions.b.g(q0Var, "other is null");
        return io.reactivex.plugins.a.P(new i2(this, q0Var));
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> observeOn(j0 j0Var, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new k2(this, j0Var, z10, i10));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureBuffer(int i10) {
        return onBackpressureBuffer(i10, false, false);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> onErrorResumeNext(org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "next is null");
        return onErrorResumeNext(io.reactivex.internal.functions.a.n(uVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> publish(qb.o<? super l<T>, ? extends org.reactivestreams.u<? extends R>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        io.reactivex.internal.functions.b.h(i10, "prefetch");
        return io.reactivex.plugins.a.P(new v2(this, oVar, i10, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <R> k0<R> reduce(R r10, qb.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.b.g(r10, "seed is null");
        io.reactivex.internal.functions.b.g(cVar, "reducer is null");
        return io.reactivex.plugins.a.S(new a3(this, r10, cVar));
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<T> sample(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new l3(this, j10, timeUnit, j0Var, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> scan(R r10, qb.c<R, ? super T, R> cVar) {
        io.reactivex.internal.functions.b.g(r10, "initialValue is null");
        return scanWith(io.reactivex.internal.functions.a.m(r10), cVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> skip(long j10, TimeUnit timeUnit) {
        return skipUntil(timer(j10, timeUnit));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2) {
        return subscribe(gVar, gVar2, io.reactivex.internal.functions.a.f98615c, t1.i.INSTANCE);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> subscribeOn(@pb.f j0 j0Var, boolean z10) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new a4(this, j0Var, z10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <U> l<T> takeUntil(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return io.reactivex.plugins.a.P(new i4(this, uVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.subscribers.f<T> test(long j10) {
        io.reactivex.subscribers.f<T> fVar = new io.reactivex.subscribers.f<>(j10);
        subscribe((q) fVar);
        return fVar;
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<T> throttleLatest(long j10, TimeUnit timeUnit, j0 j0Var) {
        return throttleLatest(j10, timeUnit, j0Var, false);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<l<T>> window(long j10, long j11, int i10) {
        io.reactivex.internal.functions.b.i(j11, "skip");
        io.reactivex.internal.functions.b.i(j10, "count");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new v4(this, j10, j11, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> combineLatestDelayError(org.reactivestreams.u<? extends T>[] uVarArr, qb.o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.b.g(uVarArr, "sources is null");
        io.reactivex.internal.functions.b.g(oVar, "combiner is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        if (uVarArr.length == 0) {
            return empty();
        }
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.v((org.reactivestreams.u[]) uVarArr, (qb.o) oVar, i10, true));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concat(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10) {
        return fromPublisher(uVar).concatMap(io.reactivex.internal.functions.a.k(), i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatDelayError(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10, boolean z10) {
        return fromPublisher(uVar).concatMapDelayError(io.reactivex.internal.functions.a.k(), i10, z10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return merge(uVar, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar) {
        return mergeDelayError(uVar, bufferSize());
    }

    private <U, V> l<T> timeout0(org.reactivestreams.u<U> uVar, qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar, org.reactivestreams.u<? extends T> uVar2) {
        io.reactivex.internal.functions.b.g(oVar, "itemTimeoutIndicator is null");
        return io.reactivex.plugins.a.P(new o4(this, uVar, oVar, uVar2));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> zip(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, qb.o<? super Object[], ? extends R> oVar) {
        io.reactivex.internal.functions.b.g(oVar, "zipper is null");
        return fromPublisher(uVar).toList().flatMapPublisher(t1.n(oVar));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.h("none")
    public final void blockingSubscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2) {
        io.reactivex.internal.operators.flowable.l.c(this, gVar, gVar2, io.reactivex.internal.functions.a.f98615c);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<T> debounce(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.i0(this, j10, timeUnit, j0Var));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> delay(long j10, TimeUnit timeUnit, boolean z10) {
        return delay(j10, timeUnit, io.reactivex.schedulers.b.a(), z10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> delaySubscription(long j10, TimeUnit timeUnit, j0 j0Var) {
        return delaySubscription(timer(j10, timeUnit, j0Var));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> distinctUntilChanged(qb.d<? super T, ? super T> dVar) {
        io.reactivex.internal.functions.b.g(dVar, "comparer is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.p0(this, io.reactivex.internal.functions.a.k(), dVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, boolean z10, int i10) {
        return flatMap(oVar, z10, i10, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <K, V> l<io.reactivex.flowables.b<K, V>> groupBy(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, boolean z10) {
        return groupBy(oVar, oVar2, z10, bufferSize());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureBuffer(int i10, boolean z10) {
        return onBackpressureBuffer(i10, z10, false);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.parallel.b<T> parallel(int i10, int i11) {
        io.reactivex.internal.functions.b.h(i10, "parallelism");
        io.reactivex.internal.functions.b.h(i11, "prefetch");
        return io.reactivex.parallel.b.A(this, i10, i11);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return g3.u(t1.e(this, i10), oVar);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> retry(long j10) {
        return retry(j10, io.reactivex.internal.functions.a.c());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> skip(long j10, TimeUnit timeUnit, j0 j0Var) {
        return skipUntil(timer(j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> startWith(T t10) {
        io.reactivex.internal.functions.b.g(t10, "value is null");
        return concatArray(just(t10), this);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar) {
        return subscribe(gVar, gVar2, aVar, t1.i.INSTANCE);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<T> throttleLatest(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new m4(this, j10, timeUnit, j0Var, z10));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<io.reactivex.schedulers.d<T>> timeInterval(TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new n4(this, timeUnit, j0Var));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> timeout(long j10, TimeUnit timeUnit) {
        return timeout0(j10, timeUnit, null, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<io.reactivex.schedulers.d<T>> timestamp(TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return (l<io.reactivex.schedulers.d<T>>) map(io.reactivex.internal.functions.a.w(timeUnit, j0Var));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final <U extends Collection<? super T>> k0<U> toList(Callable<U> callable) {
        io.reactivex.internal.functions.b.g(callable, "collectionSupplier is null");
        return io.reactivex.plugins.a.S(new s4(this, callable));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <K, V> k0<Map<K, V>> toMap(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.b.g(oVar2, "valueSelector is null");
        return (k0<Map<K, V>>) collect(io.reactivex.internal.util.m.INSTANCE, io.reactivex.internal.functions.a.G(oVar, oVar2));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final <K, V> k0<Map<K, Collection<V>>> toMultimap(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, Callable<Map<K, Collection<V>>> callable) {
        return toMultimap(oVar, oVar2, callable, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<List<T>> toSortedList(Comparator<? super T> comparator, int i10) {
        io.reactivex.internal.functions.b.g(comparator, "comparator is null");
        return (k0<List<T>>) toList(i10).map(io.reactivex.internal.functions.a.o(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <T1, T2, R> l<R> withLatestFrom(org.reactivestreams.u<T1> uVar, org.reactivestreams.u<T2> uVar2, qb.h<? super T, ? super T1, ? super T2, R> hVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return withLatestFrom((org.reactivestreams.u<?>[]) new org.reactivestreams.u[]{uVar, uVar2}, io.reactivex.internal.functions.a.y(hVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U, R> l<R> zipWith(org.reactivestreams.u<? extends U> uVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return zip(this, uVar, cVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return concatArray(uVar, uVar2);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public static l<Long> interval(long j10, TimeUnit timeUnit) {
        return interval(j10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> merge(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10) {
        return fromPublisher(uVar).flatMap(io.reactivex.internal.functions.a.k(), i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends org.reactivestreams.u<? extends T>> uVar, int i10) {
        return fromPublisher(uVar).flatMap(io.reactivex.internal.functions.a.k(), true, i10);
    }

    @pb.b(pb.a.FULL)
    @pb.h("none")
    public final void blockingSubscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, int i10) {
        io.reactivex.internal.operators.flowable.l.d(this, gVar, gVar2, io.reactivex.internal.functions.a.f98615c, i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<List<T>> buffer(long j10, TimeUnit timeUnit, j0 j0Var) {
        return (l<List<T>>) buffer(j10, timeUnit, j0Var, Integer.MAX_VALUE, io.reactivex.internal.util.b.INSTANCE, false);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> concatWith(@pb.f y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.c0(this, yVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> delay(long j10, TimeUnit timeUnit, j0 j0Var) {
        return delay(j10, timeUnit, j0Var, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, boolean z10, int i10, int i11) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "bufferSize");
        if (this instanceof rb.m) {
            Object objCall = ((rb.m) this).call();
            if (objCall == null) {
                return empty();
            }
            return m3.a(objCall, oVar);
        }
        return io.reactivex.plugins.a.P(new a1(this, oVar, z10, i10, i11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U, V> l<V> flatMapIterable(qb.o<? super T, ? extends Iterable<? extends U>> oVar, qb.c<? super T, ? super U, ? extends V> cVar) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.g(cVar, "resultSelector is null");
        return (l<V>) flatMap(t1.a(oVar), cVar, false, bufferSize(), bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <K, V> l<io.reactivex.flowables.b<K, V>> groupBy(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.b.g(oVar2, "valueSelector is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new o1(this, oVar, oVar2, i10, z10, null));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> mergeWith(@pb.f y<? extends T> yVar) {
        io.reactivex.internal.functions.b.g(yVar, "other is null");
        return io.reactivex.plugins.a.P(new h2(this, yVar));
    }

    @pb.b(pb.a.SPECIAL)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureBuffer(int i10, boolean z10, boolean z11) {
        io.reactivex.internal.functions.b.h(i10, "capacity");
        return io.reactivex.plugins.a.P(new l2(this, i10, z11, z10, io.reactivex.internal.functions.a.f98615c));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> retry(long j10, qb.r<? super Throwable> rVar) {
        if (j10 >= 0) {
            io.reactivex.internal.functions.b.g(rVar, "predicate is null");
            return io.reactivex.plugins.a.P(new i3(this, j10, rVar));
        }
        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("times >= 0 required but it was ", j10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.SPECIAL)
    @pb.d
    public final io.reactivex.disposables.c subscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, qb.g<? super org.reactivestreams.w> gVar3) {
        io.reactivex.internal.functions.b.g(gVar, "onNext is null");
        io.reactivex.internal.functions.b.g(gVar2, "onError is null");
        io.reactivex.internal.functions.b.g(aVar, "onComplete is null");
        io.reactivex.internal.functions.b.g(gVar3, "onSubscribe is null");
        io.reactivex.internal.subscribers.m mVar = new io.reactivex.internal.subscribers.m(gVar, gVar2, aVar, gVar3);
        subscribe((q) mVar);
        return mVar;
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.subscribers.f<T> test(long j10, boolean z10) {
        io.reactivex.subscribers.f<T> fVar = new io.reactivex.subscribers.f<>(j10);
        if (z10) {
            fVar.cancel();
        }
        subscribe((q) fVar);
        return fVar;
    }

    @pb.f
    @pb.h("io.reactivex:computation")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> timeout(long j10, TimeUnit timeUnit, org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return timeout0(j10, timeUnit, uVar, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> l<T> concatEager(Iterable<? extends org.reactivestreams.u<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromFuture(Future<? extends T> future, long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return fromFuture(future, j10, timeUnit).subscribeOn(j0Var);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, S> l<T> generate(Callable<S> callable, qb.b<S, k<T>> bVar) {
        io.reactivex.internal.functions.b.g(bVar, "generator is null");
        return generate(callable, t1.i(bVar), io.reactivex.internal.functions.a.h());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public static l<Long> interval(long j10, TimeUnit timeUnit, j0 j0Var) {
        return interval(j10, j10, timeUnit, j0Var);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        return fromArray(t10, t11, t12);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return fromArray(uVar, uVar2).flatMap(io.reactivex.internal.functions.a.k(), false, 2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return fromArray(uVar, uVar2).flatMap(io.reactivex.internal.functions.a.k(), true, 2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, qb.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return zipArray(io.reactivex.internal.functions.a.x(cVar), false, bufferSize(), uVar, uVar2);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final T blockingFirst(T t10) {
        io.reactivex.internal.subscribers.d dVar = new io.reactivex.internal.subscribers.d(1);
        subscribe((q) dVar);
        T tA = dVar.a();
        return tA != null ? tA : t10;
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final T blockingLast(T t10) {
        io.reactivex.internal.subscribers.e eVar = new io.reactivex.internal.subscribers.e(1);
        subscribe((q) eVar);
        T tA = eVar.a();
        return tA != null ? tA : t10;
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.h("none")
    public final void blockingSubscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar) {
        io.reactivex.internal.operators.flowable.l.c(this, gVar, gVar2, aVar);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> delay(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.k0(this, Math.max(0L, j10), timeUnit, j0Var, z10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> doOnEach(qb.g<? super a0<T>> gVar) {
        io.reactivex.internal.functions.b.g(gVar, "onNotification is null");
        return doOnEach(io.reactivex.internal.functions.a.t(gVar), io.reactivex.internal.functions.a.s(gVar), io.reactivex.internal.functions.a.r(gVar), io.reactivex.internal.functions.a.f98615c);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.flowables.a<T> publish(int i10) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return s2.p(this, i10);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<T> sample(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return io.reactivex.plugins.a.P(new l3(this, j10, timeUnit, j0Var, z10));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final <K> k0<Map<K, Collection<T>>> toMultimap(qb.o<? super T, ? extends K> oVar) {
        return (k0<Map<K, Collection<T>>>) toMultimap(oVar, io.reactivex.internal.functions.a.k(), io.reactivex.internal.util.m.INSTANCE, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final k0<List<T>> toSortedList(int i10) {
        return toSortedList(io.reactivex.internal.functions.a.p(), i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, R> l<R> zipWith(org.reactivestreams.u<? extends U> uVar, qb.c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return zip(this, uVar, cVar, z10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concatEager(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, int i10, int i11) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "prefetch");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.y(new k1(iterable), io.reactivex.internal.functions.a.k(), i10, i11, io.reactivex.internal.util.j.IMMEDIATE));
    }

    @pb.b(pb.a.FULL)
    @pb.h("none")
    public final void blockingSubscribe(qb.g<? super T> gVar, qb.g<? super Throwable> gVar2, qb.a aVar, int i10) {
        io.reactivex.internal.operators.flowable.l.d(this, gVar, gVar2, aVar, i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<List<T>> buffer(long j10, TimeUnit timeUnit, j0 j0Var, int i10) {
        return (l<List<T>>) buffer(j10, timeUnit, j0Var, i10, io.reactivex.internal.util.b.INSTANCE, false);
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("none")
    public final l<T> concatWith(@pb.f i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.b0(this, iVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> mergeWith(@pb.f i iVar) {
        io.reactivex.internal.functions.b.g(iVar, "other is null");
        return io.reactivex.plugins.a.P(new g2(this, iVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.SPECIAL)
    @pb.d
    public final l<T> onBackpressureBuffer(int i10, boolean z10, boolean z11, qb.a aVar) {
        io.reactivex.internal.functions.b.g(aVar, "onOverflow is null");
        io.reactivex.internal.functions.b.h(i10, "capacity");
        return io.reactivex.plugins.a.P(new l2(this, i10, z11, z10, aVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, int i10, long j10, TimeUnit timeUnit) {
        return replay(oVar, i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> timeout(long j10, TimeUnit timeUnit, j0 j0Var, org.reactivestreams.u<? extends T> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "other is null");
        return timeout0(j10, timeUnit, uVar, j0Var);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<l<T>> window(long j10, long j11, TimeUnit timeUnit) {
        return window(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, R> l<R> zipWith(org.reactivestreams.u<? extends U> uVar, qb.c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return zip(this, uVar, cVar, z10, i10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, org.reactivestreams.u<? extends T> uVar3) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        return concatArray(uVar, uVar2, uVar3);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> fromFuture(Future<? extends T> future, j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return fromFuture(future).subscribeOn(j0Var);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T> k0<Boolean> sequenceEqual(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, int i10) {
        return sequenceEqual(uVar, uVar2, io.reactivex.internal.functions.b.d(), i10);
    }

    @pb.b(pb.a.SPECIAL)
    @pb.h("none")
    public final void blockingSubscribe(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.operators.flowable.l.b(this, vVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U, V> l<V> flatMapIterable(qb.o<? super T, ? extends Iterable<? extends U>> oVar, qb.c<? super T, ? super U, ? extends V> cVar, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.g(cVar, "resultSelector is null");
        return (l<V>) flatMap(t1.a(oVar), cVar, false, bufferSize(), i10);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, int i10, long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return g3.u(t1.f(this, i10, j10, timeUnit, j0Var), oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <K, V> k0<Map<K, V>> toMap(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, Callable<? extends Map<K, V>> callable) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.b.g(oVar2, "valueSelector is null");
        return (k0<Map<K, V>>) collect(callable, io.reactivex.internal.functions.a.G(oVar, oVar2));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<l<T>> window(long j10, long j11, TimeUnit timeUnit, j0 j0Var) {
        return window(j10, j11, timeUnit, j0Var, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <T1, T2, T3, R> l<R> withLatestFrom(org.reactivestreams.u<T1> uVar, org.reactivestreams.u<T2> uVar2, org.reactivestreams.u<T3> uVar3, qb.i<? super T, ? super T1, ? super T2, ? super T3, R> iVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        return withLatestFrom((org.reactivestreams.u<?>[]) new org.reactivestreams.u[]{uVar, uVar2, uVar3}, io.reactivex.internal.functions.a.z(iVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatest(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        return combineLatest(iterable, oVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, org.reactivestreams.u<? extends T> uVar3) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        return fromArray(uVar, uVar2, uVar3).flatMap(io.reactivex.internal.functions.a.k(), false, 3);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, org.reactivestreams.u<? extends T> uVar3) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        return fromArray(uVar, uVar2, uVar3).flatMap(io.reactivex.internal.functions.a.k(), true, 3);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, qb.c<? super T1, ? super T2, ? extends R> cVar, boolean z10) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return zipArray(io.reactivex.internal.functions.a.x(cVar), z10, bufferSize(), uVar, uVar2);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <TOpening, TClosing> l<List<T>> buffer(l<? extends TOpening> lVar, qb.o<? super TOpening, ? extends org.reactivestreams.u<? extends TClosing>> oVar) {
        return (l<List<T>>) buffer(lVar, oVar, io.reactivex.internal.util.b.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, V> l<T> delay(org.reactivestreams.u<U> uVar, qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar) {
        return delaySubscription(uVar).delay(oVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final k0<T> elementAt(long j10, T t10) {
        if (j10 >= 0) {
            io.reactivex.internal.functions.b.g(t10, "defaultItem is null");
            return io.reactivex.plugins.a.S(new w0(this, j10, t10));
        }
        throw new IndexOutOfBoundsException(androidx.camera.camera2.internal.u.a("index >= 0 required but it was ", j10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <K, V> l<io.reactivex.flowables.b<K, V>> groupBy(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, boolean z10, int i10, qb.o<? super qb.g<Object>, ? extends Map<K, Object>> oVar3) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.b.g(oVar2, "valueSelector is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        io.reactivex.internal.functions.b.g(oVar3, "evictingMapFactory is null");
        return io.reactivex.plugins.a.P(new o1(this, oVar, oVar2, i10, z10, oVar3));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <U> l<T> sample(org.reactivestreams.u<U> uVar) {
        io.reactivex.internal.functions.b.g(uVar, "sampler is null");
        return io.reactivex.plugins.a.P(new k3(this, uVar, false));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> take(long j10, TimeUnit timeUnit) {
        return takeUntil(timer(j10, timeUnit));
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("custom")
    public final l<T> timeout(long j10, TimeUnit timeUnit, j0 j0Var) {
        return timeout0(j10, timeUnit, null, j0Var);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<l<T>> window(long j10, long j11, TimeUnit timeUnit, j0 j0Var, int i10) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        io.reactivex.internal.functions.b.i(j10, "timespan");
        io.reactivex.internal.functions.b.i(j11, "timeskip");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        return io.reactivex.plugins.a.P(new z4(this, j10, j11, timeUnit, j0Var, Long.MAX_VALUE, i10, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, R> l<R> combineLatest(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        io.reactivex.internal.functions.b.g(oVar, "combiner is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.v((Iterable) iterable, (qb.o) oVar, i10, false));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatestDelayError(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar) {
        return combineLatestDelayError(iterable, oVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, S> l<T> generate(Callable<S> callable, qb.b<S, k<T>> bVar, qb.g<? super S> gVar) {
        io.reactivex.internal.functions.b.g(bVar, "generator is null");
        return generate(callable, t1.i(bVar), gVar);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        return fromArray(t10, t11, t12, t13);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final l<T> onBackpressureBuffer(int i10, qb.a aVar) {
        return onBackpressureBuffer(i10, false, false, aVar);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final l<T> skipLast(long j10, TimeUnit timeUnit) {
        return skipLast(j10, timeUnit, io.reactivex.schedulers.b.a(), false, bufferSize());
    }

    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    @pb.h("custom")
    public final l<T> take(long j10, TimeUnit timeUnit, j0 j0Var) {
        return takeUntil(timer(j10, timeUnit, j0Var));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <U, V> l<T> timeout(org.reactivestreams.u<U> uVar, qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar) {
        io.reactivex.internal.functions.b.g(uVar, "firstTimeoutIndicator is null");
        return timeout0(uVar, oVar, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final <K, V> k0<Map<K, Collection<V>>> toMultimap(qb.o<? super T, ? extends K> oVar, qb.o<? super T, ? extends V> oVar2, Callable<? extends Map<K, Collection<V>>> callable, qb.o<? super K, ? extends Collection<? super V>> oVar3) {
        io.reactivex.internal.functions.b.g(oVar, "keySelector is null");
        io.reactivex.internal.functions.b.g(oVar2, "valueSelector is null");
        io.reactivex.internal.functions.b.g(callable, "mapSupplier is null");
        io.reactivex.internal.functions.b.g(oVar3, "collectionFactory is null");
        return (k0<Map<K, Collection<V>>>) collect(callable, io.reactivex.internal.functions.a.H(oVar, oVar2, oVar3));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, R> l<R> combineLatestDelayError(Iterable<? extends org.reactivestreams.u<? extends T>> iterable, qb.o<? super Object[], ? extends R> oVar, int i10) {
        io.reactivex.internal.functions.b.g(iterable, "sources is null");
        io.reactivex.internal.functions.b.g(oVar, "combiner is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.v((Iterable) iterable, (qb.o) oVar, i10, true));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B> l<List<T>> buffer(Callable<? extends org.reactivestreams.u<B>> callable) {
        return (l<List<T>>) buffer(callable, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final l<T> doOnEach(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.internal.functions.b.g(vVar, "subscriber is null");
        return doOnEach(t1.m(vVar), t1.l(vVar), t1.k(vVar), io.reactivex.internal.functions.a.f98615c);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.SPECIAL)
    @pb.d
    public final l<T> onBackpressureBuffer(long j10, qb.a aVar, a aVar2) {
        io.reactivex.internal.functions.b.g(aVar2, "overflowStrategy is null");
        io.reactivex.internal.functions.b.i(j10, "capacity");
        return io.reactivex.plugins.a.P(new m2(this, j10, aVar, aVar2));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <U> l<T> sample(org.reactivestreams.u<U> uVar, boolean z10) {
        io.reactivex.internal.functions.b.g(uVar, "sampler is null");
        return io.reactivex.plugins.a.P(new k3(this, uVar, z10));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("none")
    public final l<T> skipLast(long j10, TimeUnit timeUnit, boolean z10) {
        return skipLast(j10, timeUnit, io.reactivex.schedulers.b.a(), z10, bufferSize());
    }

    @Override // org.reactivestreams.u
    @pb.b(pb.a.SPECIAL)
    @pb.h("none")
    public final void subscribe(org.reactivestreams.v<? super T> vVar) {
        if (vVar instanceof q) {
            subscribe((q) vVar);
        } else {
            io.reactivex.internal.functions.b.g(vVar, "s is null");
            subscribe((q) new io.reactivex.internal.subscribers.u(vVar));
        }
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> takeLast(long j10, long j11, TimeUnit timeUnit) {
        return takeLast(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), false, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> concat(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, org.reactivestreams.u<? extends T> uVar3, org.reactivestreams.u<? extends T> uVar4) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        return concatArray(uVar, uVar2, uVar3, uVar4);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T, S> l<T> generate(Callable<S> callable, qb.c<S, k<T>, S> cVar) {
        return generate(callable, cVar, io.reactivex.internal.functions.a.h());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, qb.c<? super T1, ? super T2, ? extends R> cVar, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return zipArray(io.reactivex.internal.functions.a.x(cVar), z10, i10, uVar, uVar2);
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("custom")
    public final l<T> skipLast(long j10, TimeUnit timeUnit, j0 j0Var) {
        return skipLast(j10, timeUnit, j0Var, false, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> takeLast(long j10, long j11, TimeUnit timeUnit, j0 j0Var) {
        return takeLast(j10, j11, timeUnit, j0Var, false, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U, V> l<T> timeout(org.reactivestreams.u<U> uVar, qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar, org.reactivestreams.u<? extends T> uVar2) {
        io.reactivex.internal.functions.b.g(uVar, "firstTimeoutSelector is null");
        io.reactivex.internal.functions.b.g(uVar2, "other is null");
        return timeout0(uVar, oVar, uVar2);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T, S> l<T> generate(Callable<S> callable, qb.c<S, k<T>, S> cVar, qb.g<? super S> gVar) {
        io.reactivex.internal.functions.b.g(callable, "initialState is null");
        io.reactivex.internal.functions.b.g(cVar, "generator is null");
        io.reactivex.internal.functions.b.g(gVar, "disposeState is null");
        return io.reactivex.plugins.a.P(new n1(callable, cVar, gVar));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> merge(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, org.reactivestreams.u<? extends T> uVar3, org.reactivestreams.u<? extends T> uVar4) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        return fromArray(uVar, uVar2, uVar3, uVar4).flatMap(io.reactivex.internal.functions.a.k(), false, 4);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> mergeDelayError(org.reactivestreams.u<? extends T> uVar, org.reactivestreams.u<? extends T> uVar2, org.reactivestreams.u<? extends T> uVar3, org.reactivestreams.u<? extends T> uVar4) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        return fromArray(uVar, uVar2, uVar3, uVar4).flatMap(io.reactivex.internal.functions.a.k(), true, 4);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B> l<List<T>> buffer(org.reactivestreams.u<B> uVar) {
        return (l<List<T>>) buffer(uVar, io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, qb.o<? super Throwable, ? extends org.reactivestreams.u<? extends R>> oVar2, Callable<? extends org.reactivestreams.u<? extends R>> callable) {
        io.reactivex.internal.functions.b.g(oVar, "onNextMapper is null");
        io.reactivex.internal.functions.b.g(oVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.b.g(callable, "onCompleteSupplier is null");
        return merge(new d2(this, oVar, oVar2, callable));
    }

    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    @pb.h("custom")
    public final l<T> skipLast(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        return skipLast(j10, timeUnit, j0Var, z10, bufferSize());
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final l<T> takeLast(long j10, long j11, TimeUnit timeUnit, j0 j0Var, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        if (j10 >= 0) {
            return io.reactivex.plugins.a.P(new g4(this, j10, j11, timeUnit, j0Var, i10, z10));
        }
        throw new IndexOutOfBoundsException(androidx.camera.camera2.internal.u.a("count >= 0 required but it was ", j10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <T1, T2, T3, T4, R> l<R> withLatestFrom(org.reactivestreams.u<T1> uVar, org.reactivestreams.u<T2> uVar2, org.reactivestreams.u<T3> uVar3, org.reactivestreams.u<T4> uVar4, qb.j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> jVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        return withLatestFrom((org.reactivestreams.u<?>[]) new org.reactivestreams.u[]{uVar, uVar2, uVar3, uVar4}, io.reactivex.internal.functions.a.A(jVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public static <T1, T2, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, qb.c<? super T1, ? super T2, ? extends R> cVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        return combineLatest(io.reactivex.internal.functions.a.x(cVar), uVar, uVar2);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, int i10, j0 j0Var) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return g3.u(t1.e(this, i10), t1.h(oVar, j0Var));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<T> retry(qb.r<? super Throwable> rVar) {
        return retry(Long.MAX_VALUE, rVar);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.UNBOUNDED_IN)
    @pb.d
    public final l<T> skipLast(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10, int i10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new x3(this, j10, timeUnit, j0Var, i10 << 1, z10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13, T t14) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        io.reactivex.internal.functions.b.g(t14, "item5 is null");
        return fromArray(t10, t11, t12, t13, t14);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, qb.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        return zipArray(io.reactivex.internal.functions.a.y(hVar), false, bufferSize(), uVar, uVar2, uVar3);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final l<List<T>> buffer(int i10) {
        return buffer(i10, i10);
    }

    @pb.b(pb.a.SPECIAL)
    @pb.h("none")
    public final void subscribe(q<? super T> qVar) {
        io.reactivex.internal.functions.b.g(qVar, "s is null");
        try {
            org.reactivestreams.v<? super T> vVarH0 = io.reactivex.plugins.a.h0(this, qVar);
            io.reactivex.internal.functions.b.g(vVarH0, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(vVarH0);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<l<T>> window(long j10, TimeUnit timeUnit) {
        return window(j10, timeUnit, io.reactivex.schedulers.b.a(), Long.MAX_VALUE, false);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U extends Collection<? super T>> l<U> buffer(int i10, int i11, Callable<U> callable) {
        io.reactivex.internal.functions.b.h(i10, "count");
        io.reactivex.internal.functions.b.h(i11, "skip");
        io.reactivex.internal.functions.b.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.m(this, i10, i11, callable));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<l<T>> window(long j10, TimeUnit timeUnit, long j11) {
        return window(j10, timeUnit, io.reactivex.schedulers.b.a(), j11, false);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends R>> oVar, qb.o<Throwable, ? extends org.reactivestreams.u<? extends R>> oVar2, Callable<? extends org.reactivestreams.u<? extends R>> callable, int i10) {
        io.reactivex.internal.functions.b.g(oVar, "onNextMapper is null");
        io.reactivex.internal.functions.b.g(oVar2, "onErrorMapper is null");
        io.reactivex.internal.functions.b.g(callable, "onCompleteSupplier is null");
        return merge(new d2(this, oVar, oVar2, callable), i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<l<T>> window(long j10, TimeUnit timeUnit, long j11, boolean z10) {
        return window(j10, timeUnit, io.reactivex.schedulers.b.a(), j11, z10);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, qb.h<? super T1, ? super T2, ? super T3, ? extends R> hVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        return combineLatest(io.reactivex.internal.functions.a.y(hVar), uVar, uVar2, uVar3);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<l<T>> window(long j10, TimeUnit timeUnit, j0 j0Var) {
        return window(j10, timeUnit, j0Var, Long.MAX_VALUE, false);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, qb.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        return zipArray(io.reactivex.internal.functions.a.z(iVar), false, bufferSize(), uVar, uVar2, uVar3, uVar4);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<l<T>> window(long j10, TimeUnit timeUnit, j0 j0Var, long j11) {
        return window(j10, timeUnit, j0Var, j11, false);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <R> l<R> withLatestFrom(org.reactivestreams.u<?>[] uVarArr, qb.o<? super Object[], R> oVar) {
        io.reactivex.internal.functions.b.g(uVarArr, "others is null");
        io.reactivex.internal.functions.b.g(oVar, "combiner is null");
        return io.reactivex.plugins.a.P(new b5(this, uVarArr, oVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U extends Collection<? super T>> l<U> buffer(int i10, Callable<U> callable) {
        return buffer(i10, i10, callable);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, long j10, TimeUnit timeUnit) {
        return replay(oVar, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final l<l<T>> window(long j10, TimeUnit timeUnit, j0 j0Var, long j11, boolean z10) {
        return window(j10, timeUnit, j0Var, j11, z10, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13, T t14, T t15) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        io.reactivex.internal.functions.b.g(t14, "item5 is null");
        io.reactivex.internal.functions.b.g(t15, "item6 is null");
        return fromArray(t10, t11, t12, t13, t14, t15);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<List<T>> buffer(long j10, long j11, TimeUnit timeUnit) {
        return (l<List<T>>) buffer(j10, j11, timeUnit, io.reactivex.schedulers.b.a(), io.reactivex.internal.util.b.INSTANCE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        return flatMap(oVar, cVar, false, bufferSize(), bufferSize());
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return g3.u(t1.g(this, j10, timeUnit, j0Var), oVar);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final l<l<T>> window(long j10, TimeUnit timeUnit, j0 j0Var, long j11, boolean z10, int i10) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.i(j11, "count");
        return io.reactivex.plugins.a.P(new z4(this, j10, j10, timeUnit, j0Var, j11, i10, z10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, qb.i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> iVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        return combineLatest(io.reactivex.internal.functions.a.z(iVar), uVar, uVar2, uVar3, uVar4);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar, boolean z10) {
        return flatMap(oVar, cVar, z10, bufferSize(), bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.PASS_THROUGH)
    @pb.d
    public final <R> l<R> withLatestFrom(Iterable<? extends org.reactivestreams.u<?>> iterable, qb.o<? super Object[], R> oVar) {
        io.reactivex.internal.functions.b.g(iterable, "others is null");
        io.reactivex.internal.functions.b.g(oVar, "combiner is null");
        return io.reactivex.plugins.a.P(new b5(this, iterable, oVar));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10) {
        return flatMap(oVar, cVar, z10, i10, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, qb.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        return zipArray(io.reactivex.internal.functions.a.A(jVar), false, bufferSize(), uVar, uVar2, uVar3, uVar4, uVar5);
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <U extends Collection<? super T>> l<U> buffer(long j10, long j11, TimeUnit timeUnit, j0 j0Var, Callable<U> callable) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.r(this, j10, j11, timeUnit, j0Var, callable, Integer.MAX_VALUE, false));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <U, R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar, boolean z10, int i10, int i11) {
        io.reactivex.internal.functions.b.g(oVar, "mapper is null");
        io.reactivex.internal.functions.b.g(cVar, "combiner is null");
        io.reactivex.internal.functions.b.h(i10, "maxConcurrency");
        io.reactivex.internal.functions.b.h(i11, "bufferSize");
        return flatMap(t1.b(oVar, cVar), z10, i10, i11);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> takeLast(long j10, TimeUnit timeUnit) {
        return takeLast(j10, timeUnit, io.reactivex.schedulers.b.a(), false, bufferSize());
    }

    @pb.f
    @pb.h("custom")
    @pb.b(pb.a.FULL)
    @pb.d
    public final <R> l<R> replay(qb.o<? super l<T>, ? extends org.reactivestreams.u<R>> oVar, j0 j0Var) {
        io.reactivex.internal.functions.b.g(oVar, "selector is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return g3.u(t1.d(this), t1.h(oVar, j0Var));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<T> takeLast(long j10, TimeUnit timeUnit, boolean z10) {
        return takeLast(j10, timeUnit, io.reactivex.schedulers.b.a(), z10, bufferSize());
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> takeLast(long j10, TimeUnit timeUnit, j0 j0Var) {
        return takeLast(j10, timeUnit, j0Var, false, bufferSize());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B> l<l<T>> window(org.reactivestreams.u<B> uVar) {
        return window(uVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, qb.j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> jVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        return combineLatest(io.reactivex.internal.functions.a.A(jVar), uVar, uVar2, uVar3, uVar4, uVar5);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> takeLast(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10) {
        return takeLast(j10, timeUnit, j0Var, z10, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <B> l<l<T>> window(org.reactivestreams.u<B> uVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "boundaryIndicator is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new w4(this, uVar, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        io.reactivex.internal.functions.b.g(t14, "item5 is null");
        io.reactivex.internal.functions.b.g(t15, "item6 is null");
        io.reactivex.internal.functions.b.g(t16, "item7 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<List<T>> buffer(long j10, TimeUnit timeUnit) {
        return buffer(j10, timeUnit, io.reactivex.schedulers.b.a(), Integer.MAX_VALUE);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final l<T> takeLast(long j10, TimeUnit timeUnit, j0 j0Var, boolean z10, int i10) {
        return takeLast(Long.MAX_VALUE, j10, timeUnit, j0Var, z10, i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final l<List<T>> buffer(long j10, TimeUnit timeUnit, int i10) {
        return buffer(j10, timeUnit, io.reactivex.schedulers.b.a(), i10);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final <U, R> l<R> flatMap(qb.o<? super T, ? extends org.reactivestreams.u<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar, int i10) {
        return flatMap(oVar, cVar, false, i10, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, qb.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        return zipArray(io.reactivex.internal.functions.a.B(kVar), false, bufferSize(), uVar, uVar2, uVar3, uVar4, uVar5, uVar6);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("custom")
    public final <U extends Collection<? super T>> l<U> buffer(long j10, TimeUnit timeUnit, j0 j0Var, int i10, Callable<U> callable, boolean z10) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.g(callable, "bufferSupplier is null");
        io.reactivex.internal.functions.b.h(i10, "count");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.r(this, j10, j10, timeUnit, j0Var, callable, i10, z10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("none")
    public final io.reactivex.flowables.a<T> replay(int i10) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return g3.p(this, i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <U, V> l<l<T>> window(org.reactivestreams.u<U> uVar, qb.o<? super U, ? extends org.reactivestreams.u<V>> oVar) {
        return window(uVar, oVar, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <U, V> l<l<T>> window(org.reactivestreams.u<U> uVar, qb.o<? super U, ? extends org.reactivestreams.u<V>> oVar, int i10) {
        io.reactivex.internal.functions.b.g(uVar, "openingIndicator is null");
        io.reactivex.internal.functions.b.g(oVar, "closingIndicator is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new x4(this, uVar, oVar, i10));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final io.reactivex.flowables.a<T> replay(int i10, long j10, TimeUnit timeUnit) {
        return replay(i10, j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, qb.k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> kVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        return combineLatest(io.reactivex.internal.functions.a.B(kVar), uVar, uVar2, uVar3, uVar4, uVar5, uVar6);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final io.reactivex.flowables.a<T> replay(int i10, long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return g3.r(this, j10, timeUnit, j0Var, i10);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <TOpening, TClosing, U extends Collection<? super T>> l<U> buffer(l<? extends TOpening> lVar, qb.o<? super TOpening, ? extends org.reactivestreams.u<? extends TClosing>> oVar, Callable<U> callable) {
        io.reactivex.internal.functions.b.g(lVar, "openingIndicator is null");
        io.reactivex.internal.functions.b.g(oVar, "closingIndicator is null");
        io.reactivex.internal.functions.b.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.o(this, lVar, oVar, callable));
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B> l<l<T>> window(Callable<? extends org.reactivestreams.u<B>> callable) {
        return window(callable, bufferSize());
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        io.reactivex.internal.functions.b.g(t14, "item5 is null");
        io.reactivex.internal.functions.b.g(t15, "item6 is null");
        io.reactivex.internal.functions.b.g(t16, "item7 is null");
        io.reactivex.internal.functions.b.g(t17, "item8 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.ERROR)
    @pb.d
    public final <B> l<l<T>> window(Callable<? extends org.reactivestreams.u<B>> callable, int i10) {
        io.reactivex.internal.functions.b.g(callable, "boundaryIndicatorSupplier is null");
        io.reactivex.internal.functions.b.h(i10, "bufferSize");
        return io.reactivex.plugins.a.P(new y4(this, callable, i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, T7, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, org.reactivestreams.u<? extends T7> uVar7, qb.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(uVar7, "source7 is null");
        return zipArray(io.reactivex.internal.functions.a.C(lVar), false, bufferSize(), uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final io.reactivex.flowables.a<T> replay(int i10, j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return g3.v(replay(i10), j0Var);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B> l<List<T>> buffer(org.reactivestreams.u<B> uVar, int i10) {
        io.reactivex.internal.functions.b.h(i10, "initialCapacity");
        return (l<List<T>>) buffer(uVar, io.reactivex.internal.functions.a.f(i10));
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, T7, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, org.reactivestreams.u<? extends T7> uVar7, qb.l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> lVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(uVar7, "source7 is null");
        return combineLatest(io.reactivex.internal.functions.a.C(lVar), uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7);
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("io.reactivex:computation")
    public final io.reactivex.flowables.a<T> replay(long j10, TimeUnit timeUnit) {
        return replay(j10, timeUnit, io.reactivex.schedulers.b.a());
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B, U extends Collection<? super T>> l<U> buffer(org.reactivestreams.u<B> uVar, Callable<U> callable) {
        io.reactivex.internal.functions.b.g(uVar, "boundaryIndicator is null");
        io.reactivex.internal.functions.b.g(callable, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.q(this, uVar, callable));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final io.reactivex.flowables.a<T> replay(long j10, TimeUnit timeUnit, j0 j0Var) {
        io.reactivex.internal.functions.b.g(timeUnit, "unit is null");
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return g3.r(this, j10, timeUnit, j0Var, Integer.MAX_VALUE);
    }

    @pb.b(pb.a.ERROR)
    @pb.d
    @pb.h("none")
    public final <B, U extends Collection<? super T>> l<U> buffer(Callable<? extends org.reactivestreams.u<B>> callable, Callable<U> callable2) {
        io.reactivex.internal.functions.b.g(callable, "boundaryIndicatorSupplier is null");
        io.reactivex.internal.functions.b.g(callable2, "bufferSupplier is null");
        return io.reactivex.plugins.a.P(new io.reactivex.internal.operators.flowable.p(this, callable, callable2));
    }

    @pb.b(pb.a.FULL)
    @pb.d
    @pb.h("custom")
    public final io.reactivex.flowables.a<T> replay(j0 j0Var) {
        io.reactivex.internal.functions.b.g(j0Var, "scheduler is null");
        return g3.v(replay(), j0Var);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        io.reactivex.internal.functions.b.g(t14, "item5 is null");
        io.reactivex.internal.functions.b.g(t15, "item6 is null");
        io.reactivex.internal.functions.b.g(t16, "item7 is null");
        io.reactivex.internal.functions.b.g(t17, "item8 is null");
        io.reactivex.internal.functions.b.g(t18, "item9 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17, t18);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, org.reactivestreams.u<? extends T7> uVar7, org.reactivestreams.u<? extends T8> uVar8, qb.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(uVar7, "source7 is null");
        io.reactivex.internal.functions.b.g(uVar8, "source8 is null");
        return zipArray(io.reactivex.internal.functions.a.D(mVar), false, bufferSize(), uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, org.reactivestreams.u<? extends T7> uVar7, org.reactivestreams.u<? extends T8> uVar8, qb.m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> mVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(uVar7, "source7 is null");
        io.reactivex.internal.functions.b.g(uVar8, "source8 is null");
        return combineLatest(io.reactivex.internal.functions.a.D(mVar), uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> l<R> zip(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, org.reactivestreams.u<? extends T7> uVar7, org.reactivestreams.u<? extends T8> uVar8, org.reactivestreams.u<? extends T9> uVar9, qb.n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(uVar7, "source7 is null");
        io.reactivex.internal.functions.b.g(uVar8, "source8 is null");
        io.reactivex.internal.functions.b.g(uVar9, "source9 is null");
        return zipArray(io.reactivex.internal.functions.a.E(nVar), false, bufferSize(), uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T> l<T> just(T t10, T t11, T t12, T t13, T t14, T t15, T t16, T t17, T t18, T t19) {
        io.reactivex.internal.functions.b.g(t10, "item1 is null");
        io.reactivex.internal.functions.b.g(t11, "item2 is null");
        io.reactivex.internal.functions.b.g(t12, "item3 is null");
        io.reactivex.internal.functions.b.g(t13, "item4 is null");
        io.reactivex.internal.functions.b.g(t14, "item5 is null");
        io.reactivex.internal.functions.b.g(t15, "item6 is null");
        io.reactivex.internal.functions.b.g(t16, "item7 is null");
        io.reactivex.internal.functions.b.g(t17, "item8 is null");
        io.reactivex.internal.functions.b.g(t18, "item9 is null");
        io.reactivex.internal.functions.b.g(t19, "item10 is null");
        return fromArray(t10, t11, t12, t13, t14, t15, t16, t17, t18, t19);
    }

    @pb.f
    @pb.h("none")
    @pb.b(pb.a.FULL)
    @pb.d
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> l<R> combineLatest(org.reactivestreams.u<? extends T1> uVar, org.reactivestreams.u<? extends T2> uVar2, org.reactivestreams.u<? extends T3> uVar3, org.reactivestreams.u<? extends T4> uVar4, org.reactivestreams.u<? extends T5> uVar5, org.reactivestreams.u<? extends T6> uVar6, org.reactivestreams.u<? extends T7> uVar7, org.reactivestreams.u<? extends T8> uVar8, org.reactivestreams.u<? extends T9> uVar9, qb.n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> nVar) {
        io.reactivex.internal.functions.b.g(uVar, "source1 is null");
        io.reactivex.internal.functions.b.g(uVar2, "source2 is null");
        io.reactivex.internal.functions.b.g(uVar3, "source3 is null");
        io.reactivex.internal.functions.b.g(uVar4, "source4 is null");
        io.reactivex.internal.functions.b.g(uVar5, "source5 is null");
        io.reactivex.internal.functions.b.g(uVar6, "source6 is null");
        io.reactivex.internal.functions.b.g(uVar7, "source7 is null");
        io.reactivex.internal.functions.b.g(uVar8, "source8 is null");
        io.reactivex.internal.functions.b.g(uVar9, "source9 is null");
        return combineLatest(io.reactivex.internal.functions.a.E(nVar), uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9);
    }
}