package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatten.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h0<T, R> extends io.reactivex.internal.operators.maybe.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f100749b;

    /* JADX INFO: compiled from: MaybeFlatten.java */
    static final class a<T, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100750d = 4375739915521278546L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f100751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.y<? extends R>> f100752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100753c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeFlatten.java */
        final class C1093a implements io.reactivex.v<R> {
            C1093a() {
            }

            @Override // io.reactivex.v
            public void onComplete() {
                a.this.f100751a.onComplete();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                a.this.f100751a.onError(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(a.this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                a.this.f100751a.onSuccess(r10);
            }
        }

        a(io.reactivex.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar) {
            this.f100751a = vVar;
            this.f100752b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            this.f100753c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100751a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100751a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100753c, cVar)) {
                this.f100753c = cVar;
                this.f100751a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                io.reactivex.y<? extends R> yVarApply = this.f100752b.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                io.reactivex.y<? extends R> yVar = yVarApply;
                if (isDisposed()) {
                    return;
                }
                yVar.subscribe(new C1093a());
            } catch (Exception e10) {
                io.reactivex.exceptions.a.b(e10);
                this.f100751a.onError(e10);
            }
        }
    }

    public h0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends io.reactivex.y<? extends R>> oVar) {
        super(yVar);
        this.f100749b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100749b));
    }
}