package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableCreate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g0<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.o<T> f99310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.b f99311b;

    /* JADX INFO: compiled from: FlowableCreate.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f99312a;

        static {
            int[] iArr = new int[io.reactivex.b.values().length];
            f99312a = iArr;
            try {
                iArr[io.reactivex.b.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f99312a[io.reactivex.b.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f99312a[io.reactivex.b.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f99312a[io.reactivex.b.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static abstract class b<T> extends AtomicLong implements io.reactivex.n<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f99313c = 7326289992464377023L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f99315b = new io.reactivex.internal.disposables.h();

        b(org.reactivestreams.v<? super T> vVar) {
            this.f99314a = vVar;
        }

        @Override // io.reactivex.n
        public final void a(qb.f fVar) {
            c(new io.reactivex.internal.disposables.b(fVar));
        }

        @Override // io.reactivex.n
        public boolean b(Throwable th) {
            return e(th);
        }

        @Override // io.reactivex.n
        public final void c(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.h hVar = this.f99315b;
            hVar.getClass();
            io.reactivex.internal.disposables.d.e(hVar, cVar);
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            io.reactivex.internal.disposables.h hVar = this.f99315b;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            g();
        }

        protected void d() {
            if (this.f99315b.isDisposed()) {
                return;
            }
            try {
                this.f99314a.onComplete();
            } finally {
                io.reactivex.internal.disposables.h hVar = this.f99315b;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
            }
        }

        protected boolean e(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (this.f99315b.isDisposed()) {
                return false;
            }
            try {
                this.f99314a.onError(th);
                io.reactivex.internal.disposables.h hVar = this.f99315b;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                return true;
            } catch (Throwable th2) {
                io.reactivex.internal.disposables.h hVar2 = this.f99315b;
                hVar2.getClass();
                io.reactivex.internal.disposables.d.a(hVar2);
                throw th2;
            }
        }

        void f() {
        }

        void g() {
        }

        @Override // io.reactivex.n
        public final boolean isCancelled() {
            return this.f99315b.isDisposed();
        }

        @Override // io.reactivex.k
        public void onComplete() {
            d();
        }

        @Override // io.reactivex.k
        public final void onError(Throwable th) {
            if (b(th)) {
                return;
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this, j10);
                f();
            }
        }

        @Override // io.reactivex.n
        public final long requested() {
            return get();
        }

        @Override // io.reactivex.n
        public final io.reactivex.n<T> serialize() {
            return new i(this);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static final class c<T> extends b<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99316h = 2427151001689639875L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.queue.c<T> f99317d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f99318e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f99319f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicInteger f99320g;

        c(org.reactivestreams.v<? super T> vVar, int i10) {
            super(vVar);
            this.f99317d = new io.reactivex.internal.queue.c<>(i10);
            this.f99320g = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b, io.reactivex.n
        public boolean b(Throwable th) {
            if (this.f99319f || this.f99315b.isDisposed()) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.f99318e = th;
            this.f99319f = true;
            h();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b
        void f() {
            h();
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b
        void g() {
            if (this.f99320g.getAndIncrement() == 0) {
                this.f99317d.clear();
            }
        }

        void h() {
            if (this.f99320g.getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f99314a;
            io.reactivex.internal.queue.c<T> cVar = this.f99317d;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f99315b.isDisposed()) {
                        cVar.clear();
                        return;
                    }
                    boolean z10 = this.f99319f;
                    T tPoll = cVar.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        Throwable th = this.f99318e;
                        if (th != null) {
                            e(th);
                            return;
                        } else {
                            d();
                            return;
                        }
                    }
                    if (z11) {
                        break;
                    }
                    vVar.onNext(tPoll);
                    j11++;
                }
                if (j11 == j10) {
                    if (this.f99315b.isDisposed()) {
                        cVar.clear();
                        return;
                    }
                    boolean z12 = this.f99319f;
                    boolean zIsEmpty = cVar.isEmpty();
                    if (z12 && zIsEmpty) {
                        Throwable th2 = this.f99318e;
                        if (th2 != null) {
                            e(th2);
                            return;
                        } else {
                            d();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    io.reactivex.internal.util.d.e(this, j11);
                }
                iAddAndGet = this.f99320g.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b, io.reactivex.k
        public void onComplete() {
            this.f99319f = true;
            h();
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (this.f99319f || this.f99315b.isDisposed()) {
                return;
            }
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.f99317d.offer(t10);
                h();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static final class d<T> extends h<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99321e = 8360058422307496563L;

        d(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.operators.flowable.g0.h
        void h() {
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static final class e<T> extends h<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99322e = 338953216916120960L;

        e(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.internal.operators.flowable.g0.h
        void h() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static final class f<T> extends b<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f99323h = 4023437720691792495L;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<T> f99324d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Throwable f99325e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f99326f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicInteger f99327g;

        f(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
            this.f99324d = new AtomicReference<>();
            this.f99327g = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b, io.reactivex.n
        public boolean b(Throwable th) {
            if (this.f99326f || this.f99315b.isDisposed()) {
                return false;
            }
            if (th == null) {
                onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.f99325e = th;
            this.f99326f = true;
            h();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b
        void f() {
            h();
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b
        void g() {
            if (this.f99327g.getAndIncrement() == 0) {
                this.f99324d.lazySet(null);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
        
            if (r9 != r5) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
        
            if (r17.f99315b.isDisposed() == false) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x005c, code lost:
        
            r2.lazySet(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
        
            r5 = r17.f99326f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
        
            if (r2.get() != null) goto L36;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0068, code lost:
        
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0069, code lost:
        
            if (r5 == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
        
            if (r12 == false) goto L44;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x006d, code lost:
        
            r1 = r17.f99325e;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x006f, code lost:
        
            if (r1 == null) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x0071, code lost:
        
            e(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0075, code lost:
        
            d();
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x0078, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x007b, code lost:
        
            if (r9 == 0) goto L47;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x007d, code lost:
        
            io.reactivex.internal.util.d.e(r17, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x0080, code lost:
        
            r4 = r17.f99327g.addAndGet(-r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void h() {
            if (this.f99327g.getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super T> vVar = this.f99314a;
            AtomicReference<T> atomicReference = this.f99324d;
            int iAddAndGet = 1;
            do {
                long j10 = get();
                long j11 = 0;
                while (true) {
                    boolean z10 = false;
                    if (j11 == j10) {
                        break;
                    }
                    if (this.f99315b.isDisposed()) {
                        atomicReference.lazySet(null);
                        return;
                    }
                    boolean z11 = this.f99326f;
                    T andSet = atomicReference.getAndSet(null);
                    boolean z12 = andSet == null;
                    if (z11 && z12) {
                        Throwable th = this.f99325e;
                        if (th != null) {
                            e(th);
                            return;
                        } else {
                            d();
                            return;
                        }
                    }
                    if (z12) {
                        break;
                    }
                    vVar.onNext(andSet);
                    j11++;
                }
            } while (iAddAndGet != 0);
        }

        @Override // io.reactivex.internal.operators.flowable.g0.b, io.reactivex.k
        public void onComplete() {
            this.f99326f = true;
            h();
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (this.f99326f || this.f99315b.isDisposed()) {
                return;
            }
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.f99324d.set(t10);
                h();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static final class g<T> extends b<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99328d = 3776720187248809713L;

        g(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            long j10;
            if (this.f99315b.isDisposed()) {
                return;
            }
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            this.f99314a.onNext(t10);
            do {
                j10 = get();
                if (j10 == 0) {
                    return;
                }
            } while (!compareAndSet(j10, j10 - 1));
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static abstract class h<T> extends b<T> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f99329d = 4127754106204442833L;

        h(org.reactivestreams.v<? super T> vVar) {
            super(vVar);
        }

        abstract void h();

        @Override // io.reactivex.k
        public final void onNext(T t10) {
            if (this.f99315b.isDisposed()) {
                return;
            }
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() == 0) {
                h();
            } else {
                this.f99314a.onNext(t10);
                io.reactivex.internal.util.d.e(this, 1L);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableCreate.java */
    static final class i<T> extends AtomicInteger implements io.reactivex.n<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f99330e = 4883307006032401862L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T> f99331a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.util.c f99332b = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final rb.n<T> f99333c = new io.reactivex.internal.queue.c(16);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f99334d;

        i(b<T> bVar) {
            this.f99331a = bVar;
        }

        @Override // io.reactivex.n
        public void a(qb.f fVar) {
            this.f99331a.a(fVar);
        }

        @Override // io.reactivex.n
        public boolean b(Throwable th) {
            if (!this.f99331a.f99315b.isDisposed() && !this.f99334d) {
                if (th == null) {
                    th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
                }
                io.reactivex.internal.util.c cVar = this.f99332b;
                cVar.getClass();
                if (io.reactivex.internal.util.k.a(cVar, th)) {
                    this.f99334d = true;
                    d();
                    return true;
                }
            }
            return false;
        }

        @Override // io.reactivex.n
        public void c(io.reactivex.disposables.c cVar) {
            this.f99331a.c(cVar);
        }

        void d() {
            if (getAndIncrement() == 0) {
                e();
            }
        }

        void e() {
            b<T> bVar = this.f99331a;
            rb.n<T> nVar = this.f99333c;
            io.reactivex.internal.util.c cVar = this.f99332b;
            int iAddAndGet = 1;
            while (!bVar.f99315b.isDisposed()) {
                if (cVar.get() != null) {
                    nVar.clear();
                    bVar.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                boolean z10 = this.f99334d;
                T tPoll = nVar.poll();
                boolean z11 = tPoll == null;
                if (z10 && z11) {
                    bVar.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    bVar.onNext(tPoll);
                }
            }
            nVar.clear();
        }

        @Override // io.reactivex.n
        public boolean isCancelled() {
            return this.f99331a.f99315b.isDisposed();
        }

        @Override // io.reactivex.k
        public void onComplete() {
            if (this.f99331a.f99315b.isDisposed() || this.f99334d) {
                return;
            }
            this.f99334d = true;
            d();
        }

        @Override // io.reactivex.k
        public void onError(Throwable th) {
            if (b(th)) {
                return;
            }
            io.reactivex.plugins.a.Y(th);
        }

        @Override // io.reactivex.k
        public void onNext(T t10) {
            if (this.f99331a.f99315b.isDisposed() || this.f99334d) {
                return;
            }
            if (t10 == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.f99331a.onNext(t10);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                rb.n<T> nVar = this.f99333c;
                synchronized (nVar) {
                    nVar.offer(t10);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            e();
        }

        @Override // io.reactivex.n
        public long requested() {
            return this.f99331a.get();
        }

        @Override // io.reactivex.n
        public io.reactivex.n<T> serialize() {
            return this;
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public String toString() {
            return this.f99331a.toString();
        }
    }

    public g0(io.reactivex.o<T> oVar, io.reactivex.b bVar) {
        this.f99310a = oVar;
        this.f99311b = bVar;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        int i10 = a.f99312a[this.f99311b.ordinal()];
        b cVar = i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? new c(vVar, io.reactivex.l.bufferSize()) : new f(vVar) : new d(vVar) : new e(vVar) : new g(vVar);
        vVar.onSubscribe(cVar);
        try {
            this.f99310a.a(cVar);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            cVar.onError(th);
        }
    }
}