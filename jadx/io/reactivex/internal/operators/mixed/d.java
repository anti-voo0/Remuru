package io.reactivex.internal.operators.mixed;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.y;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FlowableConcatMapMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f100998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends y<? extends R>> f100999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f101000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101001d;

    /* JADX INFO: compiled from: FlowableConcatMapMaybe.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, w {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f101002p = -9140123220065488293L;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f101003q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f101004r = 1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final int f101005s = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f101006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends y<? extends R>> f101007b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101008c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f101009d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f101010e = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final C1098a<R> f101011f = new C1098a<>(this);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final rb.n<T> f101012g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.util.j f101013h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        w f101014i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f101015j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f101016k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f101017l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f101018m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        R f101019n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        volatile int f101020o;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableConcatMapMaybe.java */
        static final class C1098a<R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<R> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101021b = -3051469169682093892L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101022a;

            C1098a(a<?, R> aVar) {
                this.f101022a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f101022a.b();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f101022a.c(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(R r10) {
                this.f101022a.d(r10);
            }
        }

        a(v<? super R> vVar, qb.o<? super T, ? extends y<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
            this.f101006a = vVar;
            this.f101007b = oVar;
            this.f101008c = i10;
            this.f101013h = jVar;
            this.f101012g = new io.reactivex.internal.queue.b(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
        
            r2.clear();
            r15.f101019n = null;
            r0.onError(io.reactivex.internal.util.k.c(r3));
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0043, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            v<? super R> vVar = this.f101006a;
            io.reactivex.internal.util.j jVar = this.f101013h;
            rb.n<T> nVar = this.f101012g;
            io.reactivex.internal.util.c cVar = this.f101010e;
            AtomicLong atomicLong = this.f101009d;
            int i10 = this.f101008c;
            int i11 = i10 - (i10 >> 1);
            int iAddAndGet = 1;
            while (true) {
                if (!this.f101016k) {
                    int i12 = this.f101020o;
                    if (cVar.get() != null && (jVar == io.reactivex.internal.util.j.IMMEDIATE || (jVar == io.reactivex.internal.util.j.BOUNDARY && i12 == 0))) {
                        break;
                    }
                    if (i12 == 0) {
                        boolean z10 = this.f101015j;
                        T tPoll = nVar.poll();
                        boolean z11 = tPoll == null;
                        if (z10 && z11) {
                            Throwable thC = io.reactivex.internal.util.k.c(cVar);
                            if (thC == null) {
                                vVar.onComplete();
                                return;
                            } else {
                                vVar.onError(thC);
                                return;
                            }
                        }
                        if (!z11) {
                            int i13 = this.f101018m + 1;
                            if (i13 == i11) {
                                this.f101018m = 0;
                                this.f101014i.request(i11);
                            } else {
                                this.f101018m = i13;
                            }
                            try {
                                y<? extends R> yVarApply = this.f101007b.apply(tPoll);
                                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                                y<? extends R> yVar = yVarApply;
                                this.f101020o = 1;
                                yVar.subscribe(this.f101011f);
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                this.f101014i.cancel();
                                nVar.clear();
                                io.reactivex.internal.util.k.a(cVar, th);
                                vVar.onError(io.reactivex.internal.util.k.c(cVar));
                                return;
                            }
                        }
                    } else if (i12 == 2) {
                        long j10 = this.f101017l;
                        if (j10 != atomicLong.get()) {
                            R r10 = this.f101019n;
                            this.f101019n = null;
                            vVar.onNext(r10);
                            this.f101017l = j10 + 1;
                            this.f101020o = 0;
                        }
                    }
                } else {
                    nVar.clear();
                    this.f101019n = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void b() {
            this.f101020o = 0;
            a();
        }

        void c(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101010e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101013h != io.reactivex.internal.util.j.END) {
                this.f101014i.cancel();
            }
            this.f101020o = 0;
            a();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f101016k = true;
            this.f101014i.cancel();
            C1098a<R> c1098a = this.f101011f;
            c1098a.getClass();
            io.reactivex.internal.disposables.d.a(c1098a);
            if (getAndIncrement() == 0) {
                this.f101012g.clear();
                this.f101019n = null;
            }
        }

        void d(R r10) {
            this.f101019n = r10;
            this.f101020o = 2;
            a();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101015j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101010e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101013h == io.reactivex.internal.util.j.IMMEDIATE) {
                C1098a<R> c1098a = this.f101011f;
                c1098a.getClass();
                io.reactivex.internal.disposables.d.a(c1098a);
            }
            this.f101015j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f101012g.offer(t10)) {
                a();
            } else {
                this.f101014i.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f101014i, wVar)) {
                this.f101014i = wVar;
                this.f101006a.onSubscribe(this);
                wVar.request(this.f101008c);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f101009d, j10);
            a();
        }
    }

    public d(io.reactivex.l<T> lVar, qb.o<? super T, ? extends y<? extends R>> oVar, io.reactivex.internal.util.j jVar, int i10) {
        this.f100998a = lVar;
        this.f100999b = oVar;
        this.f101000c = jVar;
        this.f101001d = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super R> vVar) {
        this.f100998a.subscribe((io.reactivex.q) new a(vVar, this.f100999b, this.f101001d, this.f101000c));
    }
}