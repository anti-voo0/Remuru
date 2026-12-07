package io.reactivex.processors;

import io.reactivex.internal.subscriptions.j;
import io.reactivex.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: UnicastProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h<T> extends c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.internal.queue.c<T> f103547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final AtomicReference<Runnable> f103548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f103549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile boolean f103550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Throwable f103551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final AtomicReference<v<? super T>> f103552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    volatile boolean f103553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final AtomicBoolean f103554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final io.reactivex.internal.subscriptions.c<T> f103555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final AtomicLong f103556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f103557k;

    /* JADX INFO: compiled from: UnicastProcessor.java */
    final class a extends io.reactivex.internal.subscriptions.c<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f103558c = -4896760517184205454L;

        a() {
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (h.this.f103553g) {
                return;
            }
            h.this.f103553g = true;
            h.this.o();
            h.this.f103552f.lazySet(null);
            if (h.this.f103555i.getAndIncrement() == 0) {
                h.this.f103552f.lazySet(null);
                h hVar = h.this;
                if (hVar.f103557k) {
                    return;
                }
                hVar.f103547a.clear();
            }
        }

        @Override // rb.o
        public void clear() {
            h.this.f103547a.clear();
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            h.this.f103557k = true;
            return 2;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return h.this.f103547a.isEmpty();
        }

        @Override // rb.o
        @pb.g
        public T poll() {
            return h.this.f103547a.poll();
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (j.j(j10)) {
                io.reactivex.internal.util.d.a(h.this.f103556j, j10);
                h.this.p();
            }
        }
    }

    h(int i10, Runnable runnable, boolean z10) {
        io.reactivex.internal.functions.b.h(i10, "capacityHint");
        this.f103547a = new io.reactivex.internal.queue.c<>(i10);
        this.f103548b = new AtomicReference<>(runnable);
        this.f103549c = z10;
        this.f103552f = new AtomicReference<>();
        this.f103554h = new AtomicBoolean();
        this.f103555i = new a();
        this.f103556j = new AtomicLong();
    }

    @pb.f
    @pb.d
    public static <T> h<T> j() {
        return new h<>(l.bufferSize());
    }

    @pb.f
    @pb.d
    public static <T> h<T> k(int i10) {
        return new h<>(i10);
    }

    @pb.f
    @pb.d
    public static <T> h<T> l(int i10, Runnable runnable) {
        io.reactivex.internal.functions.b.g(runnable, "onTerminate");
        return new h<>(i10, runnable, true);
    }

    @pb.f
    @pb.d
    public static <T> h<T> m(int i10, Runnable runnable, boolean z10) {
        io.reactivex.internal.functions.b.g(runnable, "onTerminate");
        return new h<>(i10, runnable, z10);
    }

    @pb.f
    @pb.d
    public static <T> h<T> n(boolean z10) {
        return new h<>(l.bufferSize(), null, z10);
    }

    @Override // io.reactivex.processors.c
    @pb.g
    public Throwable d() {
        if (this.f103550d) {
            return this.f103551e;
        }
        return null;
    }

    @Override // io.reactivex.processors.c
    public boolean e() {
        return this.f103550d && this.f103551e == null;
    }

    @Override // io.reactivex.processors.c
    public boolean f() {
        return this.f103552f.get() != null;
    }

    @Override // io.reactivex.processors.c
    public boolean g() {
        return this.f103550d && this.f103551e != null;
    }

    boolean i(boolean z10, boolean z11, boolean z12, v<? super T> vVar, io.reactivex.internal.queue.c<T> cVar) {
        if (this.f103553g) {
            cVar.clear();
            this.f103552f.lazySet(null);
            return true;
        }
        if (!z11) {
            return false;
        }
        if (z10 && this.f103551e != null) {
            cVar.clear();
            this.f103552f.lazySet(null);
            vVar.onError(this.f103551e);
            return true;
        }
        if (!z12) {
            return false;
        }
        Throwable th = this.f103551e;
        this.f103552f.lazySet(null);
        if (th != null) {
            vVar.onError(th);
        } else {
            vVar.onComplete();
        }
        return true;
    }

    void o() {
        Runnable andSet = this.f103548b.getAndSet(null);
        if (andSet != null) {
            andSet.run();
        }
    }

    @Override // org.reactivestreams.v
    public void onComplete() {
        if (this.f103550d || this.f103553g) {
            return;
        }
        this.f103550d = true;
        o();
        p();
    }

    @Override // org.reactivestreams.v
    public void onError(Throwable th) {
        io.reactivex.internal.functions.b.g(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103550d || this.f103553g) {
            io.reactivex.plugins.a.Y(th);
            return;
        }
        this.f103551e = th;
        this.f103550d = true;
        o();
        p();
    }

    @Override // org.reactivestreams.v
    public void onNext(T t10) {
        io.reactivex.internal.functions.b.g(t10, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.f103550d || this.f103553g) {
            return;
        }
        this.f103547a.offer(t10);
        p();
    }

    @Override // org.reactivestreams.v
    public void onSubscribe(w wVar) {
        if (this.f103550d || this.f103553g) {
            wVar.cancel();
        } else {
            wVar.request(Long.MAX_VALUE);
        }
    }

    void p() {
        if (this.f103555i.getAndIncrement() != 0) {
            return;
        }
        v<? super T> vVar = this.f103552f.get();
        int iAddAndGet = 1;
        while (vVar == null) {
            iAddAndGet = this.f103555i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            } else {
                vVar = this.f103552f.get();
            }
        }
        if (this.f103557k) {
            q(vVar);
        } else {
            r(vVar);
        }
    }

    void q(v<? super T> vVar) {
        io.reactivex.internal.queue.c<T> cVar = this.f103547a;
        boolean z10 = this.f103549c;
        int iAddAndGet = 1;
        while (!this.f103553g) {
            boolean z11 = this.f103550d;
            if (!z10 && z11 && this.f103551e != null) {
                cVar.clear();
                this.f103552f.lazySet(null);
                vVar.onError(this.f103551e);
                return;
            }
            vVar.onNext(null);
            if (z11) {
                this.f103552f.lazySet(null);
                Throwable th = this.f103551e;
                if (th != null) {
                    vVar.onError(th);
                    return;
                } else {
                    vVar.onComplete();
                    return;
                }
            }
            iAddAndGet = this.f103555i.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        this.f103552f.lazySet(null);
    }

    void r(v<? super T> vVar) {
        io.reactivex.internal.queue.c<T> cVar = this.f103547a;
        boolean z10 = !this.f103549c;
        int iAddAndGet = 1;
        do {
            long j10 = this.f103556j.get();
            long j11 = 0;
            while (j10 != j11) {
                boolean z11 = this.f103550d;
                T tPoll = cVar.poll();
                boolean z12 = tPoll == null;
                if (i(z10, z11, z12, vVar, cVar)) {
                    return;
                }
                if (z12) {
                    break;
                }
                vVar.onNext(tPoll);
                j11++;
            }
            if (j10 == j11 && i(z10, this.f103550d, cVar.isEmpty(), vVar, cVar)) {
                return;
            }
            if (j11 != 0 && j10 != Long.MAX_VALUE) {
                this.f103556j.addAndGet(-j11);
            }
            iAddAndGet = this.f103555i.addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.l
    protected void subscribeActual(v<? super T> vVar) {
        if (this.f103554h.get() || !this.f103554h.compareAndSet(false, true)) {
            io.reactivex.internal.subscriptions.g.b(new IllegalStateException("This processor allows only a single Subscriber"), vVar);
            return;
        }
        vVar.onSubscribe(this.f103555i);
        this.f103552f.set(vVar);
        if (this.f103553g) {
            this.f103552f.lazySet(null);
        } else {
            p();
        }
    }

    h(int i10) {
        this(i10, null, true);
    }

    h(int i10, Runnable runnable) {
        this(i10, runnable, true);
    }
}