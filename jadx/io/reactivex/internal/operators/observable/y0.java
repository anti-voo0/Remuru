package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapCompletableCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y0<T> extends io.reactivex.c implements rb.d<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f102496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f102497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102498c;

    /* JADX INFO: compiled from: ObservableFlatMapCompletableCompletable.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.disposables.c, io.reactivex.i0<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102499h = 8443155186132538303L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f102500a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f102502c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f102503d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f102505f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102506g;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.util.c f102501b = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.disposables.b f102504e = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.y0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapCompletableCompletable.java */
        final class C1124a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102507b = 8606673141535671828L;

            C1124a() {
            }

            @Override // io.reactivex.disposables.c
            public void dispose() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.disposables.c
            public boolean isDisposed() {
                return io.reactivex.internal.disposables.d.b(get());
            }

            @Override // io.reactivex.f
            public void onComplete() {
                a aVar = a.this;
                aVar.f102504e.b(this);
                aVar.onComplete();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                a aVar = a.this;
                aVar.f102504e.b(this);
                aVar.onError(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
            this.f102500a = fVar;
            this.f102502c = oVar;
            this.f102503d = z10;
            lazySet(1);
        }

        void a(a<T>.C1124a c1124a) {
            this.f102504e.b(c1124a);
            onComplete();
        }

        void b(a<T>.C1124a c1124a, Throwable th) {
            this.f102504e.b(c1124a);
            onError(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102506g = true;
            this.f102505f.dispose();
            this.f102504e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102505f.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (decrementAndGet() == 0) {
                io.reactivex.internal.util.c cVar = this.f102501b;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC != null) {
                    this.f102500a.onError(thC);
                } else {
                    this.f102500a.onComplete();
                }
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102501b;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f102503d) {
                if (decrementAndGet() == 0) {
                    io.reactivex.internal.util.c cVar2 = this.f102501b;
                    cVar2.getClass();
                    this.f102500a.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                io.reactivex.internal.util.c cVar3 = this.f102501b;
                cVar3.getClass();
                this.f102500a.onError(io.reactivex.internal.util.k.c(cVar3));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            try {
                io.reactivex.i iVarApply = this.f102502c.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                getAndIncrement();
                C1124a c1124a = new C1124a();
                if (this.f102506g || !this.f102504e.c(c1124a)) {
                    return;
                }
                iVar.subscribe(c1124a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102505f.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102505f, cVar)) {
                this.f102505f = cVar;
                this.f102500a.onSubscribe(this);
            }
        }
    }

    public y0(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
        this.f102496a = g0Var;
        this.f102497b = oVar;
        this.f102498c = z10;
    }

    @Override // rb.d
    public io.reactivex.b0<T> a() {
        return io.reactivex.plugins.a.R(new x0(this.f102496a, this.f102497b, this.f102498c));
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f102496a.b(new a(fVar, this.f102497b, this.f102498c));
    }
}