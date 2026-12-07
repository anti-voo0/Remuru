package io.reactivex.internal.operators.observable;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ObservableSkipLast.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f101635b;

    /* JADX INFO: compiled from: ObservableSkipLast.java */
    static final class a<T> extends ArrayDeque<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f101636d = -3807491841935125653L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f101638b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101639c;

        a(io.reactivex.i0<? super T> i0Var, int i10) {
            super(i10);
            this.f101637a = i0Var;
            this.f101638b = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101639c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101639c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101637a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101637a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101638b == size()) {
                this.f101637a.onNext(poll());
            }
            offer(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101639c, cVar)) {
                this.f101639c = cVar;
                this.f101637a.onSubscribe(this);
            }
        }
    }

    public i3(io.reactivex.g0<T> g0Var, int i10) {
        super(g0Var);
        this.f101635b = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101635b));
    }
}