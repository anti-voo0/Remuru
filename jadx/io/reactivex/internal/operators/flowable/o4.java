package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.operators.flowable.p4;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: FlowableTimeout.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o4<T, U, V> extends io.reactivex.internal.operators.flowable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f99887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.o<? super T, ? extends org.reactivestreams.u<V>> f99888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final org.reactivestreams.u<? extends T> f99889d;

    /* JADX INFO: compiled from: FlowableTimeout.java */
    static final class a extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f99890c = 8708641127342403073L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c f99891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f99892b;

        a(long j10, c cVar) {
            this.f99892b = j10;
            this.f99891a = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.subscriptions.j.CANCELLED;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            Object obj = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (obj != jVar) {
                lazySet(jVar);
                this.f99891a.b(this.f99892b);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            Object obj = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (obj == jVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                lazySet(jVar);
                this.f99891a.a(this.f99892b, th);
            }
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            org.reactivestreams.w wVar = (org.reactivestreams.w) get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                wVar.cancel();
                lazySet(jVar);
                this.f99891a.b(this.f99892b);
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    /* JADX INFO: compiled from: FlowableTimeout.java */
    static final class b<T> extends io.reactivex.internal.subscriptions.i implements io.reactivex.q<T>, c {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final long f99893q = 3764492702657003550L;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99894j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<?>> f99895k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f99896l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99897m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final AtomicLong f99898n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        org.reactivestreams.u<? extends T> f99899o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        long f99900p;

        b(org.reactivestreams.v<? super T> vVar, qb.o<? super T, ? extends org.reactivestreams.u<?>> oVar, org.reactivestreams.u<? extends T> uVar) {
            super(true);
            this.f99894j = vVar;
            this.f99895k = oVar;
            this.f99896l = new io.reactivex.internal.disposables.h();
            this.f99897m = new AtomicReference<>();
            this.f99899o = uVar;
            this.f99898n = new AtomicLong();
        }

        @Override // io.reactivex.internal.operators.flowable.o4.c
        public void a(long j10, Throwable th) {
            if (!this.f99898n.compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.subscriptions.j.a(this.f99897m);
                this.f99894j.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p4.d
        public void b(long j10) {
            if (this.f99898n.compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.subscriptions.j.a(this.f99897m);
                org.reactivestreams.u<? extends T> uVar = this.f99899o;
                this.f99899o = null;
                long j11 = this.f99900p;
                if (j11 != 0) {
                    g(j11);
                }
                uVar.subscribe(new p4.a(this.f99894j, this));
            }
        }

        @Override // io.reactivex.internal.subscriptions.i, org.reactivestreams.w
        public void cancel() {
            super.cancel();
            io.reactivex.internal.disposables.h hVar = this.f99896l;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        void i(org.reactivestreams.u<?> uVar) {
            if (uVar != null) {
                a aVar = new a(0L, this);
                io.reactivex.internal.disposables.h hVar = this.f99896l;
                hVar.getClass();
                if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                    uVar.subscribe(aVar);
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (this.f99898n.getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f99896l;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f99894j.onComplete();
                io.reactivex.internal.disposables.h hVar2 = this.f99896l;
                hVar2.getClass();
                io.reactivex.internal.disposables.d.a(hVar2);
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (this.f99898n.getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f99896l;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f99894j.onError(th);
            io.reactivex.internal.disposables.h hVar2 = this.f99896l;
            hVar2.getClass();
            io.reactivex.internal.disposables.d.a(hVar2);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = this.f99898n.get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = j10 + 1;
                if (this.f99898n.compareAndSet(j10, j11)) {
                    io.reactivex.disposables.c cVar = (io.reactivex.disposables.c) this.f99896l.get();
                    if (cVar != null) {
                        cVar.dispose();
                    }
                    this.f99900p++;
                    this.f99894j.onNext(t10);
                    try {
                        org.reactivestreams.u<?> uVarApply = this.f99895k.apply(t10);
                        io.reactivex.internal.functions.b.g(uVarApply, "The itemTimeoutIndicator returned a null Publisher.");
                        org.reactivestreams.u<?> uVar = uVarApply;
                        a aVar = new a(j11, this);
                        io.reactivex.internal.disposables.h hVar = this.f99896l;
                        hVar.getClass();
                        if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                            uVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f99897m.get().cancel();
                        this.f99898n.getAndSet(Long.MAX_VALUE);
                        this.f99894j.onError(th);
                    }
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.h(this.f99897m, wVar)) {
                h(wVar);
            }
        }
    }

    /* JADX INFO: compiled from: FlowableTimeout.java */
    interface c extends p4.d {
        void a(long j10, Throwable th);
    }

    /* JADX INFO: compiled from: FlowableTimeout.java */
    static final class d<T> extends AtomicLong implements io.reactivex.q<T>, org.reactivestreams.w, c {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f99901f = 3764492702657003550L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final org.reactivestreams.v<? super T> f99902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends org.reactivestreams.u<?>> f99903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f99904c = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReference<org.reactivestreams.w> f99905d = new AtomicReference<>();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicLong f99906e = new AtomicLong();

        d(org.reactivestreams.v<? super T> vVar, qb.o<? super T, ? extends org.reactivestreams.u<?>> oVar) {
            this.f99902a = vVar;
            this.f99903b = oVar;
        }

        @Override // io.reactivex.internal.operators.flowable.o4.c
        public void a(long j10, Throwable th) {
            if (!compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.subscriptions.j.a(this.f99905d);
                this.f99902a.onError(th);
            }
        }

        @Override // io.reactivex.internal.operators.flowable.p4.d
        public void b(long j10) {
            if (compareAndSet(j10, Long.MAX_VALUE)) {
                io.reactivex.internal.subscriptions.j.a(this.f99905d);
                this.f99902a.onError(new TimeoutException());
            }
        }

        void c(org.reactivestreams.u<?> uVar) {
            if (uVar != null) {
                a aVar = new a(0L, this);
                io.reactivex.internal.disposables.h hVar = this.f99904c;
                hVar.getClass();
                if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                    uVar.subscribe(aVar);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            io.reactivex.internal.subscriptions.j.a(this.f99905d);
            io.reactivex.internal.disposables.h hVar = this.f99904c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            if (getAndSet(Long.MAX_VALUE) != Long.MAX_VALUE) {
                io.reactivex.internal.disposables.h hVar = this.f99904c;
                hVar.getClass();
                io.reactivex.internal.disposables.d.a(hVar);
                this.f99902a.onComplete();
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            if (getAndSet(Long.MAX_VALUE) == Long.MAX_VALUE) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.internal.disposables.h hVar = this.f99904c;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            this.f99902a.onError(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            long j10 = get();
            if (j10 != Long.MAX_VALUE) {
                long j11 = 1 + j10;
                if (compareAndSet(j10, j11)) {
                    io.reactivex.disposables.c cVar = (io.reactivex.disposables.c) this.f99904c.get();
                    if (cVar != null) {
                        cVar.dispose();
                    }
                    this.f99902a.onNext(t10);
                    try {
                        org.reactivestreams.u<?> uVarApply = this.f99903b.apply(t10);
                        io.reactivex.internal.functions.b.g(uVarApply, "The itemTimeoutIndicator returned a null Publisher.");
                        org.reactivestreams.u<?> uVar = uVarApply;
                        a aVar = new a(j11, this);
                        io.reactivex.internal.disposables.h hVar = this.f99904c;
                        hVar.getClass();
                        if (io.reactivex.internal.disposables.d.c(hVar, aVar)) {
                            uVar.subscribe(aVar);
                        }
                    } catch (Throwable th) {
                        io.reactivex.exceptions.a.b(th);
                        this.f99905d.get().cancel();
                        getAndSet(Long.MAX_VALUE);
                        this.f99902a.onError(th);
                    }
                }
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.c(this.f99905d, this.f99906e, wVar);
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            io.reactivex.internal.subscriptions.j.b(this.f99905d, this.f99906e, j10);
        }
    }

    public o4(io.reactivex.l<T> lVar, org.reactivestreams.u<U> uVar, qb.o<? super T, ? extends org.reactivestreams.u<V>> oVar, org.reactivestreams.u<? extends T> uVar2) {
        super(lVar);
        this.f99887b = uVar;
        this.f99888c = oVar;
        this.f99889d = uVar2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super T> vVar) {
        if (this.f99889d == null) {
            d dVar = new d(vVar, this.f99888c);
            vVar.onSubscribe(dVar);
            dVar.c(this.f99887b);
            this.f98956a.subscribe((io.reactivex.q) dVar);
            return;
        }
        b bVar = new b(vVar, this.f99888c, this.f99889d);
        vVar.onSubscribe(bVar);
        bVar.i(this.f99887b);
        this.f98956a.subscribe((io.reactivex.q) bVar);
    }
}