package com.google.common.util.concurrent;

import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.i;
import com.google.common.util.concurrent.j2;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: AbstractIdleService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public abstract class i implements j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.common.base.s0<String> f84889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j2 f84890b;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AbstractIdleService.java */
    final class b extends q {
        private b() {
        }

        public static /* synthetic */ void y(b bVar) {
            bVar.getClass();
            try {
                i.this.m();
                bVar.v();
            } catch (Throwable th) {
                f2.b(th);
                bVar.t(th);
            }
        }

        public static /* synthetic */ void z(b bVar) {
            bVar.getClass();
            try {
                i.this.n();
                bVar.u();
            } catch (Throwable th) {
                f2.b(th);
                bVar.t(th);
            }
        }

        @Override // com.google.common.util.concurrent.q
        protected final void m() {
            ((a2.b) a2.q(i.this.k(), i.this.f84889a)).execute(new Runnable() { // from class: com.google.common.util.concurrent.k
                @Override // java.lang.Runnable
                public final void run() {
                    i.b.z(this.f84970a);
                }
            });
        }

        @Override // com.google.common.util.concurrent.q
        protected final void n() {
            ((a2.b) a2.q(i.this.k(), i.this.f84889a)).execute(new Runnable() { // from class: com.google.common.util.concurrent.j
                @Override // java.lang.Runnable
                public final void run() {
                    i.b.y(this.f84969a);
                }
            });
        }

        @Override // com.google.common.util.concurrent.q
        public String toString() {
            return i.this.toString();
        }
    }

    /* JADX INFO: compiled from: AbstractIdleService.java */
    private final class c implements com.google.common.base.s0<String> {
        private c() {
        }

        @Override // com.google.common.base.s0
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String get() {
            return i.this.l() + " " + i.this.state();
        }
    }

    protected i() {
        this.f84889a = new c();
        this.f84890b = new b();
    }

    @Override // com.google.common.util.concurrent.j2
    public final void a(j2.a listener, Executor executor) {
        this.f84890b.a(listener, executor);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void b(long timeout, TimeUnit unit) throws TimeoutException {
        this.f84890b.b(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void c(long timeout, TimeUnit unit) throws TimeoutException {
        this.f84890b.c(timeout, unit);
    }

    @Override // com.google.common.util.concurrent.j2
    public final void d() {
        this.f84890b.d();
    }

    @Override // com.google.common.util.concurrent.j2
    public final Throwable e() {
        return this.f84890b.e();
    }

    @Override // com.google.common.util.concurrent.j2
    public final void f() {
        this.f84890b.f();
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 g() {
        this.f84890b.g();
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    @y5.a
    public final j2 h() {
        this.f84890b.h();
        return this;
    }

    @Override // com.google.common.util.concurrent.j2
    public final boolean isRunning() {
        return this.f84890b.isRunning();
    }

    protected Executor k() {
        return new Executor() { // from class: com.google.common.util.concurrent.h
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                a2.n((String) this.f84871a.f84889a.get(), runnable).start();
            }
        };
    }

    protected String l() {
        return getClass().getSimpleName();
    }

    protected abstract void m() throws Exception;

    protected abstract void n() throws Exception;

    @Override // com.google.common.util.concurrent.j2
    public final j2.b state() {
        return this.f84890b.state();
    }

    public String toString() {
        return l() + " [" + this.f84890b.state() + "]";
    }
}