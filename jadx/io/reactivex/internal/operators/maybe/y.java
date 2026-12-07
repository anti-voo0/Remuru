package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeFilter.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f100951b;

    /* JADX INFO: compiled from: MaybeFilter.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f100953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100954c;

        a(io.reactivex.v<? super T> vVar, qb.r<? super T> rVar) {
            this.f100952a = vVar;
            this.f100953b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.disposables.c cVar = this.f100954c;
            this.f100954c = io.reactivex.internal.disposables.d.DISPOSED;
            cVar.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100954c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100952a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100952a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100954c, cVar)) {
                this.f100954c = cVar;
                this.f100952a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                if (this.f100953b.test(t10)) {
                    this.f100952a.onSuccess(t10);
                } else {
                    this.f100952a.onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100952a.onError(th);
            }
        }
    }

    public y(io.reactivex.y<T> yVar, qb.r<? super T> rVar) {
        super(yVar);
        this.f100951b = rVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100951b));
    }
}