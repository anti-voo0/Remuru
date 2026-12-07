package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeEqualSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v<T> extends io.reactivex.k0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<? extends T> f100917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<? extends T> f100918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<? super T, ? super T> f100919c;

    /* JADX INFO: compiled from: MaybeEqualSingle.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super Boolean> f100920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f100921b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b<T> f100922c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.d<? super T, ? super T> f100923d;

        a(io.reactivex.n0<? super Boolean> n0Var, qb.d<? super T, ? super T> dVar) {
            super(2);
            this.f100920a = n0Var;
            this.f100923d = dVar;
            this.f100921b = new b<>(this);
            this.f100922c = new b<>(this);
        }

        void a() {
            if (decrementAndGet() == 0) {
                Object obj = this.f100921b.f100926b;
                Object obj2 = this.f100922c.f100926b;
                if (obj == null || obj2 == null) {
                    this.f100920a.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
                    return;
                }
                try {
                    this.f100920a.onSuccess(Boolean.valueOf(this.f100923d.a(obj, obj2)));
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f100920a.onError(th);
                }
            }
        }

        void b(b<T> bVar, Throwable th) {
            if (getAndSet(0) <= 0) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            b<T> bVar2 = this.f100921b;
            if (bVar == bVar2) {
                b<T> bVar3 = this.f100922c;
                bVar3.getClass();
                io.reactivex.internal.disposables.d.a(bVar3);
            } else {
                bVar2.getClass();
                io.reactivex.internal.disposables.d.a(bVar2);
            }
            this.f100920a.onError(th);
        }

        void c(io.reactivex.y<? extends T> yVar, io.reactivex.y<? extends T> yVar2) {
            yVar.subscribe(this.f100921b);
            yVar2.subscribe(this.f100922c);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            b<T> bVar = this.f100921b;
            bVar.getClass();
            io.reactivex.internal.disposables.d.a(bVar);
            b<T> bVar2 = this.f100922c;
            bVar2.getClass();
            io.reactivex.internal.disposables.d.a(bVar2);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f100921b.get());
        }
    }

    /* JADX INFO: compiled from: MaybeEqualSingle.java */
    static final class b<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100924c = -3031974433025990931L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<T> f100925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f100926b;

        b(a<T> aVar) {
            this.f100925a = aVar;
        }

        public void a() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100925a.a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100925a.b(this, th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100926b = t10;
            this.f100925a.a();
        }
    }

    public v(io.reactivex.y<? extends T> yVar, io.reactivex.y<? extends T> yVar2, qb.d<? super T, ? super T> dVar) {
        this.f100917a = yVar;
        this.f100918b = yVar2;
        this.f100919c = dVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        a aVar = new a(n0Var, this.f100919c);
        n0Var.onSubscribe(aVar);
        aVar.c(this.f100917a, this.f100918b);
    }
}