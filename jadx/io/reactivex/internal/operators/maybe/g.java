package io.reactivex.internal.operators.maybe;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeConcatIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends io.reactivex.y<? extends T>> f100722a;

    /* JADX INFO: compiled from: MaybeConcatIterable.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.v<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f100723g = 3520831347801429610L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100724a;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Iterator<? extends io.reactivex.y<? extends T>> f100728e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f100729f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicLong f100725b = new AtomicLong();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f100727d = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<Object> f100726c = new AtomicReference<>(io.reactivex.internal.util.q.COMPLETE);

        a(org.reactivestreams.v<? super T> vVar, Iterator<? extends io.reactivex.y<? extends T>> it) {
            this.f100724a = vVar;
            this.f100728e = it;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.f100726c;
            org.reactivestreams.v<? super T> vVar = this.f100724a;
            io.reactivex.internal.disposables.h hVar = this.f100727d;
            while (!hVar.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != io.reactivex.internal.util.q.COMPLETE) {
                        long j10 = this.f100729f;
                        if (j10 != this.f100725b.get()) {
                            this.f100729f = j10 + 1;
                            atomicReference.lazySet(null);
                            vVar.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!hVar.isDisposed()) {
                        try {
                            if (this.f100728e.hasNext()) {
                                try {
                                    io.reactivex.y<? extends T> next = this.f100728e.next();
                                    io.reactivex.internal.functions.b.g(next, "The source Iterator returned a null MaybeSource");
                                    next.subscribe(this);
                                } catch (Throwable th) {
                                    io.reactivex.exceptions.a.b(th);
                                    vVar.onError(th);
                                    return;
                                }
                            } else {
                                vVar.onComplete();
                            }
                        } catch (Throwable th2) {
                            io.reactivex.exceptions.a.b(th2);
                            vVar.onError(th2);
                            return;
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
            io.reactivex.internal.disposables.h hVar = this.f100727d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100726c.lazySet(io.reactivex.internal.util.q.COMPLETE);
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100724a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f100727d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100726c.lazySet(t10);
            a();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100725b, j10);
                a();
            }
        }
    }

    public g(Iterable<? extends io.reactivex.y<? extends T>> iterable) {
        this.f100722a = iterable;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        try {
            Iterator<? extends io.reactivex.y<? extends T>> it = this.f100722a.iterator();
            io.reactivex.internal.functions.b.g(it, "The sources Iterable returned a null Iterator");
            a aVar = new a(vVar, it);
            vVar.onSubscribe(aVar);
            aVar.a();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.subscriptions.g.b(th, vVar);
        }
    }
}