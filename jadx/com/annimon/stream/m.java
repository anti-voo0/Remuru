package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.h0;
import com.annimon.stream.function.i0;
import com.annimon.stream.function.j0;
import com.annimon.stream.function.k0;
import com.annimon.stream.function.l0;
import com.annimon.stream.function.m0;
import com.annimon.stream.function.n0;
import com.annimon.stream.function.q;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: OptionalInt.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final m f73213c = new m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f73214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f73215b;

    private m() {
        this.f73214a = false;
        this.f73215b = 0;
    }

    public static m b() {
        return f73213c;
    }

    public static m p(int i10) {
        return new m(i10);
    }

    public static m q(Integer num) {
        return num == null ? f73213c : new m(num.intValue());
    }

    public <R> R a(q<m, R> qVar) {
        qVar.getClass();
        return (R) qVar.apply(this);
    }

    public m c(Runnable runnable) {
        if (!this.f73214a) {
            runnable.run();
        }
        return this;
    }

    public m d(h0 h0Var) {
        h(h0Var);
        return this;
    }

    public m e(j0 j0Var) {
        return (this.f73214a && !j0Var.a(this.f73215b)) ? f73213c : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        boolean z10 = this.f73214a;
        return (z10 && mVar.f73214a) ? this.f73215b == mVar.f73215b : z10 == mVar.f73214a;
    }

    public m f(j0 j0Var) {
        return e(j0.a.b(j0Var));
    }

    public int g() {
        return u();
    }

    public void h(h0 h0Var) {
        if (this.f73214a) {
            h0Var.accept(this.f73215b);
        }
    }

    public int hashCode() {
        if (this.f73214a) {
            return this.f73215b;
        }
        return 0;
    }

    public void i(h0 h0Var, Runnable runnable) {
        if (this.f73214a) {
            h0Var.accept(this.f73215b);
        } else {
            runnable.run();
        }
    }

    public boolean j() {
        return !this.f73214a;
    }

    public boolean k() {
        return this.f73214a;
    }

    public m l(n0 n0Var) {
        return !this.f73214a ? f73213c : new m(n0Var.applyAsInt(this.f73215b));
    }

    public l m(l0 l0Var) {
        return !this.f73214a ? l.b() : l.p(l0Var.a(this.f73215b));
    }

    public n n(m0 m0Var) {
        return !this.f73214a ? n.b() : n.o(m0Var.a(this.f73215b));
    }

    public <U> j<U> o(i0<U> i0Var) {
        return !this.f73214a ? j.b() : j.s(i0Var.apply(this.f73215b));
    }

    public m r(a1<m> a1Var) {
        if (this.f73214a) {
            return this;
        }
        a1Var.getClass();
        Object obj = a1Var.get();
        obj.getClass();
        return (m) obj;
    }

    public int s(int i10) {
        return this.f73214a ? this.f73215b : i10;
    }

    public int t(k0 k0Var) {
        return this.f73214a ? this.f73215b : k0Var.a();
    }

    public String toString() {
        return this.f73214a ? String.format("OptionalInt[%s]", Integer.valueOf(this.f73215b)) : "OptionalInt.empty";
    }

    public int u() {
        if (this.f73214a) {
            return this.f73215b;
        }
        throw new NoSuchElementException("No value present");
    }

    public <X extends Throwable> int v(a1<X> a1Var) throws Throwable {
        if (this.f73214a) {
            return this.f73215b;
        }
        throw ((Throwable) a1Var.get());
    }

    public g w() {
        return !this.f73214a ? g.k() : g.c0(this.f73215b);
    }

    private m(int i10) {
        this.f73214a = true;
        this.f73215b = i10;
    }
}