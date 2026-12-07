package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.p0;
import com.annimon.stream.function.q;
import com.annimon.stream.function.q0;
import com.annimon.stream.function.r0;
import com.annimon.stream.function.s0;
import com.annimon.stream.function.u0;
import com.annimon.stream.function.v0;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: OptionalLong.java */
/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f73216c = new n();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f73217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f73218b;

    private n() {
        this.f73217a = false;
        this.f73218b = 0L;
    }

    public static n b() {
        return f73216c;
    }

    public static n o(long j10) {
        return new n(j10);
    }

    public static n p(Long l10) {
        return l10 == null ? f73216c : new n(l10.longValue());
    }

    public <R> R a(q<n, R> qVar) {
        qVar.getClass();
        return (R) qVar.apply(this);
    }

    public n c(Runnable runnable) {
        if (!this.f73217a) {
            runnable.run();
        }
        return this;
    }

    public n d(p0 p0Var) {
        h(p0Var);
        return this;
    }

    public n e(r0 r0Var) {
        return (this.f73217a && !r0Var.a(this.f73218b)) ? f73216c : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        boolean z10 = this.f73217a;
        return (z10 && nVar.f73217a) ? this.f73218b == nVar.f73218b : z10 == nVar.f73217a;
    }

    public n f(r0 r0Var) {
        return e(r0.a.b(r0Var));
    }

    public long g() {
        return t();
    }

    public void h(p0 p0Var) {
        if (this.f73217a) {
            p0Var.b(this.f73218b);
        }
    }

    public int hashCode() {
        if (this.f73217a) {
            return Long.valueOf(this.f73218b).hashCode();
        }
        return 0;
    }

    public void i(p0 p0Var, Runnable runnable) {
        if (this.f73217a) {
            p0Var.b(this.f73218b);
        } else {
            runnable.run();
        }
    }

    public boolean j() {
        return !this.f73217a;
    }

    public boolean k() {
        return this.f73217a;
    }

    public n l(v0 v0Var) {
        if (!this.f73217a) {
            return f73216c;
        }
        v0Var.getClass();
        return new n(v0Var.a(this.f73218b));
    }

    public m m(u0 u0Var) {
        if (!this.f73217a) {
            return m.b();
        }
        u0Var.getClass();
        return m.p(u0Var.a(this.f73218b));
    }

    public <U> j<U> n(q0<U> q0Var) {
        if (!this.f73217a) {
            return j.b();
        }
        q0Var.getClass();
        return j.s(q0Var.a(this.f73218b));
    }

    public n q(a1<n> a1Var) {
        if (this.f73217a) {
            return this;
        }
        a1Var.getClass();
        Object obj = a1Var.get();
        obj.getClass();
        return (n) obj;
    }

    public long r(long j10) {
        return this.f73217a ? this.f73218b : j10;
    }

    public long s(s0 s0Var) {
        return this.f73217a ? this.f73218b : s0Var.a();
    }

    public long t() {
        if (this.f73217a) {
            return this.f73218b;
        }
        throw new NoSuchElementException("No value present");
    }

    public String toString() {
        return this.f73217a ? String.format("OptionalLong[%s]", Long.valueOf(this.f73218b)) : "OptionalLong.empty";
    }

    public <X extends Throwable> long u(a1<X> a1Var) throws Throwable {
        if (this.f73217a) {
            return this.f73218b;
        }
        throw ((Throwable) a1Var.get());
    }

    public h v() {
        return !this.f73217a ? h.k() : h.c0(this.f73218b);
    }

    private n(long j10) {
        this.f73217a = true;
        this.f73218b = j10;
    }
}