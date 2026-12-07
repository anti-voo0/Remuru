package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: CompletableConcatArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i[] f98808a;

    /* JADX INFO: compiled from: CompletableConcatArray.java */
    static final class a extends AtomicInteger implements io.reactivex.f {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f98809e = -7965400327305809232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i[] f98811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f98812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f98813d = new io.reactivex.internal.disposables.h();

        a(io.reactivex.f fVar, io.reactivex.i[] iVarArr) {
            this.f98810a = fVar;
            this.f98811b = iVarArr;
        }

        void a() {
            if (!this.f98813d.isDisposed() && getAndIncrement() == 0) {
                io.reactivex.i[] iVarArr = this.f98811b;
                while (!this.f98813d.isDisposed()) {
                    int i10 = this.f98812c;
                    this.f98812c = i10 + 1;
                    if (i10 == iVarArr.length) {
                        this.f98810a.onComplete();
                        return;
                    } else {
                        iVarArr[i10].subscribe(this);
                        if (decrementAndGet() == 0) {
                            return;
                        }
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
            this.f98810a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f98813d;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }
    }

    public e(io.reactivex.i[] iVarArr) {
        this.f98808a = iVarArr;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar, this.f98808a);
        fVar.onSubscribe(aVar.f98813d);
        aVar.a();
    }
}