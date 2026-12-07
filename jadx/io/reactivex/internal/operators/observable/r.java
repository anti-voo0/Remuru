package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableCache.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r<T> extends io.reactivex.internal.operators.observable.a<T, T> implements io.reactivex.i0<T> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final a[] f102106k = new a[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final a[] f102107l = new a[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicBoolean f102108b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f102109c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final AtomicReference<a<T>[]> f102110d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    volatile long f102111e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b<T> f102112f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    b<T> f102113g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f102114h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Throwable f102115i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile boolean f102116j;

    /* JADX INFO: compiled from: ObservableCache.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final long f102117g = 6770240836423125754L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102118a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final r<T> f102119b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        b<T> f102120c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f102121d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f102122e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f102123f;

        a(io.reactivex.i0<? super T> i0Var, r<T> rVar) {
            this.f102118a = i0Var;
            this.f102119b = rVar;
            this.f102120c = rVar.f102112f;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102123f) {
                return;
            }
            this.f102123f = true;
            this.f102119b.l8(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102123f;
        }
    }

    /* JADX INFO: compiled from: ObservableCache.java */
    static final class b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T[] f102124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile b<T> f102125b;

        b(int i10) {
            this.f102124a = (T[]) new Object[i10];
        }
    }

    public r(io.reactivex.b0<T> b0Var, int i10) {
        super(b0Var);
        this.f102109c = i10;
        this.f102108b = new AtomicBoolean();
        b<T> bVar = new b<>(i10);
        this.f102112f = bVar;
        this.f102113g = bVar;
        this.f102110d = new AtomicReference<>(f102106k);
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        a<T> aVar = new a<>(i0Var, this);
        i0Var.onSubscribe(aVar);
        h8(aVar);
        if (this.f102108b.get() || !this.f102108b.compareAndSet(false, true)) {
            m8(aVar);
        } else {
            this.f101221a.b(this);
        }
    }

    void h8(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f102110d.get();
            if (aVarArr == f102107l) {
                return;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!androidx.compose.animation.core.a2.a(this.f102110d, aVarArr, aVarArr2));
    }

    long i8() {
        return this.f102111e;
    }

    boolean j8() {
        return this.f102110d.get().length != 0;
    }

    boolean k8() {
        return this.f102108b.get();
    }

    void l8(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f102110d.get();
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
                aVarArr2 = f102106k;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!androidx.compose.animation.core.a2.a(this.f102110d, aVarArr, aVarArr2));
    }

    void m8(a<T> aVar) {
        if (aVar.getAndIncrement() != 0) {
            return;
        }
        long j10 = aVar.f102122e;
        int i10 = aVar.f102121d;
        b<T> bVar = aVar.f102120c;
        io.reactivex.i0<? super T> i0Var = aVar.f102118a;
        int i11 = this.f102109c;
        int iAddAndGet = 1;
        while (!aVar.f102123f) {
            boolean z10 = this.f102116j;
            boolean z11 = this.f102111e == j10;
            if (z10 && z11) {
                aVar.f102120c = null;
                Throwable th = this.f102115i;
                if (th != null) {
                    i0Var.onError(th);
                    return;
                } else {
                    i0Var.onComplete();
                    return;
                }
            }
            if (z11) {
                aVar.f102122e = j10;
                aVar.f102121d = i10;
                aVar.f102120c = bVar;
                iAddAndGet = aVar.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            } else {
                if (i10 == i11) {
                    bVar = bVar.f102125b;
                    i10 = 0;
                }
                i0Var.onNext(bVar.f102124a[i10]);
                i10++;
                j10++;
            }
        }
        aVar.f102120c = null;
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        this.f102116j = true;
        for (a<T> aVar : this.f102110d.getAndSet(f102107l)) {
            m8(aVar);
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        this.f102115i = th;
        this.f102116j = true;
        for (a<T> aVar : this.f102110d.getAndSet(f102107l)) {
            m8(aVar);
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        int i10 = this.f102114h;
        if (i10 == this.f102109c) {
            b<T> bVar = new b<>(i10);
            bVar.f102124a[0] = t10;
            this.f102114h = 1;
            this.f102113g.f102125b = bVar;
            this.f102113g = bVar;
        } else {
            this.f102113g.f102124a[i10] = t10;
            this.f102114h = i10 + 1;
        }
        this.f102111e++;
        for (a<T> aVar : this.f102110d.get()) {
            m8(aVar);
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
    }
}