package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableOnBackpressureBufferStrategy.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m2<T> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f99735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.a f99736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.a f99737d;

    /* JADX INFO: compiled from: FlowableOnBackpressureBufferStrategy.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f99738a;

        static {
            int[] iArr = new int[io.reactivex.a.values().length];
            f99738a = iArr;
            try {
                iArr[io.reactivex.a.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f99738a[io.reactivex.a.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: FlowableOnBackpressureBufferStrategy.java */
    static final class b<T> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f99739k = 3240706908776709697L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99740a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.a f99741b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.a f99742c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final long f99743d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99744e = new AtomicLong();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Deque<T> f99745f = new ArrayDeque();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f99746g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f99747h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f99748i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f99749j;

        b(org.reactivestreams.v<? super T> vVar, qb.a aVar, io.reactivex.a aVar2, long j10) {
            this.f99740a = vVar;
            this.f99741b = aVar;
            this.f99742c = aVar2;
            this.f99743d = j10;
        }

        void a(Deque<T> deque) {
            synchronized (deque) {
                deque.clear();
            }
        }

        void b() {
            boolean zIsEmpty;
            T tPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Deque<T> deque = this.f99745f;
            org.reactivestreams.v<? super T> vVar = this.f99740a;
            int iAddAndGet = 1;
            do {
                long j10 = this.f99744e.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f99747h) {
                        a(deque);
                        return;
                    }
                    boolean z10 = this.f99748i;
                    synchronized (deque) {
                        tPoll = deque.poll();
                    }
                    boolean z11 = tPoll == null;
                    if (z10) {
                        Throwable th = this.f99749j;
                        if (th != null) {
                            a(deque);
                            vVar.onError(th);
                            return;
                        } else if (z11) {
                            vVar.onComplete();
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
                    if (this.f99747h) {
                        a(deque);
                        return;
                    }
                    boolean z12 = this.f99748i;
                    synchronized (deque) {
                        zIsEmpty = deque.isEmpty();
                    }
                    if (z12) {
                        Throwable th2 = this.f99749j;
                        if (th2 != null) {
                            a(deque);
                            vVar.onError(th2);
                            return;
                        } else if (zIsEmpty) {
                            vVar.onComplete();
                            return;
                        }
                    }
                }
                if (j11 != 0) {
                    io.reactivex.internal.util.d.e(this.f99744e, j11);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99747h = true;
            this.f99746g.cancel();
            if (getAndIncrement() == 0) {
                a(this.f99745f);
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f99748i = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99748i) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99749j = th;
            this.f99748i = true;
            b();
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            boolean z10;
            boolean z11;
            if (this.f99748i) {
                return;
            }
            Deque<T> deque = this.f99745f;
            synchronized (deque) {
                try {
                    z10 = false;
                    if (deque.size() == this.f99743d) {
                        int i10 = a.f99738a[this.f99742c.ordinal()];
                        z11 = true;
                        if (i10 == 1) {
                            deque.pollLast();
                            deque.offer(t10);
                        } else if (i10 == 2) {
                            deque.poll();
                            deque.offer(t10);
                        }
                        z11 = false;
                        z10 = true;
                    } else {
                        deque.offer(t10);
                        z11 = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z10) {
                if (!z11) {
                    b();
                    return;
                } else {
                    this.f99746g.cancel();
                    onError(new MissingBackpressureException());
                    return;
                }
            }
            qb.a aVar = this.f99741b;
            if (aVar != null) {
                try {
                    aVar.run();
                } catch (Throwable th2) {
                    io.reactivex.exceptions.a.b(th2);
                    this.f99746g.cancel();
                    onError(th2);
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99746g, wVar)) {
                this.f99746g = wVar;
                this.f99740a.onSubscribe(this);
                wVar.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f99744e, j10);
                b();
            }
        }
    }

    public m2(io.reactivex.l<T> lVar, long j10, qb.a aVar, io.reactivex.a aVar2) {
        super(lVar);
        this.f99735b = j10;
        this.f99736c = aVar;
        this.f99737d = aVar2;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f99736c, this.f99737d, this.f99735b));
    }
}