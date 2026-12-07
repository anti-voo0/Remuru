package io.reactivex.internal.operators.flowable;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableWindow.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v4<T> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.l<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f100326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f100327d;

    /* JADX INFO: compiled from: FlowableWindow.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f100328h = -2365647875069161133L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.l<T>> f100329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100330b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicBoolean f100331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f100332d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        long f100333e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        org.reactivestreams.w f100334f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.processors.h<T> f100335g;

        a(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, long j10, int i10) {
            super(1);
            this.f100329a = vVar;
            this.f100330b = j10;
            this.f100331c = new AtomicBoolean();
            this.f100332d = i10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100331c.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.processors.h<T> hVar = this.f100335g;
            if (hVar != null) {
                this.f100335g = null;
                hVar.onComplete();
            }
            this.f100329a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.processors.h<T> hVar = this.f100335g;
            if (hVar != null) {
                this.f100335g = null;
                hVar.onError(th);
            }
            this.f100329a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = this.f100333e;
            io.reactivex.processors.h<T> hVarL = this.f100335g;
            if (j10 == 0) {
                getAndIncrement();
                hVarL = io.reactivex.processors.h.l(this.f100332d, this);
                this.f100335g = hVarL;
                this.f100329a.onNext(hVarL);
            }
            long j11 = j10 + 1;
            hVarL.onNext(t10);
            if (j11 != this.f100330b) {
                this.f100333e = j11;
                return;
            }
            this.f100333e = 0L;
            this.f100335g = null;
            hVarL.onComplete();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100334f, wVar)) {
                this.f100334f = wVar;
                this.f100329a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                this.f100334f.request(io.reactivex.internal.util.d.d(this.f100330b, j10));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f100334f.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableWindow.java */
    static final class b<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f100336q = 2428527070996323976L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.l<T>> f100337a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.queue.c<io.reactivex.processors.h<T>> f100338b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f100339c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f100340d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final ArrayDeque<io.reactivex.processors.h<T>> f100341e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicBoolean f100342f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final AtomicBoolean f100343g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicLong f100344h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final AtomicInteger f100345i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final int f100346j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f100347k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        long f100348l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        org.reactivestreams.w f100349m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        volatile boolean f100350n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Throwable f100351o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        volatile boolean f100352p;

        b(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, long j10, long j11, int i10) {
            super(1);
            this.f100337a = vVar;
            this.f100339c = j10;
            this.f100340d = j11;
            this.f100338b = new io.reactivex.internal.queue.c<>(i10);
            this.f100341e = new ArrayDeque<>();
            this.f100342f = new AtomicBoolean();
            this.f100343g = new AtomicBoolean();
            this.f100344h = new AtomicLong();
            this.f100345i = new AtomicInteger();
            this.f100346j = i10;
        }

        boolean a(boolean z10, boolean z11, org.reactivestreams.v<?> vVar, io.reactivex.internal.queue.c<?> cVar) {
            if (this.f100352p) {
                cVar.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th = this.f100351o;
            if (th != null) {
                cVar.clear();
                vVar.onError(th);
                return true;
            }
            if (!z11) {
                return false;
            }
            vVar.onComplete();
            return true;
        }

        void b() {
            if (this.f100345i.getAndIncrement() != 0) {
                return;
            }
            org.reactivestreams.v<? super io.reactivex.l<T>> vVar = this.f100337a;
            io.reactivex.internal.queue.c<io.reactivex.processors.h<T>> cVar = this.f100338b;
            int iAddAndGet = 1;
            do {
                long j10 = this.f100344h.get();
                long j11 = 0;
                while (j11 != j10) {
                    boolean z10 = this.f100350n;
                    io.reactivex.processors.h<T> hVarPoll = cVar.poll();
                    boolean z11 = hVarPoll == null;
                    if (a(z10, z11, vVar, cVar)) {
                        return;
                    }
                    if (z11) {
                        break;
                    }
                    vVar.onNext(hVarPoll);
                    j11++;
                }
                if (j11 == j10 && a(this.f100350n, cVar.isEmpty(), vVar, cVar)) {
                    return;
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f100344h.addAndGet(-j11);
                }
                iAddAndGet = this.f100345i.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f100352p = true;
            if (this.f100342f.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f100350n) {
                return;
            }
            Iterator<io.reactivex.processors.h<T>> it = this.f100341e.iterator();
            while (it.hasNext()) {
                it.next().onComplete();
            }
            this.f100341e.clear();
            this.f100350n = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f100350n) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            Iterator<io.reactivex.processors.h<T>> it = this.f100341e.iterator();
            while (it.hasNext()) {
                it.next().onError(th);
            }
            this.f100341e.clear();
            this.f100351o = th;
            this.f100350n = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f100350n) {
                return;
            }
            long j10 = this.f100347k;
            if (j10 == 0 && !this.f100352p) {
                getAndIncrement();
                io.reactivex.processors.h<T> hVarL = io.reactivex.processors.h.l(this.f100346j, this);
                this.f100341e.offer(hVarL);
                this.f100338b.offer(hVarL);
                b();
            }
            long j11 = j10 + 1;
            Iterator<io.reactivex.processors.h<T>> it = this.f100341e.iterator();
            while (it.hasNext()) {
                it.next().onNext(t10);
            }
            long j12 = this.f100348l + 1;
            if (j12 == this.f100339c) {
                this.f100348l = j12 - this.f100340d;
                io.reactivex.processors.h<T> hVarPoll = this.f100341e.poll();
                if (hVarPoll != null) {
                    hVarPoll.onComplete();
                }
            } else {
                this.f100348l = j12;
            }
            if (j11 == this.f100340d) {
                this.f100347k = 0L;
            } else {
                this.f100347k = j11;
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100349m, wVar)) {
                this.f100349m = wVar;
                this.f100337a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100344h, j10);
                if (this.f100343g.get() || !this.f100343g.compareAndSet(false, true)) {
                    this.f100349m.request(io.reactivex.internal.util.d.d(this.f100340d, j10));
                } else {
                    this.f100349m.request(io.reactivex.internal.util.d.c(this.f100339c, io.reactivex.internal.util.d.d(this.f100340d, j10 - 1)));
                }
                b();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f100349m.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableWindow.java */
    static final class c<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f100353j = -8792836352386833856L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super io.reactivex.l<T>> f100354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f100355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f100356c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f100357d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicBoolean f100358e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f100359f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f100360g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.reactivestreams.w f100361h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        io.reactivex.processors.h<T> f100362i;

        c(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, long j10, long j11, int i10) {
            super(1);
            this.f100354a = vVar;
            this.f100355b = j10;
            this.f100356c = j11;
            this.f100357d = new AtomicBoolean();
            this.f100358e = new AtomicBoolean();
            this.f100359f = i10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100357d.compareAndSet(false, true)) {
                run();
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            io.reactivex.processors.h<T> hVar = this.f100362i;
            if (hVar != null) {
                this.f100362i = null;
                hVar.onComplete();
            }
            this.f100354a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            io.reactivex.processors.h<T> hVar = this.f100362i;
            if (hVar != null) {
                this.f100362i = null;
                hVar.onError(th);
            }
            this.f100354a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = this.f100360g;
            io.reactivex.processors.h<T> hVarL = this.f100362i;
            if (j10 == 0) {
                getAndIncrement();
                hVarL = io.reactivex.processors.h.l(this.f100359f, this);
                this.f100362i = hVarL;
                this.f100354a.onNext(hVarL);
            }
            long j11 = j10 + 1;
            if (hVarL != null) {
                hVarL.onNext(t10);
            }
            if (j11 == this.f100355b) {
                this.f100362i = null;
                hVarL.onComplete();
            }
            if (j11 == this.f100356c) {
                this.f100360g = 0L;
            } else {
                this.f100360g = j11;
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f100361h, wVar)) {
                this.f100361h = wVar;
                this.f100354a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                if (this.f100358e.get() || !this.f100358e.compareAndSet(false, true)) {
                    this.f100361h.request(io.reactivex.internal.util.d.d(this.f100356c, j10));
                } else {
                    this.f100361h.request(io.reactivex.internal.util.d.c(io.reactivex.internal.util.d.d(this.f100355b, j10), io.reactivex.internal.util.d.d(this.f100356c - this.f100355b, j10 - 1)));
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (decrementAndGet() == 0) {
                this.f100361h.cancel();
            }
        }
    }

    public v4(io.reactivex.l<T> lVar, long j10, long j11, int i10) {
        super(lVar);
        this.f100325b = j10;
        this.f100326c = j11;
        this.f100327d = i10;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super io.reactivex.l<T>> vVar) {
        long j10 = this.f100326c;
        long j11 = this.f100325b;
        if (j10 == j11) {
            this.f98956a.subscribe((io.reactivex.q) new a(vVar, this.f100325b, this.f100327d));
        } else if (j10 > j11) {
            this.f98956a.subscribe((io.reactivex.q) new c(vVar, this.f100325b, this.f100326c, this.f100327d));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f100325b, this.f100326c, this.f100327d));
        }
    }
}