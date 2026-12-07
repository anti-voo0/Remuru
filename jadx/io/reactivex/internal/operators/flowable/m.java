package io.reactivex.internal.operators.flowable;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: FlowableBuffer.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T, C extends Collection<? super T>> extends io.reactivex.internal.operators.flowable.a<T, C> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f99698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f99699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Callable<C> f99700d;

    /* JADX INFO: compiled from: FlowableBuffer.java */
    static final class a<T, C extends Collection<? super T>> implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super C> f99701a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Callable<C> f99702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        C f99704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        org.reactivestreams.w f99705e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f99706f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f99707g;

        a(org.reactivestreams.v<? super C> vVar, int i10, Callable<C> callable) {
            this.f99701a = vVar;
            this.f99703c = i10;
            this.f99702b = callable;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99705e.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99706f) {
                return;
            }
            this.f99706f = true;
            C c10 = this.f99704d;
            if (c10 != null && !c10.isEmpty()) {
                this.f99701a.onNext(c10);
            }
            this.f99701a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99706f) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f99706f = true;
                this.f99701a.onError(th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99706f) {
                return;
            }
            C c10 = this.f99704d;
            if (c10 == null) {
                try {
                    C cCall = this.f99702b.call();
                    io.reactivex.internal.functions.b.g(cCall, "The bufferSupplier returned a null buffer");
                    c10 = cCall;
                    this.f99704d = c10;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            c10.add(t10);
            int i10 = this.f99707g + 1;
            if (i10 != this.f99703c) {
                this.f99707g = i10;
                return;
            }
            this.f99707g = 0;
            this.f99704d = null;
            this.f99701a.onNext(c10);
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99705e, wVar)) {
                this.f99705e = wVar;
                this.f99701a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                this.f99705e.request(io.reactivex.internal.util.d.d(j10, this.f99703c));
            }
        }
    }

    /* JADX INFO: compiled from: FlowableBuffer.java */
    static final class b<T, C extends Collection<? super T>> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w, qb.e {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final long f99708l = -7370244972039324525L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super C> f99709a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Callable<C> f99710b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99711c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f99712d;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        org.reactivestreams.w f99715g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f99716h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f99717i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        volatile boolean f99718j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        long f99719k;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicBoolean f99714f = new AtomicBoolean();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final ArrayDeque<C> f99713e = new ArrayDeque<>();

        b(org.reactivestreams.v<? super C> vVar, int i10, int i11, Callable<C> callable) {
            this.f99709a = vVar;
            this.f99711c = i10;
            this.f99712d = i11;
            this.f99710b = callable;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99718j = true;
            this.f99715g.cancel();
        }

        @Override // qb.e
        public boolean getAsBoolean() {
            return this.f99718j;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99716h) {
                return;
            }
            this.f99716h = true;
            long j10 = this.f99719k;
            if (j10 != 0) {
                io.reactivex.internal.util.d.e(this, j10);
            }
            io.reactivex.internal.util.v.g(this.f99709a, this.f99713e, this, this);
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99716h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99716h = true;
            this.f99713e.clear();
            this.f99709a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99716h) {
                return;
            }
            ArrayDeque<C> arrayDeque = this.f99713e;
            int i10 = this.f99717i;
            int i11 = i10 + 1;
            if (i10 == 0) {
                try {
                    C cCall = this.f99710b.call();
                    io.reactivex.internal.functions.b.g(cCall, "The bufferSupplier returned a null buffer");
                    arrayDeque.offer(cCall);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            Collection collection = (Collection) arrayDeque.peek();
            if (collection != null && collection.size() + 1 == this.f99711c) {
                arrayDeque.poll();
                collection.add(t10);
                this.f99719k++;
                this.f99709a.onNext(collection);
            }
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                ((Collection) it.next()).add(t10);
            }
            if (i11 == this.f99712d) {
                i11 = 0;
            }
            this.f99717i = i11;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99715g, wVar)) {
                this.f99715g = wVar;
                this.f99709a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (!io.reactivex.internal.subscriptions.j.j(j10) || io.reactivex.internal.util.v.i(j10, this.f99709a, this.f99713e, this, this)) {
                return;
            }
            if (this.f99714f.get() || !this.f99714f.compareAndSet(false, true)) {
                this.f99715g.request(io.reactivex.internal.util.d.d(this.f99712d, j10));
            } else {
                this.f99715g.request(io.reactivex.internal.util.d.c(this.f99711c, io.reactivex.internal.util.d.d(this.f99712d, j10 - 1)));
            }
        }
    }

    /* JADX INFO: compiled from: FlowableBuffer.java */
    static final class c<T, C extends Collection<? super T>> extends AtomicInteger implements io.reactivex.q<T>, org.reactivestreams.w {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final long f99720i = -5616169793639412593L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super C> f99721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Callable<C> f99722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f99723c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f99724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        C f99725e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        org.reactivestreams.w f99726f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f99727g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f99728h;

        c(org.reactivestreams.v<? super C> vVar, int i10, int i11, Callable<C> callable) {
            this.f99721a = vVar;
            this.f99723c = i10;
            this.f99724d = i11;
            this.f99722b = callable;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.f99726f.cancel();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99727g) {
                return;
            }
            this.f99727g = true;
            C c10 = this.f99725e;
            this.f99725e = null;
            if (c10 != null) {
                this.f99721a.onNext(c10);
            }
            this.f99721a.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99727g) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f99727g = true;
            this.f99725e = null;
            this.f99721a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.f99727g) {
                return;
            }
            C c10 = this.f99725e;
            int i10 = this.f99728h;
            int i11 = i10 + 1;
            if (i10 == 0) {
                try {
                    C cCall = this.f99722b.call();
                    io.reactivex.internal.functions.b.g(cCall, "The bufferSupplier returned a null buffer");
                    c10 = cCall;
                    this.f99725e = c10;
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    cancel();
                    onError(th);
                    return;
                }
            }
            if (c10 != null) {
                c10.add(t10);
                if (c10.size() == this.f99723c) {
                    this.f99725e = null;
                    this.f99721a.onNext(c10);
                }
            }
            if (i11 == this.f99724d) {
                i11 = 0;
            }
            this.f99728h = i11;
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.f99726f, wVar)) {
                this.f99726f = wVar;
                this.f99721a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            if (io.reactivex.internal.subscriptions.j.j(j10)) {
                if (get() != 0 || !compareAndSet(0, 1)) {
                    this.f99726f.request(io.reactivex.internal.util.d.d(this.f99724d, j10));
                    return;
                }
                this.f99726f.request(io.reactivex.internal.util.d.c(io.reactivex.internal.util.d.d(j10, this.f99723c), io.reactivex.internal.util.d.d(this.f99724d - this.f99723c, j10 - 1)));
            }
        }
    }

    public m(io.reactivex.l<T> lVar, int i10, int i11, Callable<C> callable) {
        super(lVar);
        this.f99698b = i10;
        this.f99699c = i11;
        this.f99700d = callable;
    }

    @Override // io.reactivex.l
    public void subscribeActual(org.reactivestreams.v<? super C> vVar) {
        int i10 = this.f99698b;
        int i11 = this.f99699c;
        if (i10 == i11) {
            this.f98956a.subscribe((io.reactivex.q) new a(vVar, i10, this.f99700d));
        } else if (i11 > i10) {
            this.f98956a.subscribe((io.reactivex.q) new c(vVar, this.f99698b, this.f99699c, this.f99700d));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new b(vVar, this.f99698b, this.f99699c, this.f99700d));
        }
    }
}