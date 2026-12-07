package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SingleAmb.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final io.reactivex.q0<? extends T>[] f102770a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Iterable<? extends io.reactivex.q0<? extends T>> f102771b;

    /* JADX INFO: renamed from: io.reactivex.internal.operators.single.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SingleAmb.java */
    static final class C1130a<T> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.disposables.b f102772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicBoolean f102774c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102775d;

        C1130a(io.reactivex.n0<? super T> n0Var, io.reactivex.disposables.b bVar, AtomicBoolean atomicBoolean) {
            this.f102773b = n0Var;
            this.f102772a = bVar;
            this.f102774c = atomicBoolean;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            if (!this.f102774c.compareAndSet(false, true)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102772a.b(this.f102775d);
            this.f102772a.dispose();
            this.f102773b.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102775d = cVar;
            this.f102772a.c(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            if (this.f102774c.compareAndSet(false, true)) {
                this.f102772a.b(this.f102775d);
                this.f102772a.dispose();
                this.f102773b.onSuccess(t10);
            }
        }
    }

    public a(io.reactivex.q0<? extends T>[] q0VarArr, Iterable<? extends io.reactivex.q0<? extends T>> iterable) {
        this.f102770a = q0VarArr;
        this.f102771b = iterable;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        int length;
        io.reactivex.q0<? extends T>[] q0VarArr = this.f102770a;
        if (q0VarArr == null) {
            q0VarArr = new io.reactivex.q0[8];
            try {
                length = 0;
                for (io.reactivex.q0<? extends T> q0Var : this.f102771b) {
                    if (q0Var == null) {
                        io.reactivex.internal.disposables.e.l(new NullPointerException("One of the sources is null"), n0Var);
                        return;
                    }
                    if (length == q0VarArr.length) {
                        io.reactivex.q0<? extends T>[] q0VarArr2 = new io.reactivex.q0[(length >> 2) + length];
                        System.arraycopy(q0VarArr, 0, q0VarArr2, 0, length);
                        q0VarArr = q0VarArr2;
                    }
                    int i10 = length + 1;
                    q0VarArr[length] = q0Var;
                    length = i10;
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.internal.disposables.e.l(th, n0Var);
                return;
            }
        } else {
            length = q0VarArr.length;
        }
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        n0Var.onSubscribe(bVar);
        for (int i11 = 0; i11 < length; i11++) {
            io.reactivex.q0<? extends T> q0Var2 = q0VarArr[i11];
            if (bVar.isDisposed()) {
                return;
            }
            if (q0Var2 == null) {
                bVar.dispose();
                NullPointerException nullPointerException = new NullPointerException("One of the sources is null");
                if (atomicBoolean.compareAndSet(false, true)) {
                    n0Var.onError(nullPointerException);
                    return;
                } else {
                    io.reactivex.plugins.a.Y(nullPointerException);
                    return;
                }
            }
            q0Var2.subscribe(new C1130a(n0Var, bVar, atomicBoolean));
        }
    }
}