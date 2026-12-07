package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeFilterSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f100956a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f100957b;

    /* JADX INFO: compiled from: MaybeFilterSingle.java */
    static final class a<T> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f100959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100960c;

        a(io.reactivex.v<? super T> vVar, qb.r<? super T> rVar) {
            this.f100958a = vVar;
            this.f100959b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.disposables.c cVar = this.f100960c;
            this.f100960c = io.reactivex.internal.disposables.d.DISPOSED;
            cVar.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100960c.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f100958a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100960c, cVar)) {
                this.f100960c = cVar;
                this.f100958a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                if (this.f100959b.test(t10)) {
                    this.f100958a.onSuccess(t10);
                } else {
                    this.f100958a.onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100958a.onError(th);
            }
        }
    }

    public z(io.reactivex.q0<T> q0Var, qb.r<? super T> rVar) {
        this.f100956a = q0Var;
        this.f100957b = rVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100956a.subscribe(new a(vVar, this.f100957b));
    }
}