package com.google.common.util.concurrent;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: compiled from: ListenerCallQueue.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
final class w1<L> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s1 f85149b = new s1(w1.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<b<L>> f85150a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: compiled from: ListenerCallQueue.java */
    interface a<L> {
        void a(L listener);
    }

    /* JADX INFO: compiled from: ListenerCallQueue.java */
    private static final class b<L> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final L f85151a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f85152b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.a("this")
        final Queue<a<L>> f85153c = new ArrayDeque();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z5.a("this")
        final Queue<Object> f85154d = new ArrayDeque();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @z5.a("this")
        boolean f85155e;

        b(L listener, Executor executor) {
            listener.getClass();
            this.f85151a = listener;
            executor.getClass();
            this.f85152b = executor;
        }

        synchronized void a(a<L> event, Object label) {
            this.f85153c.add(event);
            this.f85154d.add(label);
        }

        void b() throws Exception {
            boolean z10;
            synchronized (this) {
                try {
                    if (this.f85155e) {
                        z10 = false;
                    } else {
                        z10 = true;
                        this.f85155e = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z10) {
                try {
                    this.f85152b.execute(this);
                } catch (Exception e10) {
                    synchronized (this) {
                        this.f85155e = false;
                        w1.f85149b.a().log(Level.SEVERE, "Exception while running callbacks for " + this.f85151a + " on " + this.f85152b, (Throwable) e10);
                        throw e10;
                    }
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        
            r2.a(r9.f85151a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
        
            com.google.common.util.concurrent.w1.f85149b.a().log(java.util.logging.Level.SEVERE, "Exception while executing callback: " + r9.f85151a + " " + r3, (java.lang.Throwable) r2);
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            boolean z10;
            Throwable th;
            while (true) {
                boolean z11 = true;
                try {
                    synchronized (this) {
                        try {
                            com.google.common.base.j0.g0(this.f85155e);
                            a<L> aVarPoll = this.f85153c.poll();
                            Object objPoll = this.f85154d.poll();
                            if (aVarPoll == null) {
                                this.f85155e = false;
                                try {
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z10 = false;
                                }
                            }
                        } catch (Throwable th3) {
                            z10 = true;
                            th = th3;
                        }
                        while (true) {
                            try {
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        }
                    }
                    try {
                        throw th;
                    } catch (Throwable th5) {
                        boolean z12 = z10;
                        th = th5;
                        z11 = z12;
                        if (z11) {
                            synchronized (this) {
                                this.f85155e = false;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    if (z11) {
                    }
                    throw th;
                }
            }
        }
    }

    w1() {
    }

    private void f(a<L> event, Object label) {
        com.google.common.base.j0.F(event, "event");
        com.google.common.base.j0.F(label, "label");
        synchronized (this.f85150a) {
            try {
                Iterator<b<L>> it = this.f85150a.iterator();
                while (it.hasNext()) {
                    it.next().a(event, label);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(L listener, Executor executor) {
        com.google.common.base.j0.F(listener, "listener");
        com.google.common.base.j0.F(executor, "executor");
        this.f85150a.add(new b<>(listener, executor));
    }

    public void c() {
        for (int i10 = 0; i10 < this.f85150a.size(); i10++) {
            this.f85150a.get(i10).b();
        }
    }

    public void d(a<L> event) {
        f(event, event);
    }

    public void e(a<L> event, String label) {
        f(event, label);
    }
}