package io.reactivex.internal.operators.observable;

import java.util.ArrayDeque;

/* JADX INFO: compiled from: ObservableTakeLast.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f102100b;

    /* JADX INFO: compiled from: ObservableTakeLast.java */
    static final class a<T> extends ArrayDeque<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102101e = 7240042530241604978L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f102103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f102105d;

        a(io.reactivex.i0<? super T> i0Var, int i10) {
            this.f102102a = i0Var;
            this.f102103b = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102105d) {
                return;
            }
            this.f102105d = true;
            this.f102104c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102105d;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.i0<? super T> i0Var = this.f102102a;
            while (!this.f102105d) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.f102105d) {
                        return;
                    }
                    i0Var.onComplete();
                    return;
                }
                i0Var.onNext(tPoll);
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102102a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102103b == size()) {
                poll();
            }
            offer(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102104c, cVar)) {
                this.f102104c = cVar;
                this.f102102a.onSubscribe(this);
            }
        }
    }

    public q3(io.reactivex.g0<T> g0Var, int i10) {
        super(g0Var);
        this.f102100b = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102100b));
    }
}