package io.reactivex.internal.operators.observable;

import io.reactivex.j0;

/* JADX INFO: compiled from: ObservableObserveOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f101387b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f101388c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101389d;

    /* JADX INFO: compiled from: ObservableObserveOn.java */
    static final class a<T> extends io.reactivex.internal.observers.b<T> implements io.reactivex.i0<T>, Runnable {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final long f101390m = 6576896619930983584L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j0.c f101392c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f101393d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f101394e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        rb.o<T> f101395f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        io.reactivex.disposables.c f101396g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Throwable f101397h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile boolean f101398i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f101399j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f101400k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        boolean f101401l;

        a(io.reactivex.i0<? super T> i0Var, j0.c cVar, boolean z10, int i10) {
            this.f101391b = i0Var;
            this.f101392c = cVar;
            this.f101393d = z10;
            this.f101394e = i10;
        }

        boolean a(boolean z10, boolean z11, io.reactivex.i0<? super T> i0Var) {
            if (this.f101399j) {
                this.f101395f.clear();
                return true;
            }
            if (!z10) {
                return false;
            }
            Throwable th = this.f101397h;
            if (this.f101393d) {
                if (!z11) {
                    return false;
                }
                this.f101399j = true;
                if (th != null) {
                    i0Var.onError(th);
                } else {
                    i0Var.onComplete();
                }
                this.f101392c.dispose();
                return true;
            }
            if (th != null) {
                this.f101399j = true;
                this.f101395f.clear();
                i0Var.onError(th);
                this.f101392c.dispose();
                return true;
            }
            if (!z11) {
                return false;
            }
            this.f101399j = true;
            i0Var.onComplete();
            this.f101392c.dispose();
            return true;
        }

        void b() {
            int iAddAndGet = 1;
            while (!this.f101399j) {
                boolean z10 = this.f101398i;
                Throwable th = this.f101397h;
                if (!this.f101393d && z10 && th != null) {
                    this.f101399j = true;
                    this.f101391b.onError(this.f101397h);
                    this.f101392c.dispose();
                    return;
                }
                this.f101391b.onNext(null);
                if (z10) {
                    this.f101399j = true;
                    Throwable th2 = this.f101397h;
                    if (th2 != null) {
                        this.f101391b.onError(th2);
                    } else {
                        this.f101391b.onComplete();
                    }
                    this.f101392c.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        @Override // rb.o
        public void clear() {
            this.f101395f.clear();
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void d() {
            rb.o<T> oVar = this.f101395f;
            io.reactivex.i0<? super T> i0Var = this.f101391b;
            int iAddAndGet = 1;
            while (!a(this.f101398i, oVar.isEmpty(), i0Var)) {
                while (true) {
                    boolean z10 = this.f101398i;
                    try {
                        T tPoll = oVar.poll();
                        boolean z11 = tPoll == null;
                        if (a(z10, z11, i0Var)) {
                            return;
                        }
                        if (z11) {
                            break;
                        } else {
                            i0Var.onNext(tPoll);
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f101399j = true;
                        this.f101396g.dispose();
                        oVar.clear();
                        i0Var.onError(th);
                        this.f101392c.dispose();
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (this.f101399j) {
                return;
            }
            this.f101399j = true;
            this.f101396g.dispose();
            this.f101392c.dispose();
            if (this.f101401l || getAndIncrement() != 0) {
                return;
            }
            this.f101395f.clear();
        }

        @Override // rb.k
        public int e(int i10) {
            if ((i10 & 2) == 0) {
                return 0;
            }
            this.f101401l = true;
            return 2;
        }

        void g() {
            if (getAndIncrement() == 0) {
                this.f101392c.b(this);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101399j;
        }

        @Override // rb.o
        public boolean isEmpty() {
            return this.f101395f.isEmpty();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101398i) {
                return;
            }
            this.f101398i = true;
            g();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101398i) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f101397h = th;
            this.f101398i = true;
            g();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101398i) {
                return;
            }
            if (this.f101400k != 2) {
                this.f101395f.offer(t10);
            }
            g();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101396g, cVar)) {
                this.f101396g = cVar;
                if (cVar instanceof rb.j) {
                    rb.j jVar = (rb.j) cVar;
                    int iE = jVar.e(7);
                    if (iE == 1) {
                        this.f101400k = iE;
                        this.f101395f = jVar;
                        this.f101398i = true;
                        this.f101391b.onSubscribe(this);
                        g();
                        return;
                    }
                    if (iE == 2) {
                        this.f101400k = iE;
                        this.f101395f = jVar;
                        this.f101391b.onSubscribe(this);
                        return;
                    }
                }
                this.f101395f = new io.reactivex.internal.queue.c(this.f101394e);
                this.f101391b.onSubscribe(this);
            }
        }

        @Override // rb.o
        @pb.g
        public T poll() throws Exception {
            return this.f101395f.poll();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f101401l) {
                b();
            } else {
                d();
            }
        }
    }

    public d2(io.reactivex.g0<T> g0Var, io.reactivex.j0 j0Var, boolean z10, int i10) {
        super(g0Var);
        this.f101387b = j0Var;
        this.f101388c = z10;
        this.f101389d = i10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.j0 j0Var = this.f101387b;
        if (j0Var instanceof io.reactivex.internal.schedulers.s) {
            this.f101221a.b(i0Var);
        } else {
            this.f101221a.b(new a(i0Var, j0Var.d(), this.f101388c, this.f101389d));
        }
    }
}