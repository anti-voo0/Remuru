package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableDebounce.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d0<T, U> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.g0<U>> f101374b;

    /* JADX INFO: compiled from: ObservableDebounce.java */
    static final class a<T, U> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.g0<U>> f101376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101377c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101378d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile long f101379e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f101380f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.d0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDebounce.java */
        static final class C1113a<T, U> extends io.reactivex.observers.e<U> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a<T, U> f101381b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final long f101382c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final T f101383d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            boolean f101384e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final AtomicBoolean f101385f = new AtomicBoolean();

            C1113a(a<T, U> aVar, long j10, T t10) {
                this.f101381b = aVar;
                this.f101382c = j10;
                this.f101383d = t10;
            }

            void b() {
                if (this.f101385f.compareAndSet(false, true)) {
                    this.f101381b.a(this.f101382c, this.f101383d);
                }
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                if (this.f101384e) {
                    return;
                }
                this.f101384e = true;
                b();
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                if (this.f101384e) {
                    io.reactivex.plugins.a.Y(th);
                } else {
                    this.f101384e = true;
                    this.f101381b.onError(th);
                }
            }

            @Override // io.reactivex.i0
            public void onNext(U u10) {
                if (this.f101384e) {
                    return;
                }
                this.f101384e = true;
                dispose();
                b();
            }
        }

        a(io.reactivex.i0<? super T> i0Var, qb.o<? super T, ? extends io.reactivex.g0<U>> oVar) {
            this.f101375a = i0Var;
            this.f101376b = oVar;
        }

        void a(long j10, T t10) {
            if (j10 == this.f101379e) {
                this.f101375a.onNext(t10);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101377c.dispose();
            io.reactivex.internal.disposables.d.a(this.f101378d);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101377c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101380f) {
                return;
            }
            this.f101380f = true;
            io.reactivex.disposables.c cVar = this.f101378d.get();
            if (cVar != io.reactivex.internal.disposables.d.DISPOSED) {
                C1113a c1113a = (C1113a) cVar;
                if (c1113a != null) {
                    c1113a.b();
                }
                io.reactivex.internal.disposables.d.a(this.f101378d);
                this.f101375a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f101378d);
            this.f101375a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101380f) {
                return;
            }
            long j10 = this.f101379e + 1;
            this.f101379e = j10;
            io.reactivex.disposables.c cVar = this.f101378d.get();
            if (cVar != null) {
                cVar.dispose();
            }
            try {
                io.reactivex.g0<U> g0VarApply = this.f101376b.apply(t10);
                io.reactivex.internal.functions.b.g(g0VarApply, "The ObservableSource supplied is null");
                io.reactivex.g0<U> g0Var = g0VarApply;
                C1113a c1113a = new C1113a(this, j10, t10);
                if (androidx.compose.animation.core.a2.a(this.f101378d, cVar, c1113a)) {
                    g0Var.b(c1113a);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                dispose();
                this.f101375a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101377c, cVar)) {
                this.f101377c = cVar;
                this.f101375a.onSubscribe(this);
            }
        }
    }

    public d0(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.g0<U>> oVar) {
        super(g0Var);
        this.f101374b = oVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(new io.reactivex.observers.m(i0Var, false), this.f101374b));
    }
}