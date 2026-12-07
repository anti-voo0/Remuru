package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableElementAtMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r0<T> extends io.reactivex.s<T> implements rb.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102126a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102127b;

    /* JADX INFO: compiled from: ObservableElementAtMaybe.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f102128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102130c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f102131d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f102132e;

        a(io.reactivex.v<? super T> vVar, long j10) {
            this.f102128a = vVar;
            this.f102129b = j10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102130c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102130c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102132e) {
                return;
            }
            this.f102132e = true;
            this.f102128a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102132e) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102132e = true;
                this.f102128a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102132e) {
                return;
            }
            long j10 = this.f102131d;
            if (j10 != this.f102129b) {
                this.f102131d = j10 + 1;
                return;
            }
            this.f102132e = true;
            this.f102130c.dispose();
            this.f102128a.onSuccess(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102130c, cVar)) {
                this.f102130c = cVar;
                this.f102128a.onSubscribe(this);
            }
        }
    }

    public r0(io.reactivex.g0<T> g0Var, long j10) {
        this.f102126a = g0Var;
        this.f102127b = j10;
    }

    @Override // rb.d
    public io.reactivex.b0<T> a() {
        return io.reactivex.plugins.a.R(new q0(this.f102126a, this.f102127b, null, false));
    }

    @Override // io.reactivex.s
    public void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f102126a.b(new a(vVar, this.f102127b));
    }
}