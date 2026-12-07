package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeConcatArrayDelayError.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<? extends T>[] f100699a;

    /* JADX INFO: compiled from: MaybeConcatArrayDelayError.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.v<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f100700i = 3520831347801429610L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100701a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.y<? extends T>[] f100705e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f100707g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f100708h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLong f100702b = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f100704d = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<Object> f100703c = new AtomicReference<>(io.reactivex.internal.util.q.COMPLETE);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f100706f = new io.reactivex.internal.util.c();

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.y<? extends T>[] yVarArr) {
            this.f100701a = vVar;
            this.f100705e = yVarArr;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.f100703c;
            org.reactivestreams.v<? super T> vVar = this.f100701a;
            io.reactivex.internal.disposables.h hVar = this.f100704d;
            while (!hVar.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != io.reactivex.internal.util.q.COMPLETE) {
                        long j10 = this.f100708h;
                        if (j10 != this.f100702b.get()) {
                            this.f100708h = j10 + 1;
                            atomicReference.lazySet(null);
                            vVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!hVar.isDisposed()) {
                        int i10 = this.f100707g;
                        io.reactivex.y<? extends T>[] yVarArr = this.f100705e;
                        if (i10 == yVarArr.length) {
                            if (this.f100706f.get() == null) {
                                vVar.onComplete();
                                return;
                            } else {
                                io.reactivex.internal.util.c cVar = this.f100706f;
                                io.reactivex.internal.operators.flowable.n.a(cVar, cVar, vVar);
                                return;
                            }
                        }
                        this.f100707g = i10 + 1;
                        yVarArr[i10].subscribe(this);
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.disposables.h hVar = this.f100704d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100703c.lazySet(io.reactivex.internal.util.q.COMPLETE);
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100703c.lazySet(io.reactivex.internal.util.q.COMPLETE);
            io.reactivex.internal.util.c cVar = this.f100706f;
            cVar.getClass();
            if (io.reactivex.internal.util.k.a(cVar, th)) {
                a();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f100704d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100703c.lazySet(t10);
            a();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100702b, j10);
                a();
            }
        }
    }

    public f(io.reactivex.y<? extends T>[] yVarArr) {
        this.f100699a = yVarArr;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar, this.f100699a);
        vVar.onSubscribe(aVar);
        aVar.a();
    }
}