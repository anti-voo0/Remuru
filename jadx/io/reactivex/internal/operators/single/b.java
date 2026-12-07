package io.reactivex.internal.operators.single;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleCache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b<T> extends io.reactivex.k0<T> implements io.reactivex.n0<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a[] f102785f = new a[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final a[] f102786g = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicInteger f102788b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final AtomicReference<a<T>[]> f102789c = new AtomicReference<>(f102785f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    T f102790d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Throwable f102791e;

    /* JADX INFO: compiled from: SingleCache.java */
    static final class a<T> extends AtomicBoolean implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102792c = 7514387411091976596L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102793a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f102794b;

        a(io.reactivex.n0<? super T> n0Var, b<T> bVar) {
            this.f102793a = n0Var;
            this.f102794b = bVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f102794b.e(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get();
        }
    }

    public b(io.reactivex.q0<? extends T> q0Var) {
        this.f102787a = q0Var;
    }

    boolean d(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f102789c.get();
            if (aVarArr == f102786g) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f102789c, aVarArr, aVarArr2));
        return true;
    }

    void e(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f102789c.get();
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
                aVarArr2 = f102785f;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f102789c, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.n0
    public void onError(Throwable th) {
        this.f102791e = th;
        for (a<T> aVar : this.f102789c.getAndSet(f102786g)) {
            if (!aVar.get()) {
                aVar.f102793a.onError(th);
            }
        }
    }

    @Override // io.reactivex.n0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
    }

    @Override // io.reactivex.n0
    public void onSuccess(T t10) {
        this.f102790d = t10;
        for (a<T> aVar : this.f102789c.getAndSet(f102786g)) {
            if (!aVar.get()) {
                aVar.f102793a.onSuccess(t10);
            }
        }
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        a<T> aVar = new a<>(n0Var, this);
        n0Var.onSubscribe(aVar);
        if (d(aVar)) {
            if (aVar.get()) {
                e(aVar);
            }
            if (this.f102788b.getAndIncrement() == 0) {
                this.f102787a.subscribe(this);
                return;
            }
            return;
        }
        Throwable th = this.f102791e;
        if (th != null) {
            n0Var.onError(th);
        } else {
            n0Var.onSuccess(this.f102790d);
        }
    }
}