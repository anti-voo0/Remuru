package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableMergeDelayErrorArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i[] f98786a;

    /* JADX INFO: compiled from: CompletableMergeDelayErrorArray.java */
    static final class a implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.b f98788b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f98789c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicInteger f98790d;

        a(io.reactivex.f fVar, io.reactivex.disposables.b bVar, io.reactivex.internal.util.c cVar, AtomicInteger atomicInteger) {
            this.f98787a = fVar;
            this.f98788b = bVar;
            this.f98789c = cVar;
            this.f98790d = atomicInteger;
        }

        void a() {
            if (this.f98790d.decrementAndGet() == 0) {
                io.reactivex.internal.util.c cVar = this.f98789c;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC == null) {
                    this.f98787a.onComplete();
                } else {
                    this.f98787a.onError(thC);
                }
            }
        }

        @Override // io.reactivex.f
        public void onComplete() {
            a();
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f98789c;
            cVar.getClass();
            if (io.reactivex.internal.util.k.a(cVar, th)) {
                a();
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98788b.c(cVar);
        }
    }

    public c0(io.reactivex.i[] iVarArr) {
        this.f98786a = iVarArr;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        AtomicInteger atomicInteger = new AtomicInteger(this.f98786a.length + 1);
        io.reactivex.internal.util.c cVar = new io.reactivex.internal.util.c();
        fVar.onSubscribe(bVar);
        for (io.reactivex.i iVar : this.f98786a) {
            if (bVar.isDisposed()) {
                return;
            }
            if (iVar == null) {
                io.reactivex.internal.util.k.a(cVar, new NullPointerException("A completable source is null"));
                atomicInteger.decrementAndGet();
            } else {
                iVar.subscribe(new a(fVar, bVar, cVar, atomicInteger));
            }
        }
        if (atomicInteger.decrementAndGet() == 0) {
            Throwable thC = io.reactivex.internal.util.k.c(cVar);
            if (thC == null) {
                fVar.onComplete();
            } else {
                fVar.onError(thC);
            }
        }
    }
}