package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableSkipLastTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f101692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f101693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f101694e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f101695f;

    /* JADX INFO: compiled from: ObservableSkipLastTimed.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f101696k = -5677354903406201275L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101698b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f101699c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.j0 f101700d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final io.reactivex.internal.queue.c<Object> f101701e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final boolean f101702f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f101703g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101704h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101705i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Throwable f101706j;

        a(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
            this.f101697a = i0Var;
            this.f101698b = j10;
            this.f101699c = timeUnit;
            this.f101700d = j0Var;
            this.f101701e = new io.reactivex.internal.queue.c<>(i10);
            this.f101702f = z10;
        }

        void a() {
            if (getAndIncrement() != 0) {
                return;
            }
            io.reactivex.i0<? super T> i0Var = this.f101697a;
            io.reactivex.internal.queue.c<Object> cVar = this.f101701e;
            boolean z10 = this.f101702f;
            TimeUnit timeUnit = this.f101699c;
            io.reactivex.j0 j0Var = this.f101700d;
            long j10 = this.f101698b;
            int iAddAndGet = 1;
            while (!this.f101704h) {
                boolean z11 = this.f101705i;
                Long l10 = (Long) cVar.peek();
                boolean z12 = l10 == null;
                long jE = j0Var.e(timeUnit);
                if (!z12 && l10.longValue() > jE - j10) {
                    z12 = true;
                }
                if (z11) {
                    if (!z10) {
                        Throwable th = this.f101706j;
                        if (th != null) {
                            this.f101701e.clear();
                            i0Var.onError(th);
                            return;
                        } else if (z12) {
                            i0Var.onComplete();
                            return;
                        }
                    } else if (z12) {
                        Throwable th2 = this.f101706j;
                        if (th2 != null) {
                            i0Var.onError(th2);
                            return;
                        } else {
                            i0Var.onComplete();
                            return;
                        }
                    }
                }
                if (z12) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    cVar.poll();
                    i0Var.onNext(cVar.poll());
                }
            }
            this.f101701e.clear();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101704h) {
                return;
            }
            this.f101704h = true;
            this.f101703g.dispose();
            if (getAndIncrement() == 0) {
                this.f101701e.clear();
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101704h;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101705i = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101706j = th;
            this.f101705i = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101701e.f(Long.valueOf(this.f101700d.e(this.f101699c)), t10);
            a();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101703g, cVar)) {
                this.f101703g = cVar;
                this.f101697a.onSubscribe(this);
            }
        }
    }

    public j3(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, boolean z10) {
        super(g0Var);
        this.f101691b = j10;
        this.f101692c = timeUnit;
        this.f101693d = j0Var;
        this.f101694e = i10;
        this.f101695f = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101691b, this.f101692c, this.f101693d, this.f101694e, this.f101695f));
    }
}