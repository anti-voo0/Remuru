package io.reactivex.internal.operators.mixed;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.n0;
import io.reactivex.q0;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: FlowableConcatMapSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e<T, R> extends io.reactivex.l<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.l<T> f101023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends q0<? extends R>> f101024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.internal.util.j f101025c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101026d;

    /* JADX INFO: compiled from: FlowableConcatMapSingle.java */
    static final class a<T, R> extends AtomicInteger implements io.reactivex.q<T>, w {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final long f101027p = -9140123220065488293L;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        static final int f101028q = 0;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        static final int f101029r = 1;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        static final int f101030s = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super R> f101031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends q0<? extends R>> f101032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f101034d = new AtomicLong();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.util.c f101035e = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final C1099a<R> f101036f = new C1099a<>(this);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final rb.n<T> f101037g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final io.reactivex.internal.util.j f101038h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        w f101039i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f101040j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        volatile boolean f101041k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f101042l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f101043m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        R f101044n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        volatile int f101045o;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.mixed.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableConcatMapSingle.java */
        static final class C1099a<R> extends AtomicReference<io.reactivex.disposables.c> implements n0<R> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101046b = -3051469169682093892L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, R> f101047a;

            C1099a(a<?, R> aVar) {
                this.f101047a = aVar;
            }

            void a() {
                io.reactivex.internal.disposables.d.a(this);
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f101047a.b(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.c(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(R r10) {
                this.f101047a.c(r10);
            }
        }

        a(v<? super R> vVar, qb.o<? super T, ? extends q0<? extends R>> oVar, int i10, io.reactivex.internal.util.j jVar) {
            this.f101031a = vVar;
            this.f101032b = oVar;
            this.f101033c = i10;
            this.f101038h = jVar;
            this.f101037g = new io.reactivex.internal.queue.b(i10);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
        
            r2.clear();
            r15.f101044n = null;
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
            v<? super R> vVar = this.f101031a;
            io.reactivex.internal.util.j jVar = this.f101038h;
            rb.n<T> nVar = this.f101037g;
            io.reactivex.internal.util.c cVar = this.f101035e;
            AtomicLong atomicLong = this.f101034d;
            int i10 = this.f101033c;
            int i11 = i10 - (i10 >> 1);
            int iAddAndGet = 1;
            while (true) {
                if (!this.f101041k) {
                    int i12 = this.f101045o;
                    if (cVar.get() != null && (jVar == io.reactivex.internal.util.j.IMMEDIATE || (jVar == io.reactivex.internal.util.j.BOUNDARY && i12 == 0))) {
                        break;
                    }
                    if (i12 == 0) {
                        boolean z10 = this.f101040j;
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
                            int i13 = this.f101043m + 1;
                            if (i13 == i11) {
                                this.f101043m = 0;
                                this.f101039i.request(i11);
                            } else {
                                this.f101043m = i13;
                            }
                            try {
                                q0<? extends R> q0VarApply = this.f101032b.apply(tPoll);
                                io.reactivex.internal.functions.b.g(q0VarApply, "The mapper returned a null SingleSource");
                                q0<? extends R> q0Var = q0VarApply;
                                this.f101045o = 1;
                                q0Var.subscribe(this.f101036f);
                            } catch (Throwable th) {
                                io.reactivex.exceptions.a.b(th);
                                this.f101039i.cancel();
                                nVar.clear();
                                io.reactivex.internal.util.k.a(cVar, th);
                                vVar.onError(io.reactivex.internal.util.k.c(cVar));
                                return;
                            }
                        }
                    } else if (i12 == 2) {
                        long j10 = this.f101042l;
                        if (j10 != atomicLong.get()) {
                            R r10 = this.f101044n;
                            this.f101044n = null;
                            vVar.onNext(r10);
                            this.f101042l = j10 + 1;
                            this.f101045o = 0;
                        }
                    }
                } else {
                    nVar.clear();
                    this.f101044n = null;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        void b(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101035e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101038h != io.reactivex.internal.util.j.END) {
                this.f101039i.cancel();
            }
            this.f101045o = 0;
            a();
        }

        void c(R r10) {
            this.f101044n = r10;
            this.f101045o = 2;
            a();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f101041k = true;
            this.f101039i.cancel();
            C1099a<R> c1099a = this.f101036f;
            c1099a.getClass();
            io.reactivex.internal.disposables.d.a(c1099a);
            if (getAndIncrement() == 0) {
                this.f101037g.clear();
                this.f101044n = null;
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f101040j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101035e;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (this.f101038h == io.reactivex.internal.util.j.IMMEDIATE) {
                C1099a<R> c1099a = this.f101036f;
                c1099a.getClass();
                io.reactivex.internal.disposables.d.a(c1099a);
            }
            this.f101040j = true;
            a();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f101037g.offer(t10)) {
                a();
            } else {
                this.f101039i.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f101039i, wVar)) {
                this.f101039i = wVar;
                this.f101031a.onSubscribe(this);
                wVar.request(this.f101033c);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.util.d.a(this.f101034d, j10);
            a();
        }
    }

    public e(io.reactivex.l<T> lVar, qb.o<? super T, ? extends q0<? extends R>> oVar, io.reactivex.internal.util.j jVar, int i10) {
        this.f101023a = lVar;
        this.f101024b = oVar;
        this.f101025c = jVar;
        this.f101026d = i10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super R> vVar) {
        this.f101023a.subscribe((io.reactivex.q) new a(vVar, this.f101024b, this.f101026d, this.f101025c));
    }
}