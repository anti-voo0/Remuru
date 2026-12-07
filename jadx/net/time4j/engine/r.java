package net.time4j.engine;

import java.util.Set;
import net.time4j.engine.r;

/* JADX INFO: compiled from: ChronoEntity.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class r<T extends r<T>> implements p {
    protected T A() {
        x<T> xVarZ = z();
        Class<T> clsD = xVarZ.D();
        if (clsD.isInstance(this)) {
            return clsD.cast(this);
        }
        for (q<?> qVar : xVarZ.N()) {
            if (clsD == qVar.getType()) {
                return clsD.cast(v(qVar));
            }
        }
        throw new IllegalStateException("Implementation error: Cannot find entity context.");
    }

    public Set<q<?>> B() {
        return z().N();
    }

    <V> a0<T, V> C(q<V> qVar) {
        return z().P(qVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean D(q<Integer> qVar, int i10) {
        e0<T> e0VarL = z().L(qVar);
        return e0VarL != null ? e0VarL.k(A(), i10) : F(qVar, Integer.valueOf(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean E(q<Long> qVar, long j10) {
        return F(qVar, Long.valueOf(j10));
    }

    public <V> boolean F(q<V> qVar, V v10) {
        if (qVar != null) {
            return o(qVar) && C(qVar).l(A(), v10);
        }
        throw new NullPointerException("Missing chronological element.");
    }

    public boolean G(o<? super T> oVar) {
        return oVar.test(A());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T H(q<Integer> qVar, int i10) {
        e0<T> e0VarL = z().L(qVar);
        return e0VarL != null ? (T) e0VarL.d(A(), i10, qVar.x()) : (T) J(qVar, Integer.valueOf(i10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T I(q<Long> qVar, long j10) {
        return (T) J(qVar, Long.valueOf(j10));
    }

    public <V> T J(q<V> qVar, V v10) {
        return (T) C(qVar).o(A(), v10, qVar.x());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T K(v<T> vVar) {
        return (T) vVar.apply(A());
    }

    @Override // net.time4j.engine.p
    public boolean f() {
        return false;
    }

    @Override // net.time4j.engine.p
    public <V> V i(q<V> qVar) {
        return (V) C(qVar).v(A());
    }

    @Override // net.time4j.engine.p
    public boolean o(q<?> qVar) {
        return z().V(qVar);
    }

    @Override // net.time4j.engine.p
    public <V> V p(q<V> qVar) {
        return (V) C(qVar).u(A());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // net.time4j.engine.p
    public int s(q<Integer> qVar) {
        e0<T> e0VarL = z().L(qVar);
        try {
            return e0VarL == null ? ((Integer) v(qVar)).intValue() : e0VarL.getInt(A());
        } catch (ChronoException unused) {
            return Integer.MIN_VALUE;
        }
    }

    @Override // net.time4j.engine.p
    public <V> V v(q<V> qVar) {
        return (V) C(qVar).p(A());
    }

    @Override // net.time4j.engine.p
    public net.time4j.tz.k x() {
        throw new ChronoException("Timezone not available: " + this);
    }

    public final <R> R y(t<? super T, R> tVar) {
        return tVar.apply(A());
    }

    protected abstract x<T> z();
}