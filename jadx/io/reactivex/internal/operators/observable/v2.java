package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableRetryPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super Throwable> f102349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f102350c;

    /* JADX INFO: compiled from: ObservableRetryPredicate.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f102351f = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102352a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f102353b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f102354c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.r<? super Throwable> f102355d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f102356e;

        a(io.reactivex.i0<? super T> i0Var, long j10, qb.r<? super Throwable> rVar, io.reactivex.internal.disposables.h hVar, io.reactivex.g0<? extends T> g0Var) {
            this.f102352a = i0Var;
            this.f102353b = hVar;
            this.f102354c = g0Var;
            this.f102355d = rVar;
            this.f102356e = j10;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f102353b.isDisposed()) {
                    this.f102354c.b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102352a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            long j10 = this.f102356e;
            if (j10 != Long.MAX_VALUE) {
                this.f102356e = j10 - 1;
            }
            if (j10 == 0) {
                this.f102352a.onError(th);
                return;
            }
            try {
                if (this.f102355d.test(th)) {
                    a();
                } else {
                    this.f102352a.onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f102352a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102352a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f102353b;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }
    }

    public v2(io.reactivex.b0<T> b0Var, long j10, qb.r<? super Throwable> rVar) {
        super(b0Var);
        this.f102349b = rVar;
        this.f102350c = j10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
        i0Var.onSubscribe(hVar);
        new a(i0Var, this.f102350c, this.f102349b, hVar, this.f101221a).a();
    }
}