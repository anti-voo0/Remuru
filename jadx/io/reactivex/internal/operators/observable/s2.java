package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableRepeatWhen.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super io.reactivex.b0<Object>, ? extends io.reactivex.g0<?>> f102181b;

    /* JADX INFO: compiled from: ObservableRepeatWhen.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f102182i = 802743776666017014L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102183a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.subjects.i<Object> f102186d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final io.reactivex.g0<T> f102189g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f102190h;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f102184b = new AtomicInteger();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f102185c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final a<T>.C1119a f102187e = new C1119a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102188f = new AtomicReference<>();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.s2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableRepeatWhen.java */
        final class C1119a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102191b = 3254781284376480842L;

            C1119a() {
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

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.subjects.i<Object> iVar, io.reactivex.g0<T> g0Var) {
            this.f102183a = i0Var;
            this.f102186d = iVar;
            this.f102189g = g0Var;
        }

        void a() {
            io.reactivex.internal.disposables.d.a(this.f102188f);
            io.reactivex.internal.util.l.a(this.f102183a, this, this.f102185c);
        }

        void b(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102188f);
            io.reactivex.internal.util.l.c(this.f102183a, th, this, this.f102185c);
        }

        void c() {
            d();
        }

        void d() {
            if (this.f102184b.getAndIncrement() == 0) {
                while (!isDisposed()) {
                    if (!this.f102190h) {
                        this.f102190h = true;
                        this.f102189g.b(this);
                    }
                    if (this.f102184b.decrementAndGet() == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102188f);
            io.reactivex.internal.disposables.d.a(this.f102187e);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f102188f.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.internal.disposables.d.c(this.f102188f, null);
            this.f102190h = false;
            this.f102186d.onNext(0);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102187e);
            io.reactivex.internal.util.l.c(this.f102183a, th, this, this.f102185c);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            io.reactivex.internal.util.l.e(this.f102183a, t10, this, this.f102185c);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f102188f, cVar);
        }
    }

    public s2(io.reactivex.g0<T> g0Var, qb.o<? super io.reactivex.b0<Object>, ? extends io.reactivex.g0<?>> oVar) {
        super(g0Var);
        this.f102181b = oVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.subjects.i<T> iVarL8 = io.reactivex.subjects.e.n8().l8();
        try {
            io.reactivex.g0<?> g0VarApply = this.f102181b.apply(iVarL8);
            io.reactivex.internal.functions.b.g(g0VarApply, "The handler returned a null ObservableSource");
            io.reactivex.g0<?> g0Var = g0VarApply;
            a aVar = new a(i0Var, iVarL8, this.f101221a);
            i0Var.onSubscribe(aVar);
            g0Var.b(aVar.f102187e);
            aVar.d();
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.k(th, i0Var);
        }
    }
}