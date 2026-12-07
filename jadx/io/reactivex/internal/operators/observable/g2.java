package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservablePublish.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g2<T> extends io.reactivex.observables.a<T> implements rb.g<T>, i2<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<b<T>> f101526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.g0<T> f101527c;

    /* JADX INFO: compiled from: ObservablePublish.java */
    static final class a<T> extends AtomicReference<Object> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f101528b = -1100270633763673112L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101529a;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101529a = i0Var;
        }

        void a(b<T> bVar) {
            if (compareAndSet(null, bVar)) {
                return;
            }
            bVar.b(this);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((b) andSet).b(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == this;
        }
    }

    /* JADX INFO: compiled from: ObservablePublish.java */
    static final class b<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static final a[] f101530e = new a[0];

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        static final a[] f101531f = new a[0];

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<b<T>> f101532a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101535d = new AtomicReference<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<a<T>[]> f101533b = new AtomicReference<>(f101530e);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicBoolean f101534c = new AtomicBoolean();

        b(AtomicReference<b<T>> atomicReference) {
            this.f101532a = atomicReference;
        }

        boolean a(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f101533b.get();
                if (aVarArr == f101531f) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!androidx.compose.animation.core.a2.a(this.f101533b, aVarArr, aVarArr2));
            return true;
        }

        void b(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.f101533b.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        i10 = -1;
                        break;
                    } else if (aVarArr[i10].equals(aVar)) {
                        break;
                    } else {
                        i10++;
                    }
                }
                if (i10 < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = f101530e;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                    System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!androidx.compose.animation.core.a2.a(this.f101533b, aVarArr, aVarArr2));
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            AtomicReference<a<T>[]> atomicReference = this.f101533b;
            a<T>[] aVarArr = f101531f;
            if (atomicReference.getAndSet(aVarArr) != aVarArr) {
                androidx.compose.animation.core.a2.a(this.f101532a, this, null);
                io.reactivex.internal.disposables.d.a(this.f101535d);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101533b.get() == f101531f;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            androidx.compose.animation.core.a2.a(this.f101532a, this, null);
            for (a<T> aVar : this.f101533b.getAndSet(f101531f)) {
                aVar.f101529a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            androidx.compose.animation.core.a2.a(this.f101532a, this, null);
            a<T>[] andSet = this.f101533b.getAndSet(f101531f);
            if (andSet.length == 0) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            for (a<T> aVar : andSet) {
                aVar.f101529a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            for (a<T> aVar : this.f101533b.get()) {
                aVar.f101529a.onNext(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101535d, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservablePublish.java */
    static final class c<T> implements io.reactivex.g0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicReference<b<T>> f101536a;

        c(AtomicReference<b<T>> atomicReference) {
            this.f101536a = atomicReference;
        }

        @Override // io.reactivex.g0
        public void b(io.reactivex.i0<? super T> i0Var) {
            a aVar = new a(i0Var);
            i0Var.onSubscribe(aVar);
            while (true) {
                b<T> bVar = this.f101536a.get();
                if (bVar == null || bVar.isDisposed()) {
                    b<T> bVar2 = new b<>(this.f101536a);
                    if (androidx.compose.animation.core.a2.a(this.f101536a, bVar, bVar2)) {
                        bVar = bVar2;
                    } else {
                        continue;
                    }
                }
                if (bVar.a(aVar)) {
                    aVar.a(bVar);
                    return;
                }
            }
        }
    }

    private g2(io.reactivex.g0<T> g0Var, io.reactivex.g0<T> g0Var2, AtomicReference<b<T>> atomicReference) {
        this.f101527c = g0Var;
        this.f101525a = g0Var2;
        this.f101526b = atomicReference;
    }

    public static <T> io.reactivex.observables.a<T> t8(io.reactivex.g0<T> g0Var) {
        AtomicReference atomicReference = new AtomicReference();
        return io.reactivex.plugins.a.U(new g2(new c(atomicReference), g0Var, atomicReference));
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101527c.b(i0Var);
    }

    @Override // io.reactivex.internal.operators.observable.i2
    public io.reactivex.g0<T> a() {
        return this.f101525a;
    }

    @Override // io.reactivex.observables.a
    public void l8(qb.g<? super io.reactivex.disposables.c> gVar) {
        b<T> bVar;
        while (true) {
            bVar = this.f101526b.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.f101526b);
            if (androidx.compose.animation.core.a2.a(this.f101526b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z10 = false;
        if (!bVar.f101534c.get() && bVar.f101534c.compareAndSet(false, true)) {
            z10 = true;
        }
        try {
            gVar.accept(bVar);
            if (z10) {
                this.f101525a.b(bVar);
            }
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            throw io.reactivex.internal.util.k.f(th);
        }
    }

    @Override // rb.g
    public io.reactivex.g0<T> source() {
        return this.f101525a;
    }
}