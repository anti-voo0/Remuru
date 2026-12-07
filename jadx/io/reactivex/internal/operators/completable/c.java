package io.reactivex.internal.operators.completable;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: CompletableCache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c extends io.reactivex.c implements io.reactivex.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final a[] f98777e = new a[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a[] f98778f = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.i f98779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<a[]> f98780b = new AtomicReference<>(f98777e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicBoolean f98781c = new AtomicBoolean();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Throwable f98782d;

    /* JADX INFO: compiled from: CompletableCache.java */
    final class a extends AtomicBoolean implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f98783c = 8943152917179642732L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f98784a;

        a(io.reactivex.f fVar) {
            this.f98784a = fVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (compareAndSet(false, true)) {
                c.this.e(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get();
        }
    }

    public c(io.reactivex.i iVar) {
        this.f98779a = iVar;
    }

    boolean d(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f98780b.get();
            if (aVarArr == f98778f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f98780b, aVarArr, aVarArr2));
        return true;
    }

    void e(a aVar) {
        a[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f98780b.get();
            int length = aVarArr.length;
            if (length == 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    i10 = -1;
                    break;
                } else if (aVarArr[i10] == aVar) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 < 0) {
                return;
            }
            if (length == 1) {
                aVarArr2 = f98777e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f98780b, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.f
    public void onComplete() {
        for (a aVar : this.f98780b.getAndSet(f98778f)) {
            if (!aVar.get()) {
                aVar.f98784a.onComplete();
            }
        }
    }

    @Override // io.reactivex.f
    public void onError(Throwable th) {
        this.f98782d = th;
        for (a aVar : this.f98780b.getAndSet(f98778f)) {
            if (!aVar.get()) {
                aVar.f98784a.onError(th);
            }
        }
    }

    @Override // io.reactivex.f
    public void onSubscribe(io.reactivex.disposables.c cVar) {
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar);
        fVar.onSubscribe(aVar);
        if (d(aVar)) {
            if (aVar.get()) {
                e(aVar);
            }
            if (this.f98781c.compareAndSet(false, true)) {
                this.f98779a.subscribe(this);
                return;
            }
            return;
        }
        Throwable th = this.f98782d;
        if (th != null) {
            fVar.onError(th);
        } else {
            fVar.onComplete();
        }
    }
}