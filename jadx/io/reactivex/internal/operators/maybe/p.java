package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeDetach.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: compiled from: MaybeDetach.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        io.reactivex.v<? super T> f100852a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f100853b;

        a(io.reactivex.v<? super T> vVar) {
            this.f100852a = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100852a = null;
            this.f100853b.dispose();
            this.f100853b = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100853b.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100853b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.v<? super T> vVar = this.f100852a;
            if (vVar != null) {
                this.f100852a = null;
                vVar.onComplete();
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100853b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.v<? super T> vVar = this.f100852a;
            if (vVar != null) {
                this.f100852a = null;
                vVar.onError(th);
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100853b, cVar)) {
                this.f100853b = cVar;
                this.f100852a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100853b = io.reactivex.internal.disposables.d.DISPOSED;
            io.reactivex.v<? super T> vVar = this.f100852a;
            if (vVar != null) {
                this.f100852a = null;
                vVar.onSuccess(t10);
            }
        }
    }

    public p(io.reactivex.y<T> yVar) {
        super(yVar);
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar));
    }
}