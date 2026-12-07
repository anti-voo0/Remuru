package com.google.common.util.concurrent;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ExecutionSequencer.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.d
@o0
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<t1<Void>> f85117a = new AtomicReference<>(o1.f85041b);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.b
    private e f85118b = new e();

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ExecutionSequencer.java */
    class a<T> implements w<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f85119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s0 f85120b;

        a(final s0 this$0, final Callable val$callable) {
            this.f85119a = val$callable;
            this.f85120b = this$0;
        }

        @Override // com.google.common.util.concurrent.w
        public t1<T> call() throws Exception {
            return h1.o(this.f85119a.call());
        }

        public String toString() {
            return this.f85119a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: ExecutionSequencer.java */
    class b<T> implements w<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f85121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w f85122b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ s0 f85123c;

        b(final s0 this$0, final d val$taskExecutor, final w val$callable) {
            this.f85121a = val$taskExecutor;
            this.f85122b = val$callable;
            this.f85123c = this$0;
        }

        @Override // com.google.common.util.concurrent.w
        public t1<T> call() throws Exception {
            return !this.f85121a.d() ? h1.m() : this.f85122b.call();
        }

        public String toString() {
            return this.f85122b.toString();
        }
    }

    /* JADX INFO: compiled from: ExecutionSequencer.java */
    enum c {
        NOT_RUN,
        CANCELLED,
        STARTED
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ExecutionSequencer.java */
    static final class d extends AtomicReference<c> implements Executor, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @tb.a
        s0 f85124a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        Executor f85125b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        Runnable f85126c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z5.b
        @tb.a
        Thread f85127d;

        /* synthetic */ d(Executor executor, s0 s0Var, a aVar) {
            this(executor, s0Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c() {
            return compareAndSet(c.NOT_RUN, c.CANCELLED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean d() {
            return compareAndSet(c.NOT_RUN, c.STARTED);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable task) {
            if (get() == c.CANCELLED) {
                this.f85125b = null;
                this.f85124a = null;
                return;
            }
            this.f85127d = Thread.currentThread();
            try {
                s0 s0Var = this.f85124a;
                Objects.requireNonNull(s0Var);
                e eVar = s0Var.f85118b;
                if (eVar.f85128a == this.f85127d) {
                    this.f85124a = null;
                    com.google.common.base.j0.g0(eVar.f85129b == null);
                    eVar.f85129b = task;
                    Executor executor = this.f85125b;
                    Objects.requireNonNull(executor);
                    eVar.f85130c = executor;
                    this.f85125b = null;
                } else {
                    Executor executor2 = this.f85125b;
                    Objects.requireNonNull(executor2);
                    this.f85125b = null;
                    this.f85126c = task;
                    executor2.execute(this);
                }
                this.f85127d = null;
            } catch (Throwable th) {
                this.f85127d = null;
                throw th;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Executor executor;
            Thread threadCurrentThread = Thread.currentThread();
            if (threadCurrentThread != this.f85127d) {
                Runnable runnable = this.f85126c;
                Objects.requireNonNull(runnable);
                this.f85126c = null;
                runnable.run();
                return;
            }
            e eVar = new e();
            eVar.f85128a = threadCurrentThread;
            s0 s0Var = this.f85124a;
            Objects.requireNonNull(s0Var);
            s0Var.f85118b = eVar;
            this.f85124a = null;
            try {
                Runnable runnable2 = this.f85126c;
                Objects.requireNonNull(runnable2);
                this.f85126c = null;
                runnable2.run();
                while (true) {
                    Runnable runnable3 = eVar.f85129b;
                    if (runnable3 == null || (executor = eVar.f85130c) == null) {
                        break;
                    }
                    eVar.f85129b = null;
                    eVar.f85130c = null;
                    executor.execute(runnable3);
                }
            } finally {
                eVar.f85128a = null;
            }
        }

        private d(Executor delegate, s0 sequencer) {
            super(c.NOT_RUN);
            this.f85125b = delegate;
            this.f85124a = sequencer;
        }
    }

    /* JADX INFO: compiled from: ExecutionSequencer.java */
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @z5.b
        @tb.a
        Thread f85128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @tb.a
        Runnable f85129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @tb.a
        Executor f85130c;

        private e() {
        }

        e(a aVar) {
        }
    }

    private s0() {
    }

    public static /* synthetic */ void a(b3 b3Var, m2 m2Var, t1 t1Var, t1 t1Var2, d dVar) {
        if (b3Var.isDone()) {
            m2Var.setFuture(t1Var);
        } else if (t1Var2.isCancelled() && dVar.c()) {
            b3Var.cancel(false);
        }
    }

    public static s0 d() {
        return new s0();
    }

    public <T> t1<T> e(Callable<T> callable, Executor executor) {
        callable.getClass();
        executor.getClass();
        return f(new a(this, callable), executor);
    }

    public <T> t1<T> f(w<T> callable, Executor executor) {
        callable.getClass();
        executor.getClass();
        final d dVar = new d(executor, this, null);
        b bVar = new b(this, dVar, callable);
        final m2 m2VarA = m2.a();
        final t1<Void> andSet = this.f85117a.getAndSet(m2VarA);
        final b3 b3VarI = b3.i(bVar);
        andSet.addListener(b3VarI, dVar);
        final t1<T> t1VarS = h1.s(b3VarI);
        Runnable runnable = new Runnable() { // from class: com.google.common.util.concurrent.r0
            @Override // java.lang.Runnable
            public final void run() {
                s0.a(b3VarI, m2VarA, andSet, t1VarS, dVar);
            }
        };
        m0 m0Var = m0.INSTANCE;
        t1VarS.addListener(runnable, m0Var);
        b3VarI.addListener(runnable, m0Var);
        return t1VarS;
    }
}