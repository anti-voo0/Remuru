package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.k0;
import io.reactivex.n0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends k0<T> implements n0<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final a[] f103669e = new a[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final a[] f103670f = new a[0];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    T f103673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Throwable f103674d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicBoolean f103672b = new AtomicBoolean();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103671a = new AtomicReference<>(f103669e);

    /* JADX INFO: compiled from: SingleSubject.java */
    static final class a<T> extends AtomicReference<h<T>> implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f103675b = -7650903191002190468L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final n0<? super T> f103676a;

        a(n0<? super T> n0Var, h<T> hVar) {
            this.f103676a = n0Var;
            lazySet(hVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            h<T> andSet = getAndSet(null);
            if (andSet != null) {
                andSet.l(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == null;
        }
    }

    h() {
    }

    @pb.f
    @pb.d
    public static <T> h<T> e() {
        return new h<>();
    }

    boolean d(@pb.f a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103671a.get();
            if (aVarArr == f103670f) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103671a, aVarArr, aVarArr2));
        return true;
    }

    @pb.g
    public Throwable f() {
        if (this.f103671a.get() == f103670f) {
            return this.f103674d;
        }
        return null;
    }

    @pb.g
    public T g() {
        if (this.f103671a.get() == f103670f) {
            return this.f103673c;
        }
        return null;
    }

    public boolean h() {
        return this.f103671a.get().length != 0;
    }

    public boolean i() {
        return this.f103671a.get() == f103670f && this.f103674d != null;
    }

    public boolean j() {
        return this.f103671a.get() == f103670f && this.f103673c != null;
    }

    int k() {
        return this.f103671a.get().length;
    }

    void l(@pb.f a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103671a.get();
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
                aVarArr2 = f103669e;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103671a, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.n0
    public void onError(@pb.f Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (!this.f103672b.compareAndSet(false, true)) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103674d = th;
        for (a<T> aVar : this.f103671a.getAndSet(f103670f)) {
            aVar.f103676a.onError(th);
        }
    }

    @Override // io.reactivex.n0
    public void onSubscribe(@pb.f io.reactivex.disposables.c cVar) {
        if (this.f103671a.get() == f103670f) {
            cVar.dispose();
        }
    }

    @Override // io.reactivex.n0
    public void onSuccess(@pb.f T t10) {
        io.reactivex.internal.functions.b.g(t10, "onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103672b.compareAndSet(false, true)) {
            this.f103673c = t10;
            for (a<T> aVar : this.f103671a.getAndSet(f103670f)) {
                aVar.f103676a.onSuccess(t10);
            }
        }
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(@pb.f n0<? super T> n0Var) {
        a<T> aVar = new a<>(n0Var, this);
        n0Var.onSubscribe(aVar);
        if (d(aVar)) {
            if (aVar.isDisposed()) {
                l(aVar);
            }
        } else {
            Throwable th = this.f103674d;
            if (th != null) {
                n0Var.onError(th);
            } else {
                n0Var.onSuccess(this.f103673c);
            }
        }
    }
}