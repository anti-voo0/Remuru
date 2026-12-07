package io.reactivex.internal.operators.maybe;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: MaybeMergeArray.java */
/* JADX INFO: loaded from: classes7.dex */
public final class x0<T> extends io.reactivex.l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<? extends T>[] f100934a;

    /* JADX INFO: compiled from: MaybeMergeArray.java */
    static final class a<T> extends ConcurrentLinkedQueue<T> implements d<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100935c = -4025173261791142821L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f100936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicInteger f100937b = new AtomicInteger();

        a() {
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public void c() {
            poll();
        }

        @Override // rb.o
        public boolean f(T t10, T t11) {
            throw new UnsupportedOperationException();
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public int i() {
            return this.f100936a;
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public int j() {
            return this.f100937b.get();
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, rb.o
        public boolean offer(T t10) {
            this.f100937b.getAndIncrement();
            return super.offer(t10);
        }

        @Override // java.util.concurrent.ConcurrentLinkedQueue, java.util.Queue, io.reactivex.internal.operators.maybe.x0.d, rb.o
        @pb.g
        public T poll() {
            T t10 = (T) super.poll();
            if (t10 != null) {
                this.f100936a++;
            }
            return t10;
        }
    }

    /* JADX INFO: compiled from: MaybeMergeArray.java */
    static final class b<T> extends io.reactivex.internal.subscriptions.c<T> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f100938k = -660395290758764731L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f100939b;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final d<Object> f100942e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f100944g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f100945h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f100946i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        long f100947j;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.disposables.b f100940c = new io.reactivex.disposables.b();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicLong f100941d = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.util.c f100943f = new io.reactivex.internal.util.c();

        b(org.reactivestreams.v<? super T> vVar, int i10, d<Object> dVar) {
            this.f100939b = vVar;
            this.f100944g = i10;
            this.f100942e = dVar;
        }

        void b() {
            if (getAndIncrement() != 0) {
                return;
            }
            if (this.f100946i) {
                d();
            } else {
                g();
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            if (this.f100945h) {
                return;
            }
            this.f100945h = true;
            this.f100940c.dispose();
            if (getAndIncrement() == 0) {
                this.f100942e.clear();
            }
        }

        @Override // rb.o
        public void clear() {
            this.f100942e.clear();
        }

        void d() {
            org.reactivestreams.v<? super T> vVar = this.f100939b;
            d<Object> dVar = this.f100942e;
            int iAddAndGet = 1;
            while (!this.f100945h) {
                Throwable th = this.f100943f.get();
                if (th != null) {
                    dVar.clear();
                    vVar.onError(th);
                    return;
                }
                boolean z10 = dVar.j() == this.f100944g;
                if (!dVar.isEmpty()) {
                    vVar.onNext(null);
                }
                if (z10) {
                    vVar.onComplete();
                    return;
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            dVar.clear();
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f100946i = true;
            return 2;
        }

        void g() {
            org.reactivestreams.v<? super T> vVar = this.f100939b;
            d<Object> dVar = this.f100942e;
            long j10 = this.f100947j;
            int iAddAndGet = 1;
            do {
                long j11 = this.f100941d.get();
                while (j10 != j11) {
                    if (this.f100945h) {
                        dVar.clear();
                        return;
                    }
                    if (this.f100943f.get() != null) {
                        dVar.clear();
                        io.reactivex.internal.util.c cVar = this.f100943f;
                        io.reactivex.internal.operators.flowable.n.a(cVar, cVar, vVar);
                        return;
                    } else {
                        if (dVar.i() == this.f100944g) {
                            vVar.onComplete();
                            return;
                        }
                        Object objPoll = dVar.poll();
                        if (objPoll == null) {
                            break;
                        } else if (objPoll != io.reactivex.internal.util.q.COMPLETE) {
                            vVar.onNext(objPoll);
                            j10++;
                        }
                    }
                }
                if (j10 == j11) {
                    if (this.f100943f.get() != null) {
                        dVar.clear();
                        io.reactivex.internal.util.c cVar2 = this.f100943f;
                        io.reactivex.internal.operators.flowable.n.a(cVar2, cVar2, vVar);
                        return;
                    } else {
                        while (dVar.peek() == io.reactivex.internal.util.q.COMPLETE) {
                            dVar.c();
                        }
                        if (dVar.i() == this.f100944g) {
                            vVar.onComplete();
                            return;
                        }
                    }
                }
                this.f100947j = j10;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        boolean h() {
            return this.f100945h;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100942e.isEmpty();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100942e.offer(io.reactivex.internal.util.q.COMPLETE);
            b();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f100943f;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f100940c.dispose();
            this.f100942e.offer(io.reactivex.internal.util.q.COMPLETE);
            b();
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f100940c.c(cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100942e.offer(t10);
            b();
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            T t10;
            do {
                t10 = (T) this.f100942e.poll();
            } while (t10 == io.reactivex.internal.util.q.COMPLETE);
            return t10;
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f100941d, j10);
                b();
            }
        }
    }

    /* JADX INFO: compiled from: MaybeMergeArray.java */
    static final class c<T> extends AtomicReferenceArray<T> implements d<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100948c = -7969063454040569579L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicInteger f100949a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f100950b;

        c(int i10) {
            super(i10);
            this.f100949a = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public void c() {
            int i10 = this.f100950b;
            lazySet(i10, null);
            this.f100950b = i10 + 1;
        }

        @Override // rb.o
        public void clear() {
            while (poll() != null && !isEmpty()) {
            }
        }

        @Override // rb.o
        public boolean f(T t10, T t11) {
            throw new UnsupportedOperationException();
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public int i() {
            return this.f100950b;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f100950b == this.f100949a.get();
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public int j() {
            return this.f100949a.get();
        }

        @Override // rb.o
        public boolean offer(T t10) {
            io.reactivex.internal.functions.b.g(t10, "value is null");
            int andIncrement = this.f100949a.getAndIncrement();
            if (andIncrement >= length()) {
                return false;
            }
            lazySet(andIncrement, t10);
            return true;
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d
        public T peek() {
            int i10 = this.f100950b;
            if (i10 == length()) {
                return null;
            }
            return get(i10);
        }

        @Override // io.reactivex.internal.operators.maybe.x0.d, java.util.Queue, rb.o
        @pb.g
        public T poll() {
            int i10 = this.f100950b;
            if (i10 == length()) {
                return null;
            }
            AtomicInteger atomicInteger = this.f100949a;
            do {
                T t10 = get(i10);
                if (t10 != null) {
                    this.f100950b = i10 + 1;
                    lazySet(i10, null);
                    return t10;
                }
            } while (atomicInteger.get() != i10);
            return null;
        }
    }

    /* JADX INFO: compiled from: MaybeMergeArray.java */
    interface d<T> extends rb.o<T> {
        void c();

        int i();

        int j();

        T peek();

        @Override // java.util.Queue, io.reactivex.internal.operators.maybe.x0.d, rb.o
        @pb.g
        T poll();
    }

    public x0(io.reactivex.y<? extends T>[] yVarArr) {
        this.f100934a = yVarArr;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        io.reactivex.y[] yVarArr = this.f100934a;
        int length = yVarArr.length;
        b bVar = new b(vVar, length, length <= io.reactivex.l.bufferSize() ? new c(length) : new a());
        vVar.onSubscribe(bVar);
        io.reactivex.internal.util.c cVar = bVar.f100943f;
        for (io.reactivex.y yVar : yVarArr) {
            if (bVar.f100945h || cVar.get() != null) {
                return;
            }
            yVar.subscribe(bVar);
        }
    }
}