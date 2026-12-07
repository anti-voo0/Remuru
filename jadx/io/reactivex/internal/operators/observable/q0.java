package io.reactivex.internal.operators.observable;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: ObservableElementAt.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final T f102075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f102076d;

    /* JADX INFO: compiled from: ObservableElementAt.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102077a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102078b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final T f102079c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f102080d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f102081e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f102082f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f102083g;

        a(io.reactivex.i0<? super T> i0Var, long j10, T t10, boolean z10) {
            this.f102077a = i0Var;
            this.f102078b = j10;
            this.f102079c = t10;
            this.f102080d = z10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102081e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102081e.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102083g) {
                return;
            }
            this.f102083g = true;
            T t10 = this.f102079c;
            if (t10 == null && this.f102080d) {
                this.f102077a.onError(new NoSuchElementException());
                return;
            }
            if (t10 != null) {
                this.f102077a.onNext(t10);
            }
            this.f102077a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102083g) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102083g = true;
                this.f102077a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102083g) {
                return;
            }
            long j10 = this.f102082f;
            if (j10 != this.f102078b) {
                this.f102082f = j10 + 1;
                return;
            }
            this.f102083g = true;
            this.f102081e.dispose();
            this.f102077a.onNext(t10);
            this.f102077a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102081e, cVar)) {
                this.f102081e = cVar;
                this.f102077a.onSubscribe(this);
            }
        }
    }

    public q0(io.reactivex.g0<T> g0Var, long j10, T t10, boolean z10) {
        super(g0Var);
        this.f102074b = j10;
        this.f102075c = t10;
        this.f102076d = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102074b, this.f102075c, this.f102076d));
    }
}