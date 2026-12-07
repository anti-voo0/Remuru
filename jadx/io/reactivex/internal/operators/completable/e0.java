package io.reactivex.internal.operators.completable;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableMergeIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends io.reactivex.i> f98814a;

    /* JADX INFO: compiled from: CompletableMergeIterable.java */
    static final class a extends AtomicBoolean implements io.reactivex.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98815d = -7730517613164279224L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.disposables.b f98816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.f f98817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicInteger f98818c;

        a(io.reactivex.f fVar, io.reactivex.disposables.b bVar, AtomicInteger atomicInteger) {
            this.f98817b = fVar;
            this.f98816a = bVar;
            this.f98818c = atomicInteger;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.f98818c.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.f98817b.onComplete();
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98816a.dispose();
            if (compareAndSet(false, true)) {
                this.f98817b.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98816a.c(cVar);
        }
    }

    public e0(Iterable<? extends io.reactivex.i> iterable) {
        this.f98814a = iterable;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        fVar.onSubscribe(bVar);
        try {
            Iterator<? extends io.reactivex.i> it = this.f98814a.iterator();
            io.reactivex.internal.functions.b.g(it, "The source iterator returned is null");
            Iterator<? extends io.reactivex.i> it2 = it;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            a aVar = new a(fVar, bVar, atomicInteger);
            while (!bVar.isDisposed()) {
                try {
                    if (!it2.hasNext()) {
                        aVar.onComplete();
                        return;
                    }
                    if (bVar.isDisposed()) {
                        return;
                    }
                    try {
                        io.reactivex.i next = it2.next();
                        io.reactivex.internal.functions.b.g(next, "The iterator returned a null CompletableSource");
                        io.reactivex.i iVar = next;
                        if (bVar.isDisposed()) {
                            return;
                        }
                        atomicInteger.getAndIncrement();
                        iVar.subscribe(aVar);
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        bVar.dispose();
                        aVar.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    bVar.dispose();
                    aVar.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            fVar.onError(th3);
        }
    }
}