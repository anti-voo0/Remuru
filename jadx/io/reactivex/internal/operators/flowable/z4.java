package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.j0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: FlowableWindowTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z4<T> extends io.reactivex.internal.operators.flowable.a<T, io.reactivex.l<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f100586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f100587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f100588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f100589e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f100590f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f100591g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f100592h;

    /* JADX INFO: compiled from: FlowableWindowTimed.java */
    static final class a<T> extends io.reactivex.internal.subscribers.n<T, Object, io.reactivex.l<T>> implements org.reactivestreams.w {
        final long D2;
        final TimeUnit E2;
        final io.reactivex.j0 F2;
        final int G2;
        final boolean H2;
        final long I2;
        final j0.c J2;
        long K2;
        long L2;
        org.reactivestreams.w M2;
        io.reactivex.processors.h<T> N2;
        volatile boolean O2;
        final io.reactivex.internal.disposables.h P2;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.z4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FlowableWindowTimed.java */
        static final class RunnableC1087a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final long f100593a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a<?> f100594b;

            RunnableC1087a(long j10, a<?> aVar) {
                this.f100593a = j10;
                this.f100594b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a<?> aVar = this.f100594b;
                if (((io.reactivex.internal.subscribers.n) aVar).A2) {
                    aVar.O2 = true;
                } else {
                    ((io.reactivex.internal.subscribers.n) aVar).f103263z2.offer(this);
                }
                if (aVar.b()) {
                    aVar.m();
                }
            }
        }

        a(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, long j11, boolean z10) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.P2 = new io.reactivex.internal.disposables.h();
            this.D2 = j10;
            this.E2 = timeUnit;
            this.F2 = j0Var;
            this.G2 = i10;
            this.I2 = j11;
            this.H2 = z10;
            if (z10) {
                this.J2 = j0Var.d();
            } else {
                this.J2 = null;
            }
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.A2 = true;
        }

        public void l() {
            io.reactivex.internal.disposables.h hVar = this.P2;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
            j0.c cVar = this.J2;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0068  */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void m() {
            rb.o oVar = this.f103263z2;
            org.reactivestreams.v<? super V> vVar = this.f103262y2;
            io.reactivex.processors.h<T> hVar = this.N2;
            int iA = 1;
            while (!this.O2) {
                boolean z10 = this.B2;
                Object objPoll = oVar.poll();
                boolean z11 = objPoll == null;
                boolean z12 = objPoll instanceof RunnableC1087a;
                if (z10 && (z11 || z12)) {
                    this.N2 = null;
                    oVar.clear();
                    Throwable th = this.C2;
                    if (th != null) {
                        ((io.reactivex.processors.h) hVar).onError(th);
                    } else {
                        ((io.reactivex.processors.h) hVar).onComplete();
                    }
                    l();
                    return;
                }
                if (z11) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else {
                    int i10 = iA;
                    if (z12) {
                        RunnableC1087a runnableC1087a = (RunnableC1087a) objPoll;
                        if (this.H2) {
                            hVar = hVar;
                            if (this.L2 == runnableC1087a.f100593a) {
                                ((io.reactivex.processors.h) hVar).onComplete();
                                this.K2 = 0L;
                                io.reactivex.processors.h<T> hVarK = io.reactivex.processors.h.k(this.G2);
                                this.N2 = hVarK;
                                long jRequested = requested();
                                if (jRequested == 0) {
                                    this.N2 = null;
                                    this.f103263z2.clear();
                                    this.M2.cancel();
                                    vVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                                    l();
                                    return;
                                }
                                vVar.onNext(hVarK);
                                hVar = hVarK;
                                if (jRequested != Long.MAX_VALUE) {
                                    d(1L);
                                    hVar = hVarK;
                                }
                            }
                        }
                    } else {
                        ((io.reactivex.processors.h) hVar).onNext(objPoll);
                        long j10 = this.K2 + 1;
                        if (j10 >= this.I2) {
                            this.L2++;
                            this.K2 = 0L;
                            ((io.reactivex.processors.h) hVar).onComplete();
                            long jRequested2 = requested();
                            if (jRequested2 == 0) {
                                this.N2 = null;
                                this.M2.cancel();
                                this.f103262y2.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                                l();
                                return;
                            }
                            io.reactivex.processors.h<T> hVarK2 = io.reactivex.processors.h.k(this.G2);
                            this.N2 = hVarK2;
                            this.f103262y2.onNext(hVarK2);
                            if (jRequested2 != Long.MAX_VALUE) {
                                d(1L);
                            }
                            hVar = hVarK2;
                            if (this.H2) {
                                ((io.reactivex.disposables.c) this.P2.get()).dispose();
                                j0.c cVar = this.J2;
                                RunnableC1087a runnableC1087a2 = new RunnableC1087a(this.L2, this);
                                long j11 = this.D2;
                                io.reactivex.disposables.c cVarD = cVar.d(runnableC1087a2, j11, j11, this.E2);
                                io.reactivex.internal.disposables.h hVar2 = this.P2;
                                hVar2.getClass();
                                io.reactivex.internal.disposables.d.c(hVar2, cVarD);
                                hVar = hVarK2;
                            }
                        } else {
                            this.K2 = j10;
                            hVar = hVar;
                        }
                    }
                    iA = i10;
                }
            }
            this.M2.cancel();
            oVar.clear();
            l();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.B2 = true;
            if (b()) {
                m();
            }
            this.f103262y2.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.C2 = th;
            this.B2 = true;
            if (b()) {
                m();
            }
            this.f103262y2.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.O2) {
                return;
            }
            if (f()) {
                io.reactivex.processors.h<T> hVar = this.N2;
                hVar.onNext(t10);
                long j10 = this.K2 + 1;
                if (j10 >= this.I2) {
                    this.L2++;
                    this.K2 = 0L;
                    hVar.onComplete();
                    long jRequested = requested();
                    if (jRequested == 0) {
                        this.N2 = null;
                        this.M2.cancel();
                        this.f103262y2.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                        l();
                        return;
                    }
                    io.reactivex.processors.h<T> hVarK = io.reactivex.processors.h.k(this.G2);
                    this.N2 = hVarK;
                    this.f103262y2.onNext(hVarK);
                    if (jRequested != Long.MAX_VALUE) {
                        d(1L);
                    }
                    if (this.H2) {
                        ((io.reactivex.disposables.c) this.P2.get()).dispose();
                        j0.c cVar = this.J2;
                        RunnableC1087a runnableC1087a = new RunnableC1087a(this.L2, this);
                        long j11 = this.D2;
                        io.reactivex.disposables.c cVarD = cVar.d(runnableC1087a, j11, j11, this.E2);
                        io.reactivex.internal.disposables.h hVar2 = this.P2;
                        hVar2.getClass();
                        io.reactivex.internal.disposables.d.c(hVar2, cVarD);
                    }
                } else {
                    this.K2 = j10;
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f103263z2.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            m();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.disposables.c cVarH;
            if (io.reactivex.internal.subscriptions.j.k(this.M2, wVar)) {
                this.M2 = wVar;
                org.reactivestreams.v<? super V> vVar = this.f103262y2;
                vVar.onSubscribe(this);
                if (this.A2) {
                    return;
                }
                io.reactivex.processors.h<T> hVarK = io.reactivex.processors.h.k(this.G2);
                this.N2 = hVarK;
                long jRequested = requested();
                if (jRequested == 0) {
                    this.A2 = true;
                    wVar.cancel();
                    vVar.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
                    return;
                }
                vVar.onNext(hVarK);
                if (jRequested != Long.MAX_VALUE) {
                    d(1L);
                }
                RunnableC1087a runnableC1087a = new RunnableC1087a(this.L2, this);
                if (this.H2) {
                    j0.c cVar = this.J2;
                    long j10 = this.D2;
                    cVarH = cVar.d(runnableC1087a, j10, j10, this.E2);
                } else {
                    io.reactivex.j0 j0Var = this.F2;
                    long j11 = this.D2;
                    cVarH = j0Var.h(runnableC1087a, j11, j11, this.E2);
                }
                io.reactivex.internal.disposables.h hVar = this.P2;
                hVar.getClass();
                if (io.reactivex.internal.disposables.d.c(hVar, cVarH)) {
                    wVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }
    }

    /* JADX INFO: compiled from: FlowableWindowTimed.java */
    static final class b<T> extends io.reactivex.internal.subscribers.n<T, Object, io.reactivex.l<T>> implements io.reactivex.q<T>, org.reactivestreams.w, Runnable {
        static final Object L2 = new Object();
        final long D2;
        final TimeUnit E2;
        final io.reactivex.j0 F2;
        final int G2;
        org.reactivestreams.w H2;
        io.reactivex.processors.h<T> I2;
        final io.reactivex.internal.disposables.h J2;
        volatile boolean K2;

        b(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.J2 = new io.reactivex.internal.disposables.h();
            this.D2 = j10;
            this.E2 = timeUnit;
            this.F2 = j0Var;
            this.G2 = i10;
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.A2 = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0021, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0025, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
        
            r0 = r10.J2;
            r0.getClass();
            io.reactivex.internal.disposables.d.a(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0030, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r10.I2 = null;
            r0.clear();
            r0 = r10.C2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
        
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.processors.h<T>] */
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
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        void j() {
            rb.o oVar = this.f103263z2;
            org.reactivestreams.v<? super V> vVar = this.f103262y2;
            io.reactivex.processors.h<T> hVar = this.I2;
            int iA = 1;
            while (true) {
                boolean z10 = this.K2;
                boolean z11 = this.B2;
                Object objPoll = oVar.poll();
                if (z11 && (objPoll == null || objPoll == L2)) {
                    break;
                }
                if (objPoll == null) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (objPoll == L2) {
                    hVar.onComplete();
                    if (z10) {
                        this.H2.cancel();
                    } else {
                        hVar = (io.reactivex.processors.h<T>) io.reactivex.processors.h.k(this.G2);
                        this.I2 = hVar;
                        long jRequested = requested();
                        if (jRequested == 0) {
                            this.I2 = null;
                            this.f103263z2.clear();
                            this.H2.cancel();
                            vVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                            io.reactivex.internal.disposables.h hVar2 = this.J2;
                            hVar2.getClass();
                            io.reactivex.internal.disposables.d.a(hVar2);
                            return;
                        }
                        vVar.onNext(hVar);
                        if (jRequested != Long.MAX_VALUE) {
                            d(1L);
                        }
                    }
                } else {
                    hVar.onNext(objPoll);
                }
            }
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.B2 = true;
            if (b()) {
                j();
            }
            this.f103262y2.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.C2 = th;
            this.B2 = true;
            if (b()) {
                j();
            }
            this.f103262y2.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (this.K2) {
                return;
            }
            if (f()) {
                this.I2.onNext(t10);
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f103263z2.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            j();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.H2, wVar)) {
                this.H2 = wVar;
                this.I2 = io.reactivex.processors.h.k(this.G2);
                org.reactivestreams.v<? super V> vVar = this.f103262y2;
                vVar.onSubscribe(this);
                long jRequested = requested();
                if (jRequested == 0) {
                    this.A2 = true;
                    wVar.cancel();
                    vVar.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
                    return;
                }
                vVar.onNext(this.I2);
                if (jRequested != Long.MAX_VALUE) {
                    d(1L);
                }
                if (!this.A2) {
                    io.reactivex.internal.disposables.h hVar = this.J2;
                    io.reactivex.j0 j0Var = this.F2;
                    long j10 = this.D2;
                    io.reactivex.disposables.c cVarH = j0Var.h(this, j10, j10, this.E2);
                    hVar.getClass();
                    if (io.reactivex.internal.disposables.d.c(hVar, cVarH)) {
                        wVar.request(Long.MAX_VALUE);
                    }
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.A2) {
                this.K2 = true;
            }
            this.f103263z2.offer((U) L2);
            if (b()) {
                j();
            }
        }
    }

    /* JADX INFO: compiled from: FlowableWindowTimed.java */
    static final class c<T> extends io.reactivex.internal.subscribers.n<T, Object, io.reactivex.l<T>> implements org.reactivestreams.w, Runnable {
        final long D2;
        final long E2;
        final TimeUnit F2;
        final j0.c G2;
        final int H2;
        final List<io.reactivex.processors.h<T>> I2;
        org.reactivestreams.w J2;
        volatile boolean K2;

        /* JADX INFO: compiled from: FlowableWindowTimed.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final io.reactivex.processors.h<T> f100595a;

            a(io.reactivex.processors.h<T> hVar) {
                this.f100595a = hVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.j(this.f100595a);
            }
        }

        /* JADX INFO: compiled from: FlowableWindowTimed.java */
        static final class b<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.processors.h<T> f100597a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final boolean f100598b;

            b(io.reactivex.processors.h<T> hVar, boolean z10) {
                this.f100597a = hVar;
                this.f100598b = z10;
            }
        }

        c(org.reactivestreams.v<? super io.reactivex.l<T>> vVar, long j10, long j11, TimeUnit timeUnit, j0.c cVar, int i10) {
            super(vVar, new io.reactivex.internal.queue.a());
            this.D2 = j10;
            this.E2 = j11;
            this.F2 = timeUnit;
            this.G2 = cVar;
            this.H2 = i10;
            this.I2 = new LinkedList();
        }

        @Override // org.reactivestreams.w
        public void cancel() {
            this.A2 = true;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void j(io.reactivex.processors.h<T> hVar) {
            this.f103263z2.offer((U) new b(hVar, false));
            if (b()) {
                k();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void k() {
            rb.o oVar = this.f103263z2;
            org.reactivestreams.v<? super V> vVar = this.f103262y2;
            List<io.reactivex.processors.h<T>> list = this.I2;
            int iA = 1;
            while (!this.K2) {
                boolean z10 = this.B2;
                Object objPoll = oVar.poll();
                boolean z11 = objPoll == null;
                boolean z12 = objPoll instanceof b;
                if (z10 && (z11 || z12)) {
                    oVar.clear();
                    Throwable th = this.C2;
                    if (th != null) {
                        Iterator<io.reactivex.processors.h<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<io.reactivex.processors.h<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    this.G2.dispose();
                    return;
                }
                if (z11) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (z12) {
                    b bVar = (b) objPoll;
                    if (!bVar.f100598b) {
                        list.remove(bVar.f100597a);
                        bVar.f100597a.onComplete();
                        if (list.isEmpty() && this.A2) {
                            this.K2 = true;
                        }
                    } else if (!this.A2) {
                        long jRequested = requested();
                        if (jRequested != 0) {
                            io.reactivex.processors.h<T> hVarK = io.reactivex.processors.h.k(this.H2);
                            list.add(hVarK);
                            vVar.onNext(hVarK);
                            if (jRequested != Long.MAX_VALUE) {
                                d(1L);
                            }
                            this.G2.c(new a(hVarK), this.D2, this.F2);
                        } else {
                            vVar.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                        }
                    }
                } else {
                    Iterator<io.reactivex.processors.h<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.J2.cancel();
            oVar.clear();
            list.clear();
            this.G2.dispose();
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.B2 = true;
            if (b()) {
                k();
            }
            this.f103262y2.onComplete();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.C2 = th;
            this.B2 = true;
            if (b()) {
                k();
            }
            this.f103262y2.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.v
        public void onNext(T t10) {
            if (f()) {
                Iterator<io.reactivex.processors.h<T>> it = this.I2.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t10);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.f103263z2.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            k();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            if (io.reactivex.internal.subscriptions.j.k(this.J2, wVar)) {
                this.J2 = wVar;
                this.f103262y2.onSubscribe(this);
                if (!this.A2) {
                    long jRequested = requested();
                    if (jRequested == 0) {
                        wVar.cancel();
                        this.f103262y2.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
                        return;
                    }
                    io.reactivex.processors.h<T> hVarK = io.reactivex.processors.h.k(this.H2);
                    this.I2.add(hVarK);
                    this.f103262y2.onNext(hVarK);
                    if (jRequested != Long.MAX_VALUE) {
                        d(1L);
                    }
                    this.G2.c(new a(hVarK), this.D2, this.F2);
                    j0.c cVar = this.G2;
                    long j10 = this.E2;
                    cVar.d(this, j10, j10, this.F2);
                    wVar.request(Long.MAX_VALUE);
                }
            }
        }

        @Override // org.reactivestreams.w
        public void request(long j10) {
            i(j10);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            Object bVar = new b(io.reactivex.processors.h.k(this.H2), true);
            if (!this.A2) {
                this.f103263z2.offer((U) bVar);
            }
            if (b()) {
                k();
            }
        }
    }

    public z4(io.reactivex.l<T> lVar, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, long j12, int i10, boolean z10) {
        super(lVar);
        this.f100586b = j10;
        this.f100587c = j11;
        this.f100588d = timeUnit;
        this.f100589e = j0Var;
        this.f100590f = j12;
        this.f100591g = i10;
        this.f100592h = z10;
    }

    @Override // io.reactivex.l
    protected void subscribeActual(org.reactivestreams.v<? super io.reactivex.l<T>> vVar) {
        io.reactivex.subscribers.e eVar = new io.reactivex.subscribers.e(vVar, false);
        long j10 = this.f100586b;
        long j11 = this.f100587c;
        if (j10 != j11) {
            this.f98956a.subscribe((io.reactivex.q) new c(eVar, j10, j11, this.f100588d, this.f100589e.d(), this.f100591g));
            return;
        }
        long j12 = this.f100590f;
        if (j12 == Long.MAX_VALUE) {
            this.f98956a.subscribe((io.reactivex.q) new b(eVar, j10, this.f100588d, this.f100589e, this.f100591g));
        } else {
            this.f98956a.subscribe((io.reactivex.q) new a(eVar, j10, this.f100588d, this.f100589e, this.f100591g, j12, this.f100592h));
        }
    }
}