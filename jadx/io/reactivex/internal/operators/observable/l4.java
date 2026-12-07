package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableWithLatestFrom.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l4<T, U, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<? super T, ? super U, ? extends R> f101825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.g0<? extends U> f101826c;

    /* JADX INFO: compiled from: ObservableWithLatestFrom.java */
    static final class a<T, U, R> extends AtomicReference<U> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f101827e = -312246233408980075L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<? super T, ? super U, ? extends R> f101829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101830c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101831d = new AtomicReference<>();

        a(io.reactivex.i0<? super R> i0Var, qb.c<? super T, ? super U, ? extends R> cVar) {
            this.f101828a = i0Var;
            this.f101829b = cVar;
        }

        public void a(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f101830c);
            this.f101828a.onError(th);
        }

        public boolean b(io.reactivex.disposables.c cVar) {
            return io.reactivex.internal.disposables.d.f(this.f101831d, cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f101830c);
            io.reactivex.internal.disposables.d.a(this.f101831d);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f101830c.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this.f101831d);
            this.f101828a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f101831d);
            this.f101828a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            U u10 = get();
            if (u10 != null) {
                try {
                    R rApply = this.f101829b.apply(t10, u10);
                    io.reactivex.internal.functions.b.g(rApply, "The combiner returned a null value");
                    this.f101828a.onNext(rApply);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    dispose();
                    this.f101828a.onError(th);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101830c, cVar);
        }
    }

    /* JADX INFO: compiled from: ObservableWithLatestFrom.java */
    final class b implements io.reactivex.i0<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<T, U, R> f101832a;

        b(a<T, U, R> aVar) {
            this.f101832a = aVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101832a.a(th);
        }

        @Override // io.reactivex.i0
        public void onNext(U u10) {
            this.f101832a.lazySet(u10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f101832a.b(cVar);
        }
    }

    public l4(io.reactivex.g0<T> g0Var, qb.c<? super T, ? super U, ? extends R> cVar, io.reactivex.g0<? extends U> g0Var2) {
        super(g0Var);
        this.f101825b = cVar;
        this.f101826c = g0Var2;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        io.reactivex.observers.m mVar = new io.reactivex.observers.m(i0Var, false);
        a aVar = new a(mVar, this.f101825b);
        mVar.onSubscribe(aVar);
        this.f101826c.b(new b(aVar));
        this.f101221a.b(aVar);
    }
}