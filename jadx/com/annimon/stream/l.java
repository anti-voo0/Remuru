package com.annimon.stream;

import com.annimon.stream.function.a1;
import com.annimon.stream.function.l;
import com.annimon.stream.function.q;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: OptionalDouble.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l f73210c = new l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f73211a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final double f73212b;

    private l() {
        this.f73211a = false;
        this.f73212b = 0.0d;
    }

    public static l b() {
        return f73210c;
    }

    public static l p(double d10) {
        return new l(d10);
    }

    public static l q(Double d10) {
        return d10 == null ? f73210c : new l(d10.doubleValue());
    }

    public <R> R a(q<l, R> qVar) {
        qVar.getClass();
        return qVar.apply(this);
    }

    public l c(Runnable runnable) {
        if (!this.f73211a) {
            runnable.run();
        }
        return this;
    }

    public l d(com.annimon.stream.function.j jVar) {
        h(jVar);
        return this;
    }

    public l e(com.annimon.stream.function.l lVar) {
        return (this.f73211a && !lVar.a(this.f73212b)) ? f73210c : this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        boolean z10 = this.f73211a;
        return (z10 && lVar.f73211a) ? Double.compare(this.f73212b, lVar.f73212b) == 0 : z10 == lVar.f73211a;
    }

    public l f(com.annimon.stream.function.l lVar) {
        return e(l.a.b(lVar));
    }

    public double g() {
        return u();
    }

    public void h(com.annimon.stream.function.j jVar) {
        if (this.f73211a) {
            jVar.c(this.f73212b);
        }
    }

    public int hashCode() {
        if (this.f73211a) {
            return Double.valueOf(this.f73212b).hashCode();
        }
        return 0;
    }

    public void i(com.annimon.stream.function.j jVar, Runnable runnable) {
        if (this.f73211a) {
            jVar.c(this.f73212b);
        } else {
            runnable.run();
        }
    }

    public boolean j() {
        return !this.f73211a;
    }

    public boolean k() {
        return this.f73211a;
    }

    public l l(com.annimon.stream.function.p pVar) {
        if (!this.f73211a) {
            return f73210c;
        }
        pVar.getClass();
        return new l(pVar.applyAsDouble(this.f73212b));
    }

    public m m(com.annimon.stream.function.n nVar) {
        if (!this.f73211a) {
            return m.b();
        }
        nVar.getClass();
        return m.p(nVar.a(this.f73212b));
    }

    public n n(com.annimon.stream.function.o oVar) {
        if (!this.f73211a) {
            return n.b();
        }
        oVar.getClass();
        return n.o(oVar.a(this.f73212b));
    }

    public <U> j<U> o(com.annimon.stream.function.k<U> kVar) {
        if (!this.f73211a) {
            return j.b();
        }
        kVar.getClass();
        return j.s(kVar.a(this.f73212b));
    }

    public l r(a1<l> a1Var) {
        if (this.f73211a) {
            return this;
        }
        a1Var.getClass();
        l lVar = a1Var.get();
        lVar.getClass();
        return lVar;
    }

    public double s(double d10) {
        return this.f73211a ? this.f73212b : d10;
    }

    public double t(com.annimon.stream.function.m mVar) {
        return this.f73211a ? this.f73212b : mVar.a();
    }

    public String toString() {
        return this.f73211a ? String.format("OptionalDouble[%s]", Double.valueOf(this.f73212b)) : "OptionalDouble.empty";
    }

    public double u() {
        if (this.f73211a) {
            return this.f73212b;
        }
        throw new NoSuchElementException("No value present");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public <X extends Throwable> double v(a1<X> a1Var) throws Throwable {
        if (this.f73211a) {
            return this.f73212b;
        }
        throw a1Var.get();
    }

    public d w() {
        return !this.f73211a ? d.o() : d.d0(this.f73212b);
    }

    private l(double d10) {
        this.f73211a = true;
        this.f73212b = d10;
    }
}