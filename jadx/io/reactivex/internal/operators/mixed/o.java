package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.a2;
import io.reactivex.b0;
import io.reactivex.i0;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSwitchMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b0<T> f101171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f101172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101173c;

    /* JADX INFO: compiled from: ObservableSwitchMapCompletable.java */
    static final class a<T> implements i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final C1106a f101174h = new C1106a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f101175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f101176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101178d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<C1106a> f101179e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f101180f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f101181g;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableSwitchMapCompletable.java */
        static final class C1106a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101182b = -8003404460084760287L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?> f101183a;

            C1106a(a<?> aVar) {
                this.f101183a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f101183a.b(this);
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f101183a.c(this, th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
            this.f101175a = fVar;
            this.f101176b = oVar;
            this.f101177c = z10;
        }

        void a() {
            AtomicReference<C1106a> atomicReference = this.f101179e;
            C1106a c1106a = f101174h;
            C1106a andSet = atomicReference.getAndSet(c1106a);
            if (andSet == null || andSet == c1106a) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        void b(C1106a c1106a) {
            if (a2.a(this.f101179e, c1106a, null) && this.f101180f) {
                io.reactivex.internal.util.c cVar = this.f101178d;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC == null) {
                    this.f101175a.onComplete();
                } else {
                    this.f101175a.onError(thC);
                }
            }
        }

        void c(C1106a c1106a, Throwable th) {
            if (a2.a(this.f101179e, c1106a, null)) {
                io.reactivex.internal.util.c cVar = this.f101178d;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (this.f101177c) {
                        if (this.f101180f) {
                            io.reactivex.internal.util.c cVar2 = this.f101178d;
                            cVar2.getClass();
                            this.f101175a.onError(io.reactivex.internal.util.k.c(cVar2));
                            return;
                        }
                        return;
                    }
                    dispose();
                    io.reactivex.internal.util.c cVar3 = this.f101178d;
                    cVar3.getClass();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar3);
                    if (thC != io.reactivex.internal.util.k.f103352a) {
                        this.f101175a.onError(thC);
                        return;
                    }
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101181g.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101179e.get() == f101174h;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101180f = true;
            if (this.f101179e.get() == null) {
                io.reactivex.internal.util.c cVar = this.f101178d;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC == null) {
                    this.f101175a.onComplete();
                } else {
                    this.f101175a.onError(thC);
                }
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101178d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101177c) {
                onComplete();
                return;
            }
            a();
            io.reactivex.internal.util.c cVar2 = this.f101178d;
            cVar2.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f101175a.onError(thC);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            C1106a c1106a;
            try {
                io.reactivex.i iVarApply = this.f101176b.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                C1106a c1106a2 = new C1106a(this);
                do {
                    c1106a = this.f101179e.get();
                    if (c1106a == f101174h) {
                        return;
                    }
                } while (!a2.a(this.f101179e, c1106a, c1106a2));
                if (c1106a != null) {
                    io.reactivex.internal.disposables.d.a(c1106a);
                }
                iVar.subscribe(c1106a2);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101181g.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101181g, cVar)) {
                this.f101181g = cVar;
                this.f101175a.onSubscribe(this);
            }
        }
    }

    public o(b0<T> b0Var, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
        this.f101171a = b0Var;
        this.f101172b = oVar;
        this.f101173c = z10;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        if (r.a(this.f101171a, this.f101172b, fVar)) {
            return;
        }
        this.f101171a.b(new a(fVar, this.f101172b, this.f101173c));
    }
}