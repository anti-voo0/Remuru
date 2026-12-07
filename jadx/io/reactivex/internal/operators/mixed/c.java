package io.reactivex.internal.operators.mixed;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FlowableConcatMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f100980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f100981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100982d;

    /* JADX INFO: compiled from: FlowableConcatMapCompletable.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f100983m = 3610901111000061034L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f100984a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f100985b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.util.j f100986c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f100987d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final C1097a f100988e = new C1097a(this);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f100989f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final rb.n<T> f100990g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        w f100991h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f100992i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f100993j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f100994k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        int f100995l;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableConcatMapCompletable.java */
        static final class C1097a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f100996b = 5638352172918776687L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?> f100997a;

            C1097a(a<?> aVar) {
                this.f100997a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.f
            public void onComplete() {
                this.f100997a.b();
            }

            @Override // io.reactivex.f
            public void onError(Throwable th) {
                this.f100997a.c(th);
            }

            @Override // io.reactivex.f
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }
        }

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar, io.reactivex.internal.util.j jVar, int i10) {
            this.f100984a = fVar;
            this.f100985b = oVar;
            this.f100986c = jVar;
            this.f100989f = i10;
            this.f100990g = new io.reactivex.internal.queue.b(i10);
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!this.f100994k) {
                if (!this.f100992i) {
                    if (this.f100986c == io.reactivex.internal.util.j.BOUNDARY && this.f100987d.get() != null) {
                        this.f100990g.clear();
                        io.reactivex.internal.util.c cVar = this.f100987d;
                        cVar.getClass();
                        this.f100984a.onError(io.reactivex.internal.util.k.c(cVar));
                        return;
                    }
                    boolean z10 = this.f100993j;
                    T tPoll = this.f100990g.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        io.reactivex.internal.util.c cVar2 = this.f100987d;
                        cVar2.getClass();
                        Throwable thC = io.reactivex.internal.util.k.c(cVar2);
                        if (thC != null) {
                            this.f100984a.onError(thC);
                            return;
                        } else {
                            this.f100984a.onComplete();
                            return;
                        }
                    }
                    if (!z11) {
                        int i10 = this.f100989f;
                        int i11 = i10 - (i10 >> 1);
                        int i12 = this.f100995l + 1;
                        if (i12 == i11) {
                            this.f100995l = 0;
                            this.f100991h.request(i11);
                        } else {
                            this.f100995l = i12;
                        }
                        try {
                            io.reactivex.i iVarApply = this.f100985b.apply(tPoll);
                            io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                            io.reactivex.i iVar = iVarApply;
                            this.f100992i = true;
                            iVar.subscribe(this.f100988e);
                        } catch (Throwable th) {
                            io.reactivex.exceptions.a.b(th);
                            this.f100990g.clear();
                            this.f100991h.cancel();
                            io.reactivex.internal.util.c cVar3 = this.f100987d;
                            cVar3.getClass();
                            io.reactivex.internal.util.k.a(cVar3, th);
                            io.reactivex.internal.util.c cVar4 = this.f100987d;
                            cVar4.getClass();
                            this.f100984a.onError(io.reactivex.internal.util.k.c(cVar4));
                            return;
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.f100990g.clear();
        }

        void b() {
            this.f100992i = false;
            a();
        }

        void c(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100987d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f100986c != io.reactivex.internal.util.j.IMMEDIATE) {
                this.f100992i = false;
                a();
                return;
            }
            this.f100991h.cancel();
            io.reactivex.internal.util.c cVar2 = this.f100987d;
            cVar2.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f100984a.onError(thC);
            }
            if (getAndIncrement() == 0) {
                this.f100990g.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100994k = true;
            this.f100991h.cancel();
            C1097a c1097a = this.f100988e;
            c1097a.getClass();
            io.reactivex.internal.disposables.d.a(c1097a);
            if (getAndIncrement() == 0) {
                this.f100990g.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100994k;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100993j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100987d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f100986c != io.reactivex.internal.util.j.IMMEDIATE) {
                this.f100993j = true;
                a();
                return;
            }
            C1097a c1097a = this.f100988e;
            c1097a.getClass();
            io.reactivex.internal.disposables.d.a(c1097a);
            io.reactivex.internal.util.c cVar2 = this.f100987d;
            cVar2.getClass();
            Throwable thC = io.reactivex.internal.util.k.c(cVar2);
            if (thC != io.reactivex.internal.util.k.f103352a) {
                this.f100984a.onError(thC);
            }
            if (getAndIncrement() == 0) {
                this.f100990g.clear();
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100990g.offer(t10)) {
                a();
            } else {
                this.f100991h.cancel();
                onError(new MissingBackpressureException("Queue full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100991h, wVar)) {
                this.f100991h = wVar;
                this.f100984a.onSubscribe(this);
                wVar.request(this.f100989f);
            }
        }
    }

    public c(io.reactivex.l<T> lVar, qb.o<? super T, ? extends io.reactivex.i> oVar, io.reactivex.internal.util.j jVar, int i10) {
        this.f100979a = lVar;
        this.f100980b = oVar;
        this.f100981c = jVar;
        this.f100982d = i10;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        this.f100979a.subscribe((io.reactivex.q) new a(fVar, this.f100980b, this.f100981c, this.f100982d));
    }
}