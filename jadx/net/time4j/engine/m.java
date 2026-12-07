package net.time4j.engine;

import java.io.Serializable;
import net.time4j.engine.b0;
import net.time4j.engine.m;

/* JADX INFO: compiled from: CalendarVariant.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m<D extends m<D>> extends r<D> implements h, q0, Comparable<D>, Serializable {
    private <T> T T(l<T> lVar, String str) {
        long jD = d();
        if (lVar.g() <= jD && lVar.e() >= jD) {
            return lVar.f(jD);
        }
        throw new ArithmeticException("Cannot transform <" + jD + "> to: " + str);
    }

    @Override // net.time4j.engine.r
    <V> a0<D, V> C(q<V> qVar) {
        if (!(qVar instanceof b0)) {
            return super.C(qVar);
        }
        b0 b0Var = (b0) b0.class.cast(qVar);
        l<D> lVarM = M();
        b0Var.getClass();
        return new b0.a(b0Var, lVarM);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public int compareTo(D d10) {
        long jD = d();
        long jD2 = d10.d();
        if (jD < jD2) {
            return -1;
        }
        if (jD > jD2) {
            return 1;
        }
        return t().compareTo(d10.t());
    }

    protected l<D> M() {
        return (l<D>) z().A(t());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.r
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public abstract k<D> z();

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public boolean n(h hVar) {
        return d() > hVar.d();
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public boolean h(h hVar) {
        return d() < hVar.d();
    }

    @Override // net.time4j.engine.i0
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public boolean r(h hVar) {
        return d() == hVar.d();
    }

    public D R(i iVar) {
        return (D) S(i.i(net.time4j.base.c.k(iVar.d())));
    }

    public D S(i iVar) {
        long jF = net.time4j.base.c.f(d(), iVar.d());
        try {
            return M().f(jF);
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException(androidx.camera.camera2.internal.u.a("Out of range: ", jF));
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    public <T extends m<T>> T U(Class<T> cls, String str) {
        String name = cls.getName();
        x xVarW = x.W(cls);
        if (xVarW != null) {
            return (T) T(xVarW.A(str), name);
        }
        throw new IllegalArgumentException("Cannot find any chronology for given target type: ".concat(name));
    }

    public <T extends m<T>> T V(Class<T> cls, q0 q0Var) {
        return (T) U(cls, q0Var.t());
    }

    public <T extends n<?, T>> T W(Class<T> cls) {
        String name = cls.getName();
        x xVarW = x.W(cls);
        if (xVarW != null) {
            return (T) T(xVarW.y(), name);
        }
        throw new IllegalArgumentException("Cannot find any chronology for given target type: ".concat(name));
    }

    public D X(String str) {
        return str.equals(t()) ? A() : (D) U(z().D(), str);
    }

    public D Y(q0 q0Var) {
        return (D) X(q0Var.t());
    }

    public long d() {
        return M().a(A());
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();
}