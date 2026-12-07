package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservablePublishAlt.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h2<T> extends io.reactivex.observables.a<T> implements rb.g<T>, io.reactivex.internal.disposables.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<b<T>> f101585b = new AtomicReference<>();

    /* JADX INFO: compiled from: ObservablePublishAlt.java */
    static final class a<T> extends AtomicReference<b<T>> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f101586b = 7463222674719692880L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101587a;

        a(io.reactivex.i0<? super T> i0Var, b<T> bVar) {
            this.f101587a = i0Var;
            lazySet(bVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            b<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.b(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == null;
        }
    }

    /* JADX INFO: compiled from: ObservablePublishAlt.java */
    static final class b<T> extends AtomicReference<a<T>[]> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f101588e = -3251430252873581268L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final a[] f101589f = new a[0];

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        static final a[] f101590g = new a[0];

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<b<T>> f101592b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f101594d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicBoolean f101591a = new AtomicBoolean();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101593c = new AtomicReference<>();

        b(AtomicReference<b<T>> atomicReference) {
            this.f101592b = atomicReference;
            lazySet(f101589f);
        }

        public boolean a(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
                if (aVarArr == f101590g) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!compareAndSet(aVarArr, aVarArr2));
            return true;
        }

        public void b(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = get();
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
                aVarArr2 = f101589f;
                if (length != 1) {
                    aVarArr2 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr2, 0, i10);
                    System.arraycopy(aVarArr, i10 + 1, aVarArr2, i10, (length - i10) - 1);
                }
            } while (!compareAndSet(aVarArr, aVarArr2));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            getAndSet(f101590g);
            androidx.compose.animation.core.a2.a(this.f101592b, this, null);
            io.reactivex.internal.disposables.d.a(this.f101593c);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == f101590g;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101593c.lazySet(io.reactivex.internal.disposables.d.DISPOSED);
            for (a<T> aVar : getAndSet(f101590g)) {
                aVar.f101587a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101594d = th;
            this.f101593c.lazySet(io.reactivex.internal.disposables.d.DISPOSED);
            for (a<T> aVar : getAndSet(f101590g)) {
                aVar.f101587a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            for (a<T> aVar : get()) {
                aVar.f101587a.onNext(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101593c, cVar);
        }
    }

    public h2(io.reactivex.g0<T> g0Var) {
        this.f101584a = g0Var;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        b<T> bVar;
        while (true) {
            bVar = this.f101585b.get();
            if (bVar != null) {
                break;
            }
            b<T> bVar2 = new b<>(this.f101585b);
            if (androidx.compose.animation.core.a2.a(this.f101585b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        a<T> aVar = new a<>(i0Var, bVar);
        i0Var.onSubscribe(aVar);
        if (bVar.a(aVar)) {
            if (aVar.isDisposed()) {
                bVar.b(aVar);
            }
        } else {
            Throwable th = bVar.f101594d;
            if (th != null) {
                i0Var.onError(th);
            } else {
                i0Var.onComplete();
            }
        }
    }

    @Override // io.reactivex.internal.disposables.g
    public void c(io.reactivex.disposables.c cVar) {
        androidx.compose.animation.core.a2.a(this.f101585b, (b) cVar, null);
    }

    @Override // io.reactivex.observables.a
    public void l8(qb.g<? super io.reactivex.disposables.c> gVar) {
        b<T> bVar;
        while (true) {
            bVar = this.f101585b.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.f101585b);
            if (androidx.compose.animation.core.a2.a(this.f101585b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z10 = false;
        if (!bVar.f101591a.get() && bVar.f101591a.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            gVar.accept(bVar);
            if (z10) {
                this.f101584a.b(bVar);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // rb.g
    public io.reactivex.g0<T> source() {
        return this.f101584a;
    }
}