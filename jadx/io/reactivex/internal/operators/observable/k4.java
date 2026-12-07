package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableWindowTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k4<T> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.b0<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f101781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final TimeUnit f101782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final io.reactivex.j0 f101783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f101784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final int f101785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f101786h;

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    static final class a<T> extends io.reactivex.internal.observers.v<T, Object, io.reactivex.b0<T>> implements io.reactivex.disposables.c {
        final long M;
        final TimeUnit Q;
        long Q1;
        final io.reactivex.j0 X;
        final int Y;
        final boolean Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        final long f101787p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        final j0.c f101788p1;

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        long f101789p2;

        /* JADX INFO: renamed from: w2, reason: collision with root package name */
        io.reactivex.disposables.c f101790w2;

        /* JADX INFO: renamed from: x2, reason: collision with root package name */
        io.reactivex.subjects.j<T> f101791x2;

        /* JADX INFO: renamed from: y2, reason: collision with root package name */
        volatile boolean f101792y2;

        /* JADX INFO: renamed from: z2, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101793z2;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.k4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        static final class RunnableC1117a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final long f101794a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final a<?> f101795b;

            RunnableC1117a(long j10, a<?> aVar) {
                this.f101794a = j10;
                this.f101795b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a<?> aVar = this.f101795b;
                if (((io.reactivex.internal.observers.v) aVar).H) {
                    aVar.f101792y2 = true;
                } else {
                    ((io.reactivex.internal.observers.v) aVar).G.offer(this);
                }
                if (aVar.b()) {
                    aVar.k();
                }
            }
        }

        a(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10, long j11, boolean z10) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.f101793z2 = new io.reactivex.internal.disposables.h();
            this.M = j10;
            this.Q = timeUnit;
            this.X = j0Var;
            this.Y = i10;
            this.f101787p0 = j11;
            this.Z = z10;
            if (z10) {
                this.f101788p1 = j0Var.d();
            } else {
                this.f101788p1 = null;
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.H = true;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
        }

        void j() {
            io.reactivex.internal.disposables.d.a(this.f101793z2);
            j0.c cVar = this.f101788p1;
            if (cVar != null) {
                cVar.dispose();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.j<T>] */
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
        void k() {
            io.reactivex.internal.queue.a aVar = (io.reactivex.internal.queue.a) this.G;
            io.reactivex.i0<? super V> i0Var = this.F;
            io.reactivex.subjects.j<T> jVar = this.f101791x2;
            int iA = 1;
            while (!this.f101792y2) {
                boolean z10 = this.I;
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                boolean z12 = objPoll instanceof RunnableC1117a;
                if (z10 && (z11 || z12)) {
                    this.f101791x2 = null;
                    aVar.clear();
                    Throwable th = this.L;
                    if (th != null) {
                        jVar.onError(th);
                    } else {
                        jVar.onComplete();
                    }
                    j();
                    return;
                }
                if (z11) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (z12) {
                    RunnableC1117a runnableC1117a = (RunnableC1117a) objPoll;
                    if (!this.Z || this.f101789p2 == runnableC1117a.f101794a) {
                        jVar.onComplete();
                        this.Q1 = 0L;
                        jVar = (io.reactivex.subjects.j<T>) io.reactivex.subjects.j.n8(this.Y);
                        this.f101791x2 = jVar;
                        i0Var.onNext(jVar);
                    }
                } else {
                    jVar.onNext(objPoll);
                    long j10 = this.Q1 + 1;
                    if (j10 >= this.f101787p0) {
                        this.f101789p2++;
                        this.Q1 = 0L;
                        jVar.onComplete();
                        jVar = (io.reactivex.subjects.j<T>) io.reactivex.subjects.j.n8(this.Y);
                        this.f101791x2 = jVar;
                        this.F.onNext(jVar);
                        if (this.Z) {
                            io.reactivex.disposables.c cVar = this.f101793z2.get();
                            cVar.dispose();
                            j0.c cVar2 = this.f101788p1;
                            RunnableC1117a runnableC1117a2 = new RunnableC1117a(this.f101789p2, this);
                            long j11 = this.M;
                            io.reactivex.disposables.c cVarD = cVar2.d(runnableC1117a2, j11, j11, this.Q);
                            if (!this.f101793z2.compareAndSet(cVar, cVarD)) {
                                cVarD.dispose();
                            }
                        }
                    } else {
                        this.Q1 = j10;
                    }
                }
            }
            this.f101790w2.dispose();
            aVar.clear();
            j();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.I = true;
            if (b()) {
                k();
            }
            this.F.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.L = th;
            this.I = true;
            if (b()) {
                k();
            }
            this.F.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101792y2) {
                return;
            }
            if (e()) {
                io.reactivex.subjects.j<T> jVar = this.f101791x2;
                jVar.onNext(t10);
                long j10 = this.Q1 + 1;
                if (j10 >= this.f101787p0) {
                    this.f101789p2++;
                    this.Q1 = 0L;
                    jVar.onComplete();
                    io.reactivex.subjects.j<T> jVarN8 = io.reactivex.subjects.j.n8(this.Y);
                    this.f101791x2 = jVarN8;
                    this.F.onNext(jVarN8);
                    if (this.Z) {
                        this.f101793z2.get().dispose();
                        j0.c cVar = this.f101788p1;
                        RunnableC1117a runnableC1117a = new RunnableC1117a(this.f101789p2, this);
                        long j11 = this.M;
                        io.reactivex.internal.disposables.d.c(this.f101793z2, cVar.d(runnableC1117a, j11, j11, this.Q));
                    }
                } else {
                    this.Q1 = j10;
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.G.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            k();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.disposables.c cVarH;
            if (io.reactivex.internal.disposables.d.h(this.f101790w2, cVar)) {
                this.f101790w2 = cVar;
                io.reactivex.i0<? super V> i0Var = this.F;
                i0Var.onSubscribe(this);
                if (this.H) {
                    return;
                }
                io.reactivex.subjects.j<T> jVarN8 = io.reactivex.subjects.j.n8(this.Y);
                this.f101791x2 = jVarN8;
                i0Var.onNext(jVarN8);
                RunnableC1117a runnableC1117a = new RunnableC1117a(this.f101789p2, this);
                if (this.Z) {
                    j0.c cVar2 = this.f101788p1;
                    long j10 = this.M;
                    cVarH = cVar2.d(runnableC1117a, j10, j10, this.Q);
                } else {
                    io.reactivex.j0 j0Var = this.X;
                    long j11 = this.M;
                    cVarH = j0Var.h(runnableC1117a, j11, j11, this.Q);
                }
                io.reactivex.internal.disposables.h hVar = this.f101793z2;
                hVar.getClass();
                io.reactivex.internal.disposables.d.c(hVar, cVarH);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    static final class b<T> extends io.reactivex.internal.observers.v<T, Object, io.reactivex.b0<T>> implements io.reactivex.i0<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: p2, reason: collision with root package name */
        static final Object f101796p2 = new Object();
        final long M;
        final TimeUnit Q;
        volatile boolean Q1;
        final io.reactivex.j0 X;
        final int Y;
        io.reactivex.disposables.c Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        io.reactivex.subjects.j<T> f101797p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f101798p1;

        b(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, int i10) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.f101798p1 = new io.reactivex.internal.disposables.h();
            this.M = j10;
            this.Q = timeUnit;
            this.X = j0Var;
            this.Y = i10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.H = true;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
        
            r0 = r7.f101798p1;
            r0.getClass();
            io.reactivex.internal.disposables.d.a(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r7.f101797p0 = null;
            r0.clear();
            r0 = r7.L;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0021, code lost:
        
            if (r0 == null) goto L11;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.j<T>] */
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
        void h() {
            io.reactivex.internal.queue.a aVar = (io.reactivex.internal.queue.a) this.G;
            io.reactivex.i0<? super V> i0Var = this.F;
            io.reactivex.subjects.j<T> jVar = this.f101797p0;
            int iA = 1;
            while (true) {
                boolean z10 = this.Q1;
                boolean z11 = this.I;
                Object objPoll = aVar.poll();
                if (z11 && (objPoll == null || objPoll == f101796p2)) {
                    break;
                }
                if (objPoll == null) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (objPoll == f101796p2) {
                    jVar.onComplete();
                    if (z10) {
                        this.Z.dispose();
                    } else {
                        jVar = (io.reactivex.subjects.j<T>) io.reactivex.subjects.j.n8(this.Y);
                        this.f101797p0 = jVar;
                        i0Var.onNext(jVar);
                    }
                } else {
                    jVar.onNext(objPoll);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.I = true;
            if (b()) {
                h();
            }
            this.F.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.L = th;
            this.I = true;
            if (b()) {
                h();
            }
            this.F.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.Q1) {
                return;
            }
            if (e()) {
                this.f101797p0.onNext(t10);
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.G.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            h();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.Z, cVar)) {
                this.Z = cVar;
                this.f101797p0 = io.reactivex.subjects.j.n8(this.Y);
                io.reactivex.i0<? super V> i0Var = this.F;
                i0Var.onSubscribe(this);
                i0Var.onNext(this.f101797p0);
                if (!this.H) {
                    io.reactivex.j0 j0Var = this.X;
                    long j10 = this.M;
                    io.reactivex.disposables.c cVarH = j0Var.h(this, j10, j10, this.Q);
                    io.reactivex.internal.disposables.h hVar = this.f101798p1;
                    hVar.getClass();
                    io.reactivex.internal.disposables.d.c(hVar, cVarH);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            if (this.H) {
                this.Q1 = true;
            }
            this.G.offer((U) f101796p2);
            if (b()) {
                h();
            }
        }
    }

    /* JADX INFO: compiled from: ObservableWindowTimed.java */
    static final class c<T> extends io.reactivex.internal.observers.v<T, Object, io.reactivex.b0<T>> implements io.reactivex.disposables.c, Runnable {
        final long M;
        final long Q;
        volatile boolean Q1;
        final TimeUnit X;
        final j0.c Y;
        final int Z;

        /* JADX INFO: renamed from: p0, reason: collision with root package name */
        final List<io.reactivex.subjects.j<T>> f101799p0;

        /* JADX INFO: renamed from: p1, reason: collision with root package name */
        io.reactivex.disposables.c f101800p1;

        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        final class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final io.reactivex.subjects.j<T> f101801a;

            a(io.reactivex.subjects.j<T> jVar) {
                this.f101801a = jVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.h(this.f101801a);
            }
        }

        /* JADX INFO: compiled from: ObservableWindowTimed.java */
        static final class b<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.subjects.j<T> f101803a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final boolean f101804b;

            b(io.reactivex.subjects.j<T> jVar, boolean z10) {
                this.f101803a = jVar;
                this.f101804b = z10;
            }
        }

        c(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var, long j10, long j11, TimeUnit timeUnit, j0.c cVar, int i10) {
            super(i0Var, new io.reactivex.internal.queue.a());
            this.M = j10;
            this.Q = j11;
            this.X = timeUnit;
            this.Y = cVar;
            this.Z = i10;
            this.f101799p0 = new LinkedList();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.H = true;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void h(io.reactivex.subjects.j<T> jVar) {
            this.G.offer((U) new b(jVar, false));
            if (b()) {
                i();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        void i() {
            io.reactivex.internal.queue.a aVar = (io.reactivex.internal.queue.a) this.G;
            io.reactivex.i0<? super V> i0Var = this.F;
            List<io.reactivex.subjects.j<T>> list = this.f101799p0;
            int iA = 1;
            while (!this.Q1) {
                boolean z10 = this.I;
                Object objPoll = aVar.poll();
                boolean z11 = objPoll == null;
                boolean z12 = objPoll instanceof b;
                if (z10 && (z11 || z12)) {
                    aVar.clear();
                    Throwable th = this.L;
                    if (th != null) {
                        Iterator<io.reactivex.subjects.j<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<io.reactivex.subjects.j<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    this.Y.dispose();
                    return;
                }
                if (z11) {
                    iA = a(-iA);
                    if (iA == 0) {
                        return;
                    }
                } else if (z12) {
                    b bVar = (b) objPoll;
                    if (!bVar.f101804b) {
                        list.remove(bVar.f101803a);
                        bVar.f101803a.onComplete();
                        if (list.isEmpty() && this.H) {
                            this.Q1 = true;
                        }
                    } else if (!this.H) {
                        io.reactivex.subjects.j<T> jVarN8 = io.reactivex.subjects.j.n8(this.Z);
                        list.add(jVarN8);
                        i0Var.onNext(jVarN8);
                        this.Y.c(new a(jVarN8), this.M, this.X);
                    }
                } else {
                    Iterator<io.reactivex.subjects.j<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.f101800p1.dispose();
            aVar.clear();
            list.clear();
            this.Y.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.H;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.I = true;
            if (b()) {
                i();
            }
            this.F.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.L = th;
            this.I = true;
            if (b()) {
                i();
            }
            this.F.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (e()) {
                Iterator<io.reactivex.subjects.j<T>> it = this.f101799p0.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t10);
                }
                if (a(-1) == 0) {
                    return;
                }
            } else {
                this.G.offer((U) t10);
                if (!b()) {
                    return;
                }
            }
            i();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101800p1, cVar)) {
                this.f101800p1 = cVar;
                this.F.onSubscribe(this);
                if (this.H) {
                    return;
                }
                io.reactivex.subjects.j<T> jVarN8 = io.reactivex.subjects.j.n8(this.Z);
                this.f101799p0.add(jVarN8);
                this.F.onNext(jVarN8);
                this.Y.c(new a(jVarN8), this.M, this.X);
                j0.c cVar2 = this.Y;
                long j10 = this.Q;
                cVar2.d(this, j10, j10, this.X);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            Object bVar = new b(io.reactivex.subjects.j.n8(this.Z), true);
            if (!this.H) {
                this.G.offer((U) bVar);
            }
            if (b()) {
                i();
            }
        }
    }

    public k4(io.reactivex.g0<T> g0Var, long j10, long j11, TimeUnit timeUnit, io.reactivex.j0 j0Var, long j12, int i10, boolean z10) {
        super(g0Var);
        this.f101780b = j10;
        this.f101781c = j11;
        this.f101782d = timeUnit;
        this.f101783e = j0Var;
        this.f101784f = j12;
        this.f101785g = i10;
        this.f101786h = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.b0<T>> i0Var) {
        io.reactivex.observers.m mVar = new io.reactivex.observers.m(i0Var, false);
        long j10 = this.f101780b;
        long j11 = this.f101781c;
        if (j10 != j11) {
            this.f101221a.b(new c(mVar, j10, j11, this.f101782d, this.f101783e.d(), this.f101785g));
            return;
        }
        long j12 = this.f101784f;
        if (j12 == Long.MAX_VALUE) {
            this.f101221a.b(new b(mVar, j10, this.f101782d, this.f101783e, this.f101785g));
        } else {
            this.f101221a.b(new a(mVar, j10, this.f101782d, this.f101783e, this.f101785g, j12, this.f101786h));
        }
    }
}