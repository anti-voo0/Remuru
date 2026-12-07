package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableRepeat.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102094b;

    /* JADX INFO: compiled from: ObservableRepeat.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102095e = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102096a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f102097b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f102098c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f102099d;

        a(io.reactivex.i0<? super T> i0Var, long j10, io.reactivex.internal.disposables.h hVar, io.reactivex.g0<? extends T> g0Var) {
            this.f102096a = i0Var;
            this.f102097b = hVar;
            this.f102098c = g0Var;
            this.f102099d = j10;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f102097b.isDisposed()) {
                    this.f102098c.b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            long j10 = this.f102099d;
            if (j10 != Long.MAX_VALUE) {
                this.f102099d = j10 - 1;
            }
            if (j10 != 0) {
                a();
            } else {
                this.f102096a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102096a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102096a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f102097b;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }
    }

    public q2(io.reactivex.b0<T> b0Var, long j10) {
        super(b0Var);
        this.f102094b = j10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
        i0Var.onSubscribe(hVar);
        long j10 = this.f102094b;
        new a(i0Var, j10 != Long.MAX_VALUE ? j10 - 1 : Long.MAX_VALUE, hVar, this.f101221a).a();
    }
}