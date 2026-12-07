package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.schedulers.o;
import io.reactivex.j0;
import io.reactivex.q;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.v;
import org.reactivestreams.w;

/* JADX INFO: compiled from: ParallelRunOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T> extends io.reactivex.parallel.b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.parallel.b<? extends T> f102734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final j0 f102735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f102736c;

    /* JADX INFO: compiled from: ParallelRunOn.java */
    static abstract class a<T> extends AtomicInteger implements q<T>, w, Runnable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f102737k = 9222303586456402150L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f102738a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f102739b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.queue.b<T> f102740c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f102741d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        w f102742e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        volatile boolean f102743f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Throwable f102744g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final AtomicLong f102745h = new AtomicLong();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102746i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f102747j;

        a(int i10, io.reactivex.internal.queue.b<T> bVar, j0.c cVar) {
            this.f102738a = i10;
            this.f102740c = bVar;
            this.f102739b = i10 - (i10 >> 2);
            this.f102741d = cVar;
        }

        final void a() {
            if (getAndIncrement() == 0) {
                this.f102741d.b(this);
            }
        }

        @Override // org.reactivestreams.w
        public final void cancel() {
            if (this.f102746i) {
                return;
            }
            this.f102746i = true;
            this.f102742e.cancel();
            this.f102741d.dispose();
            if (getAndIncrement() == 0) {
                this.f102740c.clear();
            }
        }

        @Override // org.reactivestreams.v
        public final void onComplete() {
            if (this.f102743f) {
                return;
            }
            this.f102743f = true;
            a();
        }

        @Override // org.reactivestreams.v
        public final void onError(Throwable th) {
            if (this.f102743f) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102744g = th;
            this.f102743f = true;
            a();
        }

        @Override // org.reactivestreams.v
        public final void onNext(T t10) {
            if (this.f102743f) {
                return;
            }
            if (this.f102740c.offer(t10)) {
                a();
            } else {
                this.f102742e.cancel();
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }

        @Override // org.reactivestreams.w
        public final void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                io.reactivex.internal.util.d.a(this.f102745h, j10);
                a();
            }
        }
    }

    /* JADX INFO: compiled from: ParallelRunOn.java */
    final class b implements o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final v<? super T>[] f102748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final v<T>[] f102749b;

        b(v<? super T>[] vVarArr, v<T>[] vVarArr2) {
            this.f102748a = vVarArr;
            this.f102749b = vVarArr2;
        }

        @Override // io.reactivex.internal.schedulers.o.a
        public void a(int i10, j0.c cVar) {
            o.this.V(i10, this.f102748a, this.f102749b, cVar);
        }
    }

    /* JADX INFO: compiled from: ParallelRunOn.java */
    static final class c<T> extends a<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f102751m = 1075119423897941642L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final rb.a<? super T> f102752l;

        c(rb.a<? super T> aVar, int i10, io.reactivex.internal.queue.b<T> bVar, j0.c cVar) {
            super(i10, bVar, cVar);
            this.f102752l = aVar;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102742e, wVar)) {
                this.f102742e = wVar;
                this.f102752l.onSubscribe(this);
                wVar.request(this.f102738a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i10 = this.f102747j;
            io.reactivex.internal.queue.b<T> bVar = this.f102740c;
            rb.a<? super T> aVar = this.f102752l;
            int i11 = this.f102739b;
            int iAddAndGet = 1;
            while (true) {
                long j10 = this.f102745h.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f102746i) {
                        bVar.clear();
                        return;
                    }
                    boolean z10 = this.f102743f;
                    if (z10 && (th = this.f102744g) != null) {
                        bVar.clear();
                        aVar.onError(th);
                        this.f102741d.dispose();
                        return;
                    }
                    T tPoll = bVar.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        aVar.onComplete();
                        this.f102741d.dispose();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        if (aVar.tryOnNext(tPoll)) {
                            j11++;
                        }
                        i10++;
                        if (i10 == i11) {
                            this.f102742e.request(i10);
                            i10 = 0;
                        }
                    }
                }
                if (j11 == j10) {
                    if (this.f102746i) {
                        bVar.clear();
                        return;
                    }
                    if (this.f102743f) {
                        Throwable th2 = this.f102744g;
                        if (th2 != null) {
                            bVar.clear();
                            aVar.onError(th2);
                            this.f102741d.dispose();
                            return;
                        } else if (bVar.isEmpty()) {
                            aVar.onComplete();
                            this.f102741d.dispose();
                            return;
                        }
                    }
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f102745h.addAndGet(-j11);
                }
                int i12 = get();
                if (i12 == iAddAndGet) {
                    this.f102747j = i10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i12;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ParallelRunOn.java */
    static final class d<T> extends a<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f102753m = 1075119423897941642L;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final v<? super T> f102754l;

        d(v<? super T> vVar, int i10, io.reactivex.internal.queue.b<T> bVar, j0.c cVar) {
            super(i10, bVar, cVar);
            this.f102754l = vVar;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f102742e, wVar)) {
                this.f102742e = wVar;
                this.f102754l.onSubscribe(this);
                wVar.request(this.f102738a);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            int i10 = this.f102747j;
            io.reactivex.internal.queue.b<T> bVar = this.f102740c;
            v<? super T> vVar = this.f102754l;
            int i11 = this.f102739b;
            int iAddAndGet = 1;
            while (true) {
                long j10 = this.f102745h.get();
                long j11 = 0;
                while (j11 != j10) {
                    if (this.f102746i) {
                        bVar.clear();
                        return;
                    }
                    boolean z10 = this.f102743f;
                    if (z10 && (th = this.f102744g) != null) {
                        bVar.clear();
                        vVar.onError(th);
                        this.f102741d.dispose();
                        return;
                    }
                    T tPoll = bVar.poll();
                    boolean z11 = tPoll == null;
                    if (z10 && z11) {
                        vVar.onComplete();
                        this.f102741d.dispose();
                        return;
                    } else {
                        if (z11) {
                            break;
                        }
                        vVar.onNext(tPoll);
                        j11++;
                        i10++;
                        if (i10 == i11) {
                            this.f102742e.request(i10);
                            i10 = 0;
                        }
                    }
                }
                if (j11 == j10) {
                    if (this.f102746i) {
                        bVar.clear();
                        return;
                    }
                    if (this.f102743f) {
                        Throwable th2 = this.f102744g;
                        if (th2 != null) {
                            bVar.clear();
                            vVar.onError(th2);
                            this.f102741d.dispose();
                            return;
                        } else if (bVar.isEmpty()) {
                            vVar.onComplete();
                            this.f102741d.dispose();
                            return;
                        }
                    }
                }
                if (j11 != 0 && j10 != Long.MAX_VALUE) {
                    this.f102745h.addAndGet(-j11);
                }
                int i12 = get();
                if (i12 == iAddAndGet) {
                    this.f102747j = i10;
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    iAddAndGet = i12;
                }
            }
        }
    }

    public o(io.reactivex.parallel.b<? extends T> bVar, j0 j0Var, int i10) {
        this.f102734a = bVar;
        this.f102735b = j0Var;
        this.f102736c = i10;
    }

    @Override // io.reactivex.parallel.b
    public int F() {
        return this.f102734a.F();
    }

    @Override // io.reactivex.parallel.b
    public void Q(v<? super T>[] vVarArr) {
        if (U(vVarArr)) {
            int length = vVarArr.length;
            v<T>[] vVarArr2 = new v[length];
            Object obj = this.f102735b;
            if (obj instanceof io.reactivex.internal.schedulers.o) {
                ((io.reactivex.internal.schedulers.o) obj).a(length, new b(vVarArr, vVarArr2));
            } else {
                for (int i10 = 0; i10 < length; i10++) {
                    V(i10, vVarArr, vVarArr2, this.f102735b.d());
                }
            }
            this.f102734a.Q(vVarArr2);
        }
    }

    void V(int i10, v<? super T>[] vVarArr, v<T>[] vVarArr2, j0.c cVar) {
        v<? super T> vVar = vVarArr[i10];
        io.reactivex.internal.queue.b bVar = new io.reactivex.internal.queue.b(this.f102736c);
        if (vVar instanceof rb.a) {
            vVarArr2[i10] = new c((rb.a) vVar, this.f102736c, bVar, cVar);
        } else {
            vVarArr2[i10] = new d(vVar, this.f102736c, bVar, cVar);
        }
    }
}