package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableFlatMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f102440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102441c;

    /* JADX INFO: compiled from: ObservableFlatMapCompletable.java */
    static final class a<T> extends io.reactivex.internal.observers.b<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f102442i = 8443155186132538303L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102443b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f102445d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f102446e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f102448g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f102449h;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.c f102444c = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.disposables.b f102447f = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.x0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableFlatMapCompletable.java */
        final class C1123a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102450b = 8606673141535671828L;

            C1123a() {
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
                aVar.f102447f.b(this);
                aVar.onComplete();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                a aVar = a.this;
                aVar.f102447f.b(this);
                aVar.onError(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.i0<? super T> i0Var, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
            this.f102443b = i0Var;
            this.f102445d = oVar;
            this.f102446e = z10;
            lazySet(1);
        }

        void a(a<T>.C1123a c1123a) {
            this.f102447f.b(c1123a);
            onComplete();
        }

        void b(a<T>.C1123a c1123a, Throwable th) {
            this.f102447f.b(c1123a);
            onError(th);
        }

        @Override // rb.o
        public void clear() {
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102449h = true;
            this.f102448g.dispose();
            this.f102447f.dispose();
        }

        @Override // rb.k
        public int e(int i10) {
            return i10 & 2;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102448g.isDisposed();
        }

        @Override // rb.o
        public boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (decrementAndGet() == 0) {
                io.reactivex.internal.util.c cVar = this.f102444c;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC != null) {
                    this.f102443b.onError(thC);
                } else {
                    this.f102443b.onComplete();
                }
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f102444c;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f102446e) {
                if (decrementAndGet() == 0) {
                    io.reactivex.internal.util.c cVar2 = this.f102444c;
                    cVar2.getClass();
                    this.f102443b.onError(io.reactivex.internal.util.k.c(cVar2));
                    return;
                }
                return;
            }
            dispose();
            if (getAndSet(0) > 0) {
                io.reactivex.internal.util.c cVar3 = this.f102444c;
                cVar3.getClass();
                this.f102443b.onError(io.reactivex.internal.util.k.c(cVar3));
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            try {
                io.reactivex.i iVarApply = this.f102445d.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                getAndIncrement();
                C1123a c1123a = new C1123a();
                if (this.f102449h || !this.f102447f.c(c1123a)) {
                    return;
                }
                iVar.subscribe(c1123a);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102448g.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102448g, cVar)) {
                this.f102448g = cVar;
                this.f102443b.onSubscribe(this);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            return null;
        }
    }

    public x0(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
        super(g0Var);
        this.f102440b = oVar;
        this.f102441c = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102440b, this.f102441c));
    }
}