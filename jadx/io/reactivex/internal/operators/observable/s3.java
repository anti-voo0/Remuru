package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableTakeLastTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102193b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f102194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f102195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f102196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final int f102197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final boolean f102198g;

    /* JADX INFO: compiled from: ObservableTakeLastTimed.java */
    static final class a<T> extends AtomicBoolean implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f102199k = -5677354903406201275L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f102201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f102202c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final TimeUnit f102203d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.j0 f102204e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f102205f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final boolean f102206g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        io.reactivex.disposables.c f102207h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f102208i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f102209j;

        a(io.reactivex.i0<? super T> i0Var, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
            this.f102200a = i0Var;
            this.f102201b = j10;
            this.f102202c = j11;
            this.f102203d = timeUnit;
            this.f102204e = j0Var;
            this.f102205f = new io.reactivex.internal.queue.c<>(i10);
            this.f102206g = z10;
        }

        void a() {
            Throwable th;
            if (compareAndSet(false, true)) {
                io.reactivex.i0<? super T> i0Var = this.f102200a;
                io.reactivex.internal.queue.c<Object> cVar = this.f102205f;
                boolean z10 = this.f102206g;
                long jE = this.f102204e.e(this.f102203d) - this.f102202c;
                while (!this.f102208i) {
                    if (!z10 && (th = this.f102209j) != null) {
                        cVar.clear();
                        i0Var.onError(th);
                        return;
                    }
                    Object objPoll = cVar.poll();
                    if (objPoll == null) {
                        Throwable th2 = this.f102209j;
                        if (th2 != null) {
                            i0Var.onError(th2);
                            return;
                        } else {
                            i0Var.onComplete();
                            return;
                        }
                    }
                    Object objPoll2 = cVar.poll();
                    if (((Long) objPoll).longValue() >= jE) {
                        i0Var.onNext(objPoll2);
                    }
                }
                cVar.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f102208i) {
                return;
            }
            this.f102208i = true;
            this.f102207h.dispose();
            if (compareAndSet(false, true)) {
                this.f102205f.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102208i;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102209j = th;
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            io.reactivex.internal.queue.c<Object> cVar = this.f102205f;
            long jE = this.f102204e.e(this.f102203d);
            long j10 = this.f102202c;
            long j11 = this.f102201b;
            boolean z10 = j11 == Long.MAX_VALUE;
            cVar.f(Long.valueOf(jE), t10);
            while (!cVar.isEmpty()) {
                if (((Long) cVar.peek()).longValue() > jE - j10 && (z10 || (cVar.r() >> 1) <= j11)) {
                    return;
                }
                cVar.poll();
                cVar.poll();
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102207h, cVar)) {
                this.f102207h = cVar;
                this.f102200a.onSubscribe(this);
            }
        }
    }

    public s3(io.reactivex.g0<T> g0Var, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
        super(g0Var);
        this.f102193b = j10;
        this.f102194c = j11;
        this.f102195d = timeUnit;
        this.f102196e = j0Var;
        this.f102197f = i10;
        this.f102198g = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102193b, this.f102194c, this.f102195d, this.f102196e, this.f102197f, this.f102198g));
    }
}