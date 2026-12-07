package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableRetryWhen.java */
/* JADX INFO: loaded from: classes7.dex */
public final class w2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super io.reactivex.b0<Throwable>, ? extends io.reactivex.g0<?>> f102412b;

    /* JADX INFO: compiled from: ObservableRetryWhen.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f102413i = 802743776666017014L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102414a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.subjects.i<Throwable> f102417d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.g0<T> f102420g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f102421h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f102415b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f102416c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final a<T>.C1122a f102418e = new C1122a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102419f = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.w2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableRetryWhen.java */
        final class C1122a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102422b = 3254781284376480842L;

            C1122a() {
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                a.this.a();
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                a.this.b(th);
            }

            @Override // io.reactivex.i0
            public void onNext(Object obj) {
                a.this.d();
            }

            @Override // io.reactivex.i0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.subjects.i<Throwable> iVar, io.reactivex.g0<T> g0Var) {
            this.f102414a = i0Var;
            this.f102417d = iVar;
            this.f102420g = g0Var;
        }

        void a() {
            io.reactivex.internal.disposables.d.a(this.f102419f);
            io.reactivex.internal.util.l.a(this.f102414a, this, this.f102416c);
        }

        void b(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102419f);
            io.reactivex.internal.util.l.c(this.f102414a, th, this, this.f102416c);
        }

        void c() {
            d();
        }

        void d() {
            if (this.f102415b.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.f102421h) {
                        this.f102421h = true;
                        this.f102420g.b(this);
                    }
                    if (this.f102415b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102419f);
            io.reactivex.internal.disposables.d.a(this.f102418e);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f102419f.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this.f102418e);
            io.reactivex.internal.util.l.a(this.f102414a, this, this.f102416c);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.c(this.f102419f, null);
            this.f102421h = false;
            this.f102417d.onNext(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            io.reactivex.internal.util.l.e(this.f102414a, t10, this, this.f102416c);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f102419f, cVar);
        }
    }

    public w2(io.reactivex.g0<T> g0Var, qb.o<? super io.reactivex.b0<Throwable>, ? extends io.reactivex.g0<?>> oVar) {
        super(g0Var);
        this.f102412b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.subjects.i<T> iVarL8 = io.reactivex.subjects.e.n8().l8();
        try {
            io.reactivex.g0<?> g0VarApply = this.f102412b.apply(iVarL8);
            io.reactivex.internal.functions.b.g(g0VarApply, "The handler returned a null ObservableSource");
            io.reactivex.g0<?> g0Var = g0VarApply;
            a aVar = new a(i0Var, iVarL8, this.f101221a);
            i0Var.onSubscribe(aVar);
            g0Var.b(aVar.f102418e);
            aVar.d();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}