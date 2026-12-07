package net.time4j.engine;

import net.time4j.engine.n;

/* JADX INFO: compiled from: Calendrical.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class n<U, D extends n<U, D>> extends m0<U, D> implements h {
    private l<D> Y() {
        return (l<D>) z().y();
    }

    private <T> T g0(l<T> lVar, String str) {
        long jD = d();
        if (lVar.g() <= jD && lVar.e() >= jD) {
            return lVar.f(jD);
        }
        throw new ArithmeticException("Cannot transform <" + jD + "> to: " + str);
    }

    protected int W(h hVar) {
        long jD = d();
        long jD2 = hVar.d();
        if (jD < jD2) {
            return -1;
        }
        return jD == jD2 ? 0 : 1;
    }

    @Override // net.time4j.engine.m0, java.lang.Comparable
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public int compareTo(D d10) {
        if (z().D() == d10.z().D()) {
            return W(d10);
        }
        throw new ClassCastException("Cannot compare different types of dates, use instance of EpochDays as comparator instead.");
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public boolean n(h hVar) {
        return W(hVar) > 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public boolean h(h hVar) {
        return W(hVar) < 0;
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public boolean r(h hVar) {
        return this == hVar || W(hVar) == 0;
    }

    public long d() {
        return Y().a(A());
    }

    public D d0(i iVar) {
        return (D) f0(i.i(net.time4j.base.c.k(iVar.d())));
    }

    @Override // net.time4j.engine.m0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return z().D() == nVar.z().D() && d() == nVar.d();
    }

    public D f0(i iVar) {
        long jF = net.time4j.base.c.f(d(), iVar.d());
        try {
            return Y().f(jF);
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException(androidx.camera.camera2.internal.u.a("Out of range: ", jF));
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    public <T extends m<T>> T h0(Class<T> cls, String str) {
        String name = cls.getName();
        x xVarW = x.W(cls);
        if (xVarW != null) {
            return (T) g0(xVarW.A(str), name);
        }
        throw new IllegalArgumentException("Cannot find any chronology for given target type: ".concat(name));
    }

    @Override // net.time4j.engine.m0
    public int hashCode() {
        long jD = d();
        return (int) (jD ^ (jD >>> 32));
    }

    public <T extends m<T>> T i0(Class<T> cls, q0 q0Var) {
        return (T) h0(cls, q0Var.t());
    }

    public <T extends n<?, T>> T j0(Class<T> cls) {
        String name = cls.getName();
        x xVarW = x.W(cls);
        if (xVarW != null) {
            return (T) g0(xVarW.y(), name);
        }
        throw new IllegalArgumentException("Cannot find any chronology for given target type: ".concat(name));
    }
}