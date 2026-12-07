package net.time4j.engine;

import java.io.Serializable;
import net.time4j.engine.m0;

/* JADX INFO: compiled from: TimePoint.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class m0<U, T extends m0<U, T>> extends r<T> implements Comparable<T>, Serializable {
    private o0<T> N(U u10) {
        return z().p0(u10);
    }

    public static <U, T extends m0<U, T>> T O(T t10, T t11) {
        return t10.compareTo(t11) > 0 ? t10 : t11;
    }

    public static <U, T extends m0<U, T>> T P(T t10, T t11) {
        return t10.compareTo(t11) > 0 ? t11 : t10;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: L */
    public abstract int compareTo(T t10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // net.time4j.engine.r
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public abstract j0<U, T> z();

    public T Q(long j10, U u10) {
        return (T) S(net.time4j.base.c.k(j10), u10);
    }

    public T R(n0<? extends U> n0Var) {
        try {
            return (T) n0Var.a(A());
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException("Result beyond boundaries of time axis.");
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    public T S(long j10, U u10) {
        if (j10 == 0) {
            return A();
        }
        try {
            return N(u10).b(A(), j10);
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException("Result beyond boundaries of time axis.");
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    public T T(n0<? extends U> n0Var) {
        try {
            return (T) n0Var.b(A());
        } catch (IllegalArgumentException e10) {
            ArithmeticException arithmeticException = new ArithmeticException("Result beyond boundaries of time axis.");
            arithmeticException.initCause(e10);
            throw arithmeticException;
        }
    }

    public long U(T t10, U u10) {
        return N(u10).a(A(), t10);
    }

    public <P> P V(T t10, l0<? extends U, P> l0Var) {
        return l0Var.a(A(), t10);
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();
}