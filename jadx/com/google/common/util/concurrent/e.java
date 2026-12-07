package com.google.common.util.concurrent;

import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.e;
import com.google.common.util.concurrent.j2;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;

/* JADX INFO: compiled from: AbstractExecutionThreadService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class e implements j2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s1 f84829b = new s1(e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j2 f84830a = new a();

    /* JADX INFO: compiled from: AbstractExecutionThreadService.java */
    class a extends q {
        a() {
        }

        public static /* synthetic */ void z(a aVar) {
            aVar.getClass();
            try {
                e.this.getClass();
                aVar.u();
                if (aVar.isRunning()) {
                    try {
                        e.this.l();
                    } catch (Throwable th) {
                        f2.b(th);
                        try {
                            e.this.getClass();
                        } catch (Exception e10) {
                            f2.b(e10);
                            e.f84829b.a().log(Level.WARNING, "Error while attempting to shut down the service after failure.", (Throwable) e10);
                        }
                        aVar.t(th);
                        return;
                    }
                }
                e.this.getClass();
                aVar.v();
            } catch (Throwable th2) {
                f2.b(th2);
                aVar.t(th2);
            }
        }

        @Override // com.google.common.util.concurrent.q
        protected final void m() {
            ((a2.b) a2.q(e.this.k(), new com.google.common.base.s0() { // from class: com.google.common.util.concurrent.c
                @Override // com.google.common.base.s0
                public final Object get() {
                    return e.this.m();
                }
            })).execute(new Runnable() { // from class: com.google.common.util.concurrent.d
                @Override // java.lang.Runnable
                public final void run() {
                    e.a.z(this.f84826a);
                }
            });
        }

        @Override // com.google.common.util.concurrent.q
        protected void n() {
            e.this.getClass();
        }

        @Override // com.google.common.util.concurrent.q
        public String toString() {
            return e.this.toString();
        }
    }

    protected e() {
    }

    @Override // com.google.common.util.concurrent.j2
    public final void a(j2.a listener, Executor executor) {
        this.f84830a.a(listener, executor);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void b(long timeout, TimeUnit unit) throws TimeoutException {
        this.f84830a.b(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void c(long timeout, TimeUnit unit) throws TimeoutException {
        this.f84830a.c(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void d() {
        this.f84830a.d();
    }

    @Override // com.google.common.util.concurrent.j2
    public final Throwable e() {
        return this.f84830a.e();
    }

    @Override // com.google.common.util.concurrent.j2
    public final void f() {
        this.f84830a.f();
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 g() {
        this.f84830a.g();
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 h() {
        this.f84830a.h();
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    public final boolean isRunning() {
        return this.f84830a.isRunning();
    }

    protected Executor k() {
        return new Executor() { // from class: com.google.common.util.concurrent.b
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                a2.n(this.f84813a.m(), runnable).start();
            }
        };
    }

    protected abstract void l() throws Exception;

    /* JADX INFO: Access modifiers changed from: protected */
    public String m() {
        return getClass().getSimpleName();
    }

    protected void n() throws Exception {
    }

    protected void o() throws Exception {
    }

    protected void p() {
    }

    @Override // com.google.common.util.concurrent.j2
    public final j2.b state() {
        return this.f84830a.state();
    }

    public String toString() {
        return m() + " [" + this.f84830a.state() + "]";
    }
}