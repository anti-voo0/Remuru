package io.reactivex.internal.operators.mixed;

import androidx.compose.animation.core.a2;
import io.reactivex.y;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FlowableSwitchMapMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f101061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends y<? extends R>> f101062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101063c;

    /* JADX INFO: compiled from: FlowableSwitchMapMaybe.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, w {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f101064k = -5402190102429853762L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final C1101a<Object> f101065l = new C1101a<>(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f101066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends y<? extends R>> f101067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f101068c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101069d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f101070e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicReference<C1101a<R>> f101071f = new AtomicReference<>();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        w f101072g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101073h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101074i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f101075j;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableSwitchMapMaybe.java */
        static final class C1101a<R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<R> {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private static final long f101076c = 8042919737683345351L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101077a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            volatile R f101078b;

            C1101a(a<?, R> aVar) {
                this.f101077a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f101077a.c(this);
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f101077a.d(this, th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                this.f101078b = r10;
                this.f101077a.b();
            }
        }

        a(v<? super R> vVar, qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10) {
            this.f101066a = vVar;
            this.f101067b = oVar;
            this.f101068c = z10;
        }

        void a() {
            AtomicReference<C1101a<R>> atomicReference = this.f101071f;
            C1101a<Object> c1101a = f101065l;
            C1101a<R> andSet = atomicReference.getAndSet((C1101a<R>) c1101a);
            if (andSet == null || andSet == c1101a) {
                return;
            }
            io.reactivex.internal.disposables.d.a(andSet);
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            v<? super R> vVar = this.f101066a;
            io.reactivex.internal.util.c cVar = this.f101069d;
            AtomicReference<C1101a<R>> atomicReference = this.f101071f;
            AtomicLong atomicLong = this.f101070e;
            long j10 = this.f101075j;
            int iAddAndGet = 1;
            while (!this.f101074i) {
                if (cVar.get() != null && !this.f101068c) {
                    vVar.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                boolean z10 = this.f101073h;
                C1101a<R> c1101a = atomicReference.get();
                boolean z11 = c1101a == null;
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
                if (z11 || c1101a.f101078b == null || j10 == atomicLong.get()) {
                    this.f101075j = j10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    a2.a(atomicReference, c1101a, null);
                    vVar.onNext(c1101a.f101078b);
                    j10++;
                }
            }
        }

        void c(C1101a<R> c1101a) {
            if (a2.a(this.f101071f, c1101a, null)) {
                b();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f101074i = true;
            this.f101072g.cancel();
            a();
        }

        void d(C1101a<R> c1101a, Throwable th) {
            if (a2.a(this.f101071f, c1101a, null)) {
                io.reactivex.internal.util.c cVar = this.f101069d;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    if (!this.f101068c) {
                        this.f101072g.cancel();
                        a();
                    }
                    b();
                    return;
                }
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101073h = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101069d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (!this.f101068c) {
                a();
            }
            this.f101073h = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            C1101a<R> c1101a;
            C1101a<R> c1101a2 = this.f101071f.get();
            if (c1101a2 != null) {
                io.reactivex.internal.disposables.d.a(c1101a2);
            }
            try {
                y<? extends R> yVarApply = this.f101067b.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                y<? extends R> yVar = yVarApply;
                C1101a c1101a3 = new C1101a(this);
                do {
                    c1101a = this.f101071f.get();
                    if (c1101a == f101065l) {
                        return;
                    }
                } while (!a2.a(this.f101071f, c1101a, c1101a3));
                yVar.subscribe(c1101a3);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101072g.cancel();
                this.f101071f.getAndSet((C1101a<R>) f101065l);
                onError(th);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f101072g, wVar)) {
                this.f101072g = wVar;
                this.f101066a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f101070e, j10);
            b();
        }
    }

    public g(io.reactivex.l<T> lVar, qb.o<? super T, ? extends y<? extends R>> oVar, boolean z10) {
        this.f101061a = lVar;
        this.f101062b = oVar;
        this.f101063c = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super R> vVar) {
        this.f101061a.subscribe((io.reactivex.q) new a(vVar, this.f101062b, this.f101063c));
    }
}