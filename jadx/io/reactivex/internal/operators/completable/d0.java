package io.reactivex.internal.operators.completable;

import io.reactivex.internal.operators.completable.c0;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableMergeDelayErrorIterable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterable<? extends io.reactivex.i> f98807a;

    public d0(Iterable<? extends io.reactivex.i> iterable) {
        this.f98807a = iterable;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        fVar.onSubscribe(bVar);
        try {
            Iterator<? extends io.reactivex.i> it = this.f98807a.iterator();
            io.reactivex.internal.functions.b.g(it, "The source iterator returned is null");
            Iterator<? extends io.reactivex.i> it2 = it;
            AtomicInteger atomicInteger = new AtomicInteger(1);
            io.reactivex.internal.util.c cVar = new io.reactivex.internal.util.c();
            while (!bVar.isDisposed()) {
                try {
                    if (it2.hasNext()) {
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
                            iVar.subscribe(new c0.a(fVar, bVar, cVar, atomicInteger));
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            io.reactivex.internal.util.k.a(cVar, th);
                        }
                    }
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    io.reactivex.internal.util.k.a(cVar, th2);
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (thC == null) {
                        fVar.onComplete();
                        return;
                    } else {
                        fVar.onError(thC);
                        return;
                    }
                }
                return;
            }
        } catch (Throwable th3) {
            io.reactivex.exceptions.a.b(th3);
            fVar.onError(th3);
        }
    }
}