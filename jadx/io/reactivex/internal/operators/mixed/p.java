package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.a2;
import io.reactivex.b0;
import io.reactivex.i0;
import io.reactivex.v;
import io.reactivex.y;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMapMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p<T, R> extends b0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f101184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends y<? extends R>> f101185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101186c;

    /* JADX INFO: compiled from: ObservableSwitchMapMaybe.java */
    static final class a<T, R> extends AtomicInteger implements i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f101187i = -5402190102429853762L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final C1107a<Object> f101188j = new C1107a<>(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i0<? super R> f101189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends y<? extends R>> f101190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101191c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101192d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<C1107a<R>> f101193e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f101194f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101195g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101196h;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableSwitchMapMaybe.java */
        static final class C1107a<R> extends AtomicReference<io.reactivex.disposables.c> implements v<R> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final long f101197c = 8042919737683345351L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            volatile R f101199b;

            C1107a(a<?, R> aVar) {
                this.f101198a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f101198a.c(this);
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f101198a.d(this, th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                this.f101199b = r10;
                this.f101198a.b();
            }
        }

        a(i0<? super R> i0Var, qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10) {
            this.f101189a = i0Var;
            this.f101190b = oVar;
            this.f101191c = z10;
        }

        void a() {
            AtomicReference<C1107a<R>> atomicReference = this.f101193e;
            C1107a<Object> c1107a = f101188j;
            C1107a<R> andSet = atomicReference.getAndSet((C1107a<R>) c1107a);
            if (andSet == null || andSet == c1107a) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            i0<? super R> i0Var = this.f101189a;
            io.reactivex.internal.util.c cVar = this.f101192d;
            AtomicReference<C1107a<R>> atomicReference = this.f101193e;
            int iAddAndGet = 1;
            while (!this.f101196h) {
                if (cVar.get() != null && !this.f101191c) {
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                boolean z10 = this.f101195g;
                C1107a<R> c1107a = atomicReference.get();
                boolean z11 = c1107a == null;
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
                if (z11 || c1107a.f101199b == null) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    a2.a(atomicReference, c1107a, null);
                    i0Var.onNext(c1107a.f101199b);
                }
            }
        }

        void c(C1107a<R> c1107a) {
            if (a2.a(this.f101193e, c1107a, null)) {
                b();
            }
        }

        void d(C1107a<R> c1107a, Throwable th) {
            if (a2.a(this.f101193e, c1107a, null)) {
                io.reactivex.internal.util.c cVar = this.f101192d;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f101191c) {
                        this.f101194f.dispose();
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
            this.f101196h = true;
            this.f101194f.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101196h;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101195g = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101192d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f101191c) {
                a();
            }
            this.f101195g = true;
            b();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            C1107a<R> c1107a;
            C1107a<R> c1107a2 = this.f101193e.get();
            if (c1107a2 != null) {
                io.reactivex.internal.disposables.d.a(c1107a2);
            }
            try {
                y<? extends R> yVarApply = this.f101190b.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                y<? extends R> yVar = yVarApply;
                C1107a c1107a3 = new C1107a(this);
                do {
                    c1107a = this.f101193e.get();
                    if (c1107a == f101188j) {
                        return;
                    }
                } while (!a2.a(this.f101193e, c1107a, c1107a3));
                yVar.subscribe(c1107a3);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101194f.dispose();
                this.f101193e.getAndSet((C1107a<R>) f101188j);
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101194f, cVar)) {
                this.f101194f = cVar;
                this.f101189a.onSubscribe(this);
            }
        }
    }

    public p(b0<T> b0Var, qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10) {
        this.f101184a = b0Var;
        this.f101185b = oVar;
        this.f101186c = z10;
    }

    @Override // io.reactivex.b0
    protected void H5(i0<? super R> i0Var) {
        if (r.b(this.f101184a, this.f101185b, i0Var)) {
            return;
        }
        this.f101184a.b(new a(i0Var, this.f101185b, this.f101186c));
    }
}