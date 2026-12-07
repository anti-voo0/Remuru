package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableConcatWithCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f102435b;

    /* JADX INFO: compiled from: ObservableConcatWithCompletable.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<T>, io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f102436d = -1953724749712440952L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102437a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.i f102438b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102439c;

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.i iVar) {
            this.f102437a = i0Var;
            this.f102438b = iVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102439c) {
                this.f102437a.onComplete();
                return;
            }
            this.f102439c = true;
            io.reactivex.internal.disposables.d.c(this, null);
            io.reactivex.i iVar = this.f102438b;
            this.f102438b = null;
            iVar.subscribe(this);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102437a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102437a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (!io.reactivex.internal.disposables.d.f(this, cVar) || this.f102439c) {
                return;
            }
            this.f102437a.onSubscribe(this);
        }
    }

    public x(io.reactivex.b0<T> b0Var, io.reactivex.i iVar) {
        super(b0Var);
        this.f102435b = iVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102435b));
    }
}