package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.a2;
import io.reactivex.n0;
import io.reactivex.q0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FlowableSwitchMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f101079a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends q0<? extends R>> f101080b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101081c;

    /* JADX INFO: compiled from: FlowableSwitchMapSingle.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, w {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f101082k = -5402190102429853762L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final C1102a<Object> f101083l = new C1102a<>(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f101084a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends q0<? extends R>> f101085b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101086c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101087d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f101088e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<C1102a<R>> f101089f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w f101090g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101091h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101092i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f101093j;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableSwitchMapSingle.java */
        static final class C1102a<R> extends AtomicReference<io.reactivex.disposables.c> implements n0<R> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final long f101094c = 8042919737683345351L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101095a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            volatile R f101096b;

            C1102a(a<?, R> aVar) {
                this.f101095a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f101095a.c(this, th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(R r10) {
                this.f101096b = r10;
                this.f101095a.b();
            }
        }

        a(v<? super R> vVar, qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10) {
            this.f101084a = vVar;
            this.f101085b = oVar;
            this.f101086c = z10;
        }

        void a() {
            AtomicReference<C1102a<R>> atomicReference = this.f101089f;
            C1102a<Object> c1102a = f101083l;
            C1102a<R> andSet = atomicReference.getAndSet((C1102a<R>) c1102a);
            if (andSet == null || andSet == c1102a) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            v<? super R> vVar = this.f101084a;
            io.reactivex.internal.util.c cVar = this.f101087d;
            AtomicReference<C1102a<R>> atomicReference = this.f101089f;
            AtomicLong atomicLong = this.f101088e;
            long j10 = this.f101093j;
            int iAddAndGet = 1;
            while (!this.f101092i) {
                if (cVar.get() != null && !this.f101086c) {
                    vVar.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                boolean z10 = this.f101091h;
                C1102a<R> c1102a = atomicReference.get();
                boolean z11 = c1102a == null;
                if (z10 && z11) {
                    Throwable thC = io.reactivex.internal.util.k.c(cVar);
                    if (thC != null) {
                        vVar.onError(thC);
                        return;
                    } else {
                        vVar.onComplete();
                        return;
                    }
                }
                if (z11 || c1102a.f101096b == null || j10 == atomicLong.get()) {
                    this.f101093j = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    a2.a(atomicReference, c1102a, null);
                    vVar.onNext(c1102a.f101096b);
                    j10++;
                }
            }
        }

        void c(C1102a<R> c1102a, Throwable th) {
            if (a2.a(this.f101089f, c1102a, null)) {
                io.reactivex.internal.util.c cVar = this.f101087d;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f101086c) {
                        this.f101090g.cancel();
                        a();
                    }
                    b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f101092i = true;
            this.f101090g.cancel();
            a();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101091h = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101087d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f101086c) {
                a();
            }
            this.f101091h = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            C1102a<R> c1102a;
            C1102a<R> c1102a2 = this.f101089f.get();
            if (c1102a2 != null) {
                io.reactivex.internal.disposables.d.a(c1102a2);
            }
            try {
                q0<? extends R> q0VarApply = this.f101085b.apply(t10);
                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                q0<? extends R> q0Var = q0VarApply;
                C1102a c1102a3 = new C1102a(this);
                do {
                    c1102a = this.f101089f.get();
                    if (c1102a == f101083l) {
                        return;
                    }
                } while (!a2.a(this.f101089f, c1102a, c1102a3));
                q0Var.subscribe(c1102a3);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101090g.cancel();
                this.f101089f.getAndSet((C1102a<R>) f101083l);
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f101090g, wVar)) {
                this.f101090g = wVar;
                this.f101084a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f101088e, j10);
            b();
        }
    }

    public h(io.reactivex.l<T> lVar, qb.o<? super T, ? extends q0<? extends R>> oVar, boolean z10) {
        this.f101079a = lVar;
        this.f101080b = oVar;
        this.f101081c = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super R> vVar) {
        this.f101079a.subscribe((io.reactivex.q) new a(vVar, this.f101080b, this.f101081c));
    }
}