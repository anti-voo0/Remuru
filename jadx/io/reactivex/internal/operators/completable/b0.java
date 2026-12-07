package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableMergeArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0 extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i[] f98772a;

    /* JADX INFO: compiled from: CompletableMergeArray.java */
    static final class a extends AtomicInteger implements io.reactivex.f {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f98773d = -8360547806504310570L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98774a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicBoolean f98775b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f98776c;

        a(io.reactivex.f fVar, AtomicBoolean atomicBoolean, io.reactivex.disposables.b bVar, int i10) {
            this.f98774a = fVar;
            this.f98775b = atomicBoolean;
            this.f98776c = bVar;
            lazySet(i10);
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (decrementAndGet() == 0 && this.f98775b.compareAndSet(false, true)) {
                this.f98774a.onComplete();
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f98776c.dispose();
            if (this.f98775b.compareAndSet(false, true)) {
                this.f98774a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98776c.c(cVar);
        }
    }

    public b0(io.reactivex.i[] iVarArr) {
        this.f98772a = iVarArr;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        a aVar = new a(fVar, new AtomicBoolean(), bVar, this.f98772a.length + 1);
        fVar.onSubscribe(bVar);
        for (io.reactivex.i iVar : this.f98772a) {
            if (bVar.isDisposed()) {
                return;
            }
            if (iVar == null) {
                bVar.dispose();
                aVar.onError(new NullPointerException("A completable source is null"));
                return;
            }
            iVar.subscribe(aVar);
        }
        aVar.onComplete();
    }
}