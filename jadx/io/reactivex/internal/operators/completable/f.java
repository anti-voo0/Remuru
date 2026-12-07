package io.reactivex.internal.operators.completable;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableConcatIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends io.reactivex.i> f98819a;

    /* JADX INFO: compiled from: CompletableConcatIterable.java */
    static final class a extends AtomicInteger implements io.reactivex.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98820d = -7965400327305809232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Iterator<? extends io.reactivex.i> f98822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f98823c = new io.reactivex.internal.disposables.h();

        a(io.reactivex.f fVar, Iterator<? extends io.reactivex.i> it) {
            this.f98821a = fVar;
            this.f98822b = it;
        }

        void a() {
            if (!this.f98823c.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends io.reactivex.i> it = this.f98822b;
                while (!this.f98823c.isDisposed()) {
                    try {
                        if (!it.hasNext()) {
                            this.f98821a.onComplete();
                            return;
                        }
                        try {
                            io.reactivex.i next = it.next();
                            io.reactivex.internal.functions.b.g(next, "The CompletableSource returned is null");
                            next.subscribe(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f98821a.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        io.reactivex.exceptions.a.b(th2);
                        this.f98821a.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.f
        public void onComplete() {
            a();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98821a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f98823c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }
    }

    public f(Iterable<? extends io.reactivex.i> iterable) {
        this.f98819a = iterable;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        try {
            Iterator<? extends io.reactivex.i> it = this.f98819a.iterator();
            io.reactivex.internal.functions.b.g(it, "The iterator returned is null");
            a aVar = new a(fVar, it);
            fVar.onSubscribe(aVar.f98823c);
            aVar.a();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.g(th, fVar);
        }
    }
}