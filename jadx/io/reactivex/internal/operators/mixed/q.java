package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.a2;
import io.reactivex.b0;
import io.reactivex.i0;
import io.reactivex.n0;
import io.reactivex.q0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class q<T, R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f101200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends q0<? extends R>> f101201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101202c;

    /* JADX INFO: compiled from: ObservableSwitchMapSingle.java */
    static final class a<T, R> extends AtomicInteger implements i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f101203i = -5402190102429853762L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final C1108a<Object> f101204j = new C1108a<>(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f101205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends q0<? extends R>> f101206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101208d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<C1108a<R>> f101209e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f101210f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101211g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101212h;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableSwitchMapSingle.java */
        static final class C1108a<R> extends AtomicReference<io.reactivex.disposables.c> implements n0<R> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final long f101213c = 8042919737683345351L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101214a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            volatile R f101215b;

            C1108a(a<?, R> aVar) {
                this.f101214a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f101214a.c(this, th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(R r10) {
                this.f101215b = r10;
                this.f101214a.b();
            }
        }

        a(i0<? super R> i0Var, qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10) {
            this.f101205a = i0Var;
            this.f101206b = oVar;
            this.f101207c = z10;
        }

        void a() {
            AtomicReference<C1108a<R>> atomicReference = this.f101209e;
            C1108a<Object> c1108a = f101204j;
            C1108a<R> andSet = atomicReference.getAndSet((C1108a<R>) c1108a);
            if (andSet == null || andSet == c1108a) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            i0<? super R> i0Var = this.f101205a;
            io.reactivex.internal.util.c cVar = this.f101208d;
            AtomicReference<C1108a<R>> atomicReference = this.f101209e;
            int iAddAndGet = 1;
            while (!this.f101212h) {
                if (cVar.get() != null && !this.f101207c) {
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                boolean z10 = this.f101211g;
                C1108a<R> c1108a = atomicReference.get();
                boolean z11 = c1108a == null;
                if (z10 && z11) {
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (thC != null) {
                        i0Var.onError(thC);
                        return;
                    } else {
                        i0Var.onComplete();
                        return;
                    }
                }
                if (z11 || c1108a.f101215b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    a2.a(atomicReference, c1108a, null);
                    i0Var.onNext(c1108a.f101215b);
                }
            }
        }

        void c(C1108a<R> c1108a, Throwable th) {
            if (a2.a(this.f101209e, c1108a, null)) {
                io.reactivex.internal.util.c cVar = this.f101208d;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f101207c) {
                        this.f101210f.dispose();
                        a();
                    }
                    b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101212h = true;
            this.f101210f.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101212h;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101211g = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101208d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f101207c) {
                a();
            }
            this.f101211g = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            C1108a<R> c1108a;
            C1108a<R> c1108a2 = this.f101209e.get();
            if (c1108a2 != null) {
                io.reactivex.internal.disposables.d.a(c1108a2);
            }
            try {
                q0<? extends R> q0VarApply = this.f101206b.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                q0<? extends R> q0Var = q0VarApply;
                C1108a c1108a3 = new C1108a(this);
                do {
                    c1108a = this.f101209e.get();
                    if (c1108a == f101204j) {
                        return;
                    }
                } while (!a2.a(this.f101209e, c1108a, c1108a3));
                q0Var.subscribe(c1108a3);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101210f.dispose();
                this.f101209e.getAndSet((C1108a<R>) f101204j);
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101210f, cVar)) {
                this.f101210f = cVar;
                this.f101205a.onSubscribe(this);
            }
        }
    }

    public q(b0<T> b0Var, qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10) {
        this.f101200a = b0Var;
        this.f101201b = oVar;
        this.f101202c = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        if (r.c(this.f101200a, this.f101201b, i0Var)) {
            return;
        }
        this.f101200a.b(new a(i0Var, this.f101201b, this.f101202c));
    }
}