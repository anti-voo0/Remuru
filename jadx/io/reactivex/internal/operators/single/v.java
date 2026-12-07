package io.reactivex.internal.operators.single;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: SingleEquals.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v<T> extends io.reactivex.k0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f102978b;

    /* JADX INFO: compiled from: SingleEquals.java */
    static class a<T> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f102979a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.disposables.b f102980b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Object[] f102981c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f102982d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicInteger f102983e;

        a(int i10, io.reactivex.disposables.b bVar, Object[] objArr, io.reactivex.n0<? super Boolean> n0Var, AtomicInteger atomicInteger) {
            this.f102979a = i10;
            this.f102980b = bVar;
            this.f102981c = objArr;
            this.f102982d = n0Var;
            this.f102983e = atomicInteger;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            int i10;
            do {
                i10 = this.f102983e.get();
                if (i10 >= 2) {
                    io.reactivex.plugins.a.Y(th);
                    return;
                }
            } while (!this.f102983e.compareAndSet(i10, 2));
            this.f102980b.dispose();
            this.f102982d.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102980b.c(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102981c[this.f102979a] = t10;
            if (this.f102983e.incrementAndGet() == 2) {
                io.reactivex.n0<? super Boolean> n0Var = this.f102982d;
                Object[] objArr = this.f102981c;
                n0Var.onSuccess(Boolean.valueOf(io.reactivex.internal.functions.b.c(objArr[0], objArr[1])));
            }
        }
    }

    public v(io.reactivex.q0<? extends T> q0Var, io.reactivex.q0<? extends T> q0Var2) {
        this.f102977a = q0Var;
        this.f102978b = q0Var2;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        io.reactivex.disposables.b bVar = new io.reactivex.disposables.b();
        n0Var.onSubscribe(bVar);
        this.f102977a.subscribe(new a(0, bVar, objArr, n0Var, atomicInteger));
        this.f102978b.subscribe(new a(1, bVar, objArr, n0Var, atomicInteger));
    }
}