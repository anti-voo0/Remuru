package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableRetryBiPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.d<? super Integer, ? super Throwable> f102301b;

    /* JADX INFO: compiled from: ObservableRetryBiPredicate.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f102302f = -7098360935104053232L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102303a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f102304b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.g0<? extends T> f102305c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.d<? super Integer, ? super Throwable> f102306d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f102307e;

        a(io.reactivex.i0<? super T> i0Var, qb.d<? super Integer, ? super Throwable> dVar, io.reactivex.internal.disposables.h hVar, io.reactivex.g0<? extends T> g0Var) {
            this.f102303a = i0Var;
            this.f102304b = hVar;
            this.f102305c = g0Var;
            this.f102306d = dVar;
        }

        void a() {
            if (getAndIncrement() == 0) {
                int iAddAndGet = 1;
                while (!this.f102304b.isDisposed()) {
                    this.f102305c.b(this);
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102303a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            try {
                qb.d<? super Integer, ? super Throwable> dVar = this.f102306d;
                int i10 = this.f102307e + 1;
                this.f102307e = i10;
                if (dVar.a(Integer.valueOf(i10), th)) {
                    a();
                } else {
                    this.f102303a.onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f102303a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102303a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f102304b;
            hVar.getClass();
            io.reactivex.internal.disposables.d.c(hVar, cVar);
        }
    }

    public u2(io.reactivex.b0<T> b0Var, qb.d<? super Integer, ? super Throwable> dVar) {
        super(b0Var);
        this.f102301b = dVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.internal.disposables.h hVar = new io.reactivex.internal.disposables.h();
        i0Var.onSubscribe(hVar);
        new a(i0Var, this.f102301b, hVar, this.f101221a).a();
    }
}