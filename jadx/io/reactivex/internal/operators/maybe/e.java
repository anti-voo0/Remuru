package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeConcatArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<? extends T>[] f100674a;

    /* JADX INFO: compiled from: MaybeConcatArray.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.v<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f100675h = 3520831347801429610L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100676a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.y<? extends T>[] f100680e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f100681f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f100682g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLong f100677b = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f100679d = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<Object> f100678c = new AtomicReference<>(io.reactivex.internal.util.q.COMPLETE);

        a(org.reactivestreams.v<? super T> vVar, io.reactivex.y<? extends T>[] yVarArr) {
            this.f100676a = vVar;
            this.f100680e = yVarArr;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.f100678c;
            org.reactivestreams.v<? super T> vVar = this.f100676a;
            io.reactivex.internal.disposables.h hVar = this.f100679d;
            while (!hVar.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != io.reactivex.internal.util.q.COMPLETE) {
                        long j10 = this.f100682g;
                        if (j10 != this.f100677b.get()) {
                            this.f100682g = j10 + 1;
                            atomicReference.lazySet(null);
                            vVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!hVar.isDisposed()) {
                        int i10 = this.f100681f;
                        io.reactivex.y<? extends T>[] yVarArr = this.f100680e;
                        if (i10 == yVarArr.length) {
                            vVar.onComplete();
                            return;
                        } else {
                            this.f100681f = i10 + 1;
                            yVarArr[i10].subscribe(this);
                        }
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
            io.reactivex.internal.disposables.h hVar = this.f100679d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100678c.lazySet(io.reactivex.internal.util.q.COMPLETE);
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100676a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f100679d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100678c.lazySet(t10);
            a();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100677b, j10);
                a();
            }
        }
    }

    public e(io.reactivex.y<? extends T>[] yVarArr) {
        this.f100674a = yVarArr;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        a aVar = new a(vVar, this.f100674a);
        vVar.onSubscribe(aVar);
        aVar.a();
    }
}