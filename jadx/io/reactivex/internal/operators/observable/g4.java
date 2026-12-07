package io.reactivex.internal.operators.observable;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: ObservableWindow.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g4<T> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.b0<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f101545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f101546d;

    /* JADX INFO: compiled from: ObservableWindow.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f101547h = -7481782523886138128L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.b0<T>> f101548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f101550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f101551d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f101552e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.subjects.j<T> f101553f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101554g;

        a(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, long j10, int i10) {
            this.f101548a = i0Var;
            this.f101549b = j10;
            this.f101550c = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101554g = true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101554g;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.subjects.j<T> jVar = this.f101553f;
            if (jVar != null) {
                this.f101553f = null;
                jVar.onComplete();
            }
            this.f101548a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.subjects.j<T> jVar = this.f101553f;
            if (jVar != null) {
                this.f101553f = null;
                jVar.onError(th);
            }
            this.f101548a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            io.reactivex.subjects.j<T> jVarO8 = this.f101553f;
            if (jVarO8 == null && !this.f101554g) {
                jVarO8 = io.reactivex.subjects.j.o8(this.f101550c, this);
                this.f101553f = jVarO8;
                this.f101548a.onNext(jVarO8);
            }
            if (jVarO8 != null) {
                jVarO8.onNext(t10);
                long j10 = this.f101551d + 1;
                this.f101551d = j10;
                if (j10 >= this.f101549b) {
                    this.f101551d = 0L;
                    this.f101553f = null;
                    jVarO8.onComplete();
                    if (this.f101554g) {
                        this.f101552e.dispose();
                    }
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101552e, cVar)) {
                this.f101552e = cVar;
                this.f101548a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f101554g) {
                this.f101552e.dispose();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindow.java */
    static final class b<T> extends AtomicBoolean implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final long f101555k = 3366976432059579510L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.b0<T>> f101556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f101558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f101559d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f101561f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101562g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        long f101563h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        io.reactivex.disposables.c f101564i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final AtomicInteger f101565j = new AtomicInteger();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final ArrayDeque<io.reactivex.subjects.j<T>> f101560e = new ArrayDeque<>();

        b(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, long j10, long j11, int i10) {
            this.f101556a = i0Var;
            this.f101557b = j10;
            this.f101558c = j11;
            this.f101559d = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101562g = true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101562g;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            ArrayDeque<io.reactivex.subjects.j<T>> arrayDeque = this.f101560e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.f101556a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            ArrayDeque<io.reactivex.subjects.j<T>> arrayDeque = this.f101560e;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th);
            }
            this.f101556a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            ArrayDeque<io.reactivex.subjects.j<T>> arrayDeque = this.f101560e;
            long j10 = this.f101561f;
            long j11 = this.f101558c;
            if (j10 % j11 == 0 && !this.f101562g) {
                this.f101565j.getAndIncrement();
                io.reactivex.subjects.j<T> jVarO8 = io.reactivex.subjects.j.o8(this.f101559d, this);
                arrayDeque.offer(jVarO8);
                this.f101556a.onNext(jVarO8);
            }
            long j12 = this.f101563h + 1;
            Iterator<io.reactivex.subjects.j<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t10);
            }
            if (j12 >= this.f101557b) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.f101562g) {
                    this.f101564i.dispose();
                    return;
                }
                this.f101563h = j12 - j11;
            } else {
                this.f101563h = j12;
            }
            this.f101561f = j10 + 1;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101564i, cVar)) {
                this.f101564i = cVar;
                this.f101556a.onSubscribe(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f101565j.decrementAndGet() == 0 && this.f101562g) {
                this.f101564i.dispose();
            }
        }
    }

    public g4(io.reactivex.g0<T> g0Var, long j10, long j11, int i10) {
        super(g0Var);
        this.f101544b = j10;
        this.f101545c = j11;
        this.f101546d = i10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var) {
        if (this.f101544b == this.f101545c) {
            this.f101221a.b(new a(i0Var, this.f101544b, this.f101546d));
        } else {
            this.f101221a.b(new b(i0Var, this.f101544b, this.f101545c, this.f101546d));
        }
    }
}