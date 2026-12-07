package io.reactivex.internal.operators.completable;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CompletableAmb.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.reactivex.i[] f98747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterable<? extends io.reactivex.i> f98748b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.completable.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CompletableAmb.java */
    static final class C1065a implements io.reactivex.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f98749a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.b f98750b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.f f98751c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f98752d;

        C1065a(AtomicBoolean atomicBoolean, io.reactivex.disposables.b bVar, io.reactivex.f fVar) {
            this.f98749a = atomicBoolean;
            this.f98750b = bVar;
            this.f98751c = fVar;
        }

        @Override // io.reactivex.f
        public void onComplete() {
            if (this.f98749a.compareAndSet(false, true)) {
                this.f98750b.b(this.f98752d);
                this.f98750b.dispose();
                this.f98751c.onComplete();
            }
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            if (!this.f98749a.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f98750b.b(this.f98752d);
            this.f98750b.dispose();
            this.f98751c.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f98752d = cVar;
            this.f98750b.c(cVar);
        }
    }

    public a(io.reactivex.i[] iVarArr, Iterable<? extends io.reactivex.i> iterable) {
        this.f98747a = iVarArr;
        this.f98748b = iterable;
    }

    @Override // io.reactivex.c
    public void subscribeActual(io.reactivex.f fVar) {
        int length;
        io.reactivex.i[] iVarArr = this.f98747a;
        if (iVarArr == null) {
            iVarArr = new io.reactivex.i[8];
            try {
                length = 0;
                for (io.reactivex.i iVar : this.f98748b) {
                    if (iVar == null) {
                        io.reactivex.internal.disposables.e.g(new NullPointerException("One of the sources is null"), fVar);
                        return;
                    }
                    if (length == iVarArr.length) {
                        io.reactivex.i[] iVarArr2 = new io.reactivex.i[(length >> 2) + length];
                        System.arraycopy(iVarArr, 0, iVarArr2, 0, length);
                        iVarArr = iVarArr2;
                    }
                    int i10 = length + 1;
                    iVarArr[length] = iVar;
                    length = i10;
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.disposables.e.g(th, fVar);
                return;
            }
        } else {
            length = iVarArr.length;
        }
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        fVar.onSubscribe(bVar);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        for (int i11 = 0; i11 < length; i11++) {
            io.reactivex.i iVar2 = iVarArr[i11];
            if (bVar.isDisposed()) {
                return;
            }
            if (iVar2 == null) {
                Throwable nullPointerException = new NullPointerException("One of the sources is null");
                if (!atomicBoolean.compareAndSet(false, true)) {
                    io.reactivex.plugins.a.Y(nullPointerException);
                    return;
                } else {
                    bVar.dispose();
                    fVar.onError(nullPointerException);
                    return;
                }
            }
            iVar2.subscribe(new C1065a(atomicBoolean, bVar, fVar));
        }
        if (length == 0) {
            fVar.onComplete();
        }
    }
}