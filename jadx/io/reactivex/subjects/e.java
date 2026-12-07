package io.reactivex.subjects;

import androidx.compose.animation.core.a2;
import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: PublishSubject.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T> extends i<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final a[] f103623c = new a[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final a[] f103624d = new a[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final AtomicReference<a<T>[]> f103625a = new AtomicReference<>(f103624d);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Throwable f103626b;

    /* JADX INFO: compiled from: PublishSubject.java */
    static final class a<T> extends AtomicBoolean implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103627c = 3562861878281475070L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super T> f103628a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e<T> f103629b;

        a(i0<? super T> i0Var, e<T> eVar) {
            this.f103628a = i0Var;
            this.f103629b = eVar;
        }

        public void a() {
            if (get()) {
                return;
            }
            this.f103628a.onComplete();
        }

        public void b(Throwable th) {
            if (get()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f103628a.onError(th);
            }
        }

        public void c(T t10) {
            if (get()) {
                return;
            }
            this.f103628a.onNext(t10);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f103629b.o8(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get();
        }
    }

    e() {
    }

    @pb.f
    @pb.d
    public static <T> e<T> n8() {
        return new e<>();
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super T> i0Var) {
        a<T> aVar = new a<>(i0Var, this);
        i0Var.onSubscribe(aVar);
        if (m8(aVar)) {
            if (aVar.get()) {
                o8(aVar);
            }
        } else {
            Throwable th = this.f103626b;
            if (th != null) {
                i0Var.onError(th);
            } else {
                i0Var.onComplete();
            }
        }
    }

    @Override // io.reactivex.subjects.i
    @pb.g
    public Throwable h8() {
        if (this.f103625a.get() == f103623c) {
            return this.f103626b;
        }
        return null;
    }

    @Override // io.reactivex.subjects.i
    public boolean i8() {
        return this.f103625a.get() == f103623c && this.f103626b == null;
    }

    @Override // io.reactivex.subjects.i
    public boolean j8() {
        return this.f103625a.get().length != 0;
    }

    @Override // io.reactivex.subjects.i
    public boolean k8() {
        return this.f103625a.get() == f103623c && this.f103626b != null;
    }

    boolean m8(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103625a.get();
            if (aVarArr == f103623c) {
                return false;
            }
            int length = aVarArr.length;
            aVarArr2 = new a[length + 1];
            System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
            aVarArr2[length] = aVar;
        } while (!a2.a(this.f103625a, aVarArr, aVarArr2));
        return true;
    }

    void o8(a<T> aVar) {
        a<T>[] aVarArr;
        a[] aVarArr2;
        do {
            aVarArr = this.f103625a.get();
            if (aVarArr == f103623c || aVarArr == f103624d) {
                return;
            }
            int length = aVarArr.length;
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
                aVarArr2 = f103624d;
            } else {
                a[] aVarArr3 = new a[length - 1];
                System.arraycopy(aVarArr, 0, aVarArr3, 0, i10);
                System.arraycopy(aVarArr, i10 + 1, aVarArr3, i10, (length - i10) - 1);
                aVarArr2 = aVarArr3;
            }
        } while (!a2.a(this.f103625a, aVarArr, aVarArr2));
    }

    @Override // io.reactivex.i0
    public void onComplete() {
        a<T>[] aVarArr = this.f103625a.get();
        a<T>[] aVarArr2 = f103623c;
        if (aVarArr == aVarArr2) {
            return;
        }
        for (a<T> aVar : this.f103625a.getAndSet(aVarArr2)) {
            aVar.a();
        }
    }

    @Override // io.reactivex.i0
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        a<T>[] aVarArr = this.f103625a.get();
        a<T>[] aVarArr2 = f103623c;
        if (aVarArr == aVarArr2) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103626b = th;
        for (a<T> aVar : this.f103625a.getAndSet(aVarArr2)) {
            aVar.b(th);
        }
    }

    @Override // io.reactivex.i0
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        for (a<T> aVar : this.f103625a.get()) {
            aVar.c(t10);
        }
    }

    @Override // io.reactivex.i0
    public void onSubscribe(io.reactivex.disposables.c cVar) {
        if (this.f103625a.get() == f103623c) {
            cVar.dispose();
        }
    }
}