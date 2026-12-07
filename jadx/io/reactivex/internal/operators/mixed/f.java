package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.a2;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FlowableSwitchMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f101048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f101049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101050c;

    /* JADX INFO: compiled from: FlowableSwitchMapCompletable.java */
    static final class a<T> implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        static final C1100a f101051h = new C1100a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f101052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f101053b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101054c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101055d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReference<C1100a> f101056e = new AtomicReference<>();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f101057f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w f101058g;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableSwitchMapCompletable.java */
        static final class C1100a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101059b = -8003404460084760287L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?> f101060a;

            C1100a(a<?> aVar) {
                this.f101060a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f101060a.b(this);
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f101060a.c(this, th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
            this.f101052a = fVar;
            this.f101053b = oVar;
            this.f101054c = z10;
        }

        void a() {
            AtomicReference<C1100a> atomicReference = this.f101056e;
            C1100a c1100a = f101051h;
            C1100a andSet = atomicReference.getAndSet(c1100a);
            if (andSet == null || andSet == c1100a) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        void b(C1100a c1100a) {
            if (a2.a(this.f101056e, c1100a, null) && this.f101057f) {
                io.reactivex.internal.util.c cVar = this.f101055d;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC == null) {
                    this.f101052a.onComplete();
                } else {
                    this.f101052a.onError(thC);
                }
            }
        }

        void c(C1100a c1100a, Throwable th) {
            if (a2.a(this.f101056e, c1100a, null)) {
                io.reactivex.internal.util.c cVar = this.f101055d;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (this.f101054c) {
                        if (this.f101057f) {
                            io.reactivex.internal.util.c cVar2 = this.f101055d;
                            cVar2.getClass();
                            this.f101052a.onError(io.reactivex.internal.util.k.c(cVar2));
                            return;
                        }
                        return;
                    }
                    dispose();
                    io.reactivex.internal.util.c cVar3 = this.f101055d;
                    cVar3.getClass();
                    Throwable thC = io.reactivex.internal.util.k.c(cVar3);
                    if (thC != io.reactivex.internal.util.k.f103352a) {
                        this.f101052a.onError(thC);
                        return;
                    }
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101058g.cancel();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101056e.get() == f101051h;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101057f = true;
            if (this.f101056e.get() == null) {
                io.reactivex.internal.util.c cVar = this.f101055d;
                cVar.getClass();
                Throwable thC = io.reactivex.internal.util.k.c(cVar);
                if (thC == null) {
                    this.f101052a.onComplete();
                } else {
                    this.f101052a.onError(thC);
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101055d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101054c) {
                onComplete();
                return;
            }
            a();
            io.reactivex.internal.util.c cVar2 = this.f101055d;
            cVar2.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f101052a.onError(thC);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            C1100a c1100a;
            try {
                io.reactivex.i iVarApply = this.f101053b.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                C1100a c1100a2 = new C1100a(this);
                do {
                    c1100a = this.f101056e.get();
                    if (c1100a == f101051h) {
                        return;
                    }
                } while (!a2.a(this.f101056e, c1100a, c1100a2));
                if (c1100a != null) {
                    io.reactivex.internal.disposables.d.a(c1100a);
                }
                iVar.subscribe(c1100a2);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101058g.cancel();
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f101058g, wVar)) {
                this.f101058g = wVar;
                this.f101052a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }
    }

    public f(io.reactivex.l<T> lVar, qb.o<? super T, ? extends io.reactivex.i> oVar, boolean z10) {
        this.f101048a = lVar;
        this.f101049b = oVar;
        this.f101050c = z10;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f101048a.subscribe((io.reactivex.q) new a(fVar, this.f101049b, this.f101050c));
    }
}