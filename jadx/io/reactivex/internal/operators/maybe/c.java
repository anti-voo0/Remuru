package io.reactivex.internal.operators.maybe;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeCache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends io.reactivex.s<T> implements io.reactivex.v<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final a[] f100631e = new a[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a[] f100632f = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<io.reactivex.y<T>> f100633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<a<T>[]> f100634b = new AtomicReference<>(f100631e);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f100635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Throwable f100636d;

    /* JADX INFO: compiled from: MaybeCache.java */
    static final class a<T> extends AtomicReference<c<T>> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100637b = -5791853038359966195L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100638a;

        a(io.reactivex.v<? super T> vVar, c<T> cVar) {
            super(cVar);
            this.f100638a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            c<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.d(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == null;
        }
    }

    public c(io.reactivex.y<T> yVar) {
        this.f100633a = new AtomicReference<>(yVar);
    }

    boolean b(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f100634b.get();
            if (aVarArr == f100632f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f100634b, aVarArr, aVarArr2));
        return true;
    }

    void d(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f100634b.get();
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
                aVarArr2 = f100631e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f100634b, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.v
    public void onComplete() {
        for (a<T> aVar : this.f100634b.getAndSet(f100632f)) {
            if (!aVar.isDisposed()) {
                aVar.f100638a.onComplete();
            }
        }
    }

    @Override // io.reactivex.v
    public void onError(Throwable th) {
        this.f100636d = th;
        for (a<T> aVar : this.f100634b.getAndSet(f100632f)) {
            if (!aVar.isDisposed()) {
                aVar.f100638a.onError(th);
            }
        }
    }

    @Override // io.reactivex.v
    public void onSubscribe(io.reactivex.disposables.c cVar) {
    }

    @Override // io.reactivex.v
    public void onSuccess(T t10) {
        this.f100635c = t10;
        for (a<T> aVar : this.f100634b.getAndSet(f100632f)) {
            if (!aVar.isDisposed()) {
                aVar.f100638a.onSuccess(t10);
            }
        }
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        a<T> aVar = new a<>(vVar, this);
        vVar.onSubscribe(aVar);
        if (b(aVar)) {
            if (aVar.isDisposed()) {
                d(aVar);
                return;
            }
            io.reactivex.y<T> andSet = this.f100633a.getAndSet(null);
            if (andSet != null) {
                andSet.subscribe(this);
                return;
            }
            return;
        }
        if (aVar.isDisposed()) {
            return;
        }
        Throwable th = this.f100636d;
        if (th != null) {
            vVar.onError(th);
            return;
        }
        T t10 = this.f100635c;
        if (t10 != null) {
            vVar.onSuccess(t10);
        } else {
            vVar.onComplete();
        }
    }
}