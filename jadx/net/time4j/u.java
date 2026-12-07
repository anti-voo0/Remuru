package net.time4j;

import net.time4j.engine.ChronoException;
import net.time4j.m0;

/* JADX INFO: compiled from: GeneralTimestamp.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u<C> implements net.time4j.engine.p, net.time4j.engine.q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.m<?> f114418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.n<?, ?> f114419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m0 f114420c;

    private u(net.time4j.engine.m<?> mVar, net.time4j.engine.n<?, ?> nVar, m0 m0Var) {
        if (m0Var.b() != 24) {
            this.f114418a = mVar;
            this.f114419b = nVar;
            this.f114420c = m0Var;
        } else {
            if (mVar == null) {
                this.f114418a = null;
                this.f114419b = nVar.f0(net.time4j.engine.i.i(1L));
            } else {
                this.f114418a = mVar.S(net.time4j.engine.i.i(1L));
                this.f114419b = null;
            }
            this.f114420c = m0.f114107p;
        }
    }

    /* JADX WARN: Incorrect types in method signature: <C:Lnet/time4j/engine/m<TC;>;>(TC;Lnet/time4j/m0;)Lnet/time4j/u<TC;>; */
    public static u e(net.time4j.engine.m mVar, m0 m0Var) {
        if (mVar != null) {
            return new u(mVar, null, m0Var);
        }
        throw new NullPointerException("Missing date component.");
    }

    /* JADX WARN: Incorrect types in method signature: <C:Lnet/time4j/engine/n<*TC;>;>(TC;Lnet/time4j/m0;)Lnet/time4j/u<TC;>; */
    public static u g(net.time4j.engine.n nVar, m0 m0Var) {
        if (nVar != null) {
            return new u(null, nVar, m0Var);
        }
        throw new NullPointerException("Missing date component.");
    }

    private net.time4j.engine.p l() {
        net.time4j.engine.m<?> mVar = this.f114418a;
        return mVar == null ? this.f114419b : mVar;
    }

    public d0 a(net.time4j.tz.p pVar, net.time4j.engine.g0 g0Var) {
        n0 n0VarE0;
        net.time4j.engine.m<?> mVar = this.f114418a;
        if (mVar == null) {
            l0 l0Var = (l0) this.f114419b.j0(l0.class);
            m0 m0Var = this.f114420c;
            l0Var.getClass();
            n0VarE0 = n0.E0(l0Var, m0Var);
        } else {
            l0 l0Var2 = (l0) mVar.W(l0.class);
            m0 m0Var2 = this.f114420c;
            l0Var2.getClass();
            n0VarE0 = n0.E0(l0Var2, m0Var2);
        }
        int iIntValue = ((Integer) this.f114420c.v(m0.C)).intValue() - g0Var.c(n0VarE0.i0(), pVar);
        if (iIntValue >= 86400) {
            n0VarE0 = n0VarE0.Q(1L, h.DAYS);
        } else if (iIntValue < 0) {
            n0VarE0 = n0VarE0.S(1L, h.DAYS);
        }
        return n0VarE0.b0(pVar);
    }

    public d0 b(net.time4j.tz.l lVar, net.time4j.engine.g0 g0Var) {
        n0 n0VarE0;
        net.time4j.engine.m<?> mVar = this.f114418a;
        if (mVar == null) {
            l0 l0Var = (l0) this.f114419b.j0(l0.class);
            m0 m0Var = this.f114420c;
            l0Var.getClass();
            n0VarE0 = n0.E0(l0Var, m0Var);
        } else {
            l0 l0Var2 = (l0) mVar.W(l0.class);
            m0 m0Var2 = this.f114420c;
            l0Var2.getClass();
            n0VarE0 = n0.E0(l0Var2, m0Var2);
        }
        int iIntValue = ((Integer) this.f114420c.v(m0.C)).intValue() - g0Var.c(n0VarE0.i0(), lVar.G());
        if (iIntValue >= 86400) {
            n0VarE0 = n0VarE0.Q(1L, h.DAYS);
        } else if (iIntValue < 0) {
            n0VarE0 = n0VarE0.S(1L, h.DAYS);
        }
        return n0VarE0.q0(lVar);
    }

    public u<C> c(long j10, j jVar) {
        return h(net.time4j.base.c.k(j10), jVar);
    }

    public u<C> d(net.time4j.engine.i iVar) {
        return j(iVar.e());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof u) {
            u uVar = (u) u.class.cast(obj);
            if (!this.f114420c.equals(uVar.f114420c)) {
                return false;
            }
            net.time4j.engine.m<?> mVar = this.f114418a;
            if (mVar == null) {
                return uVar.f114418a == null && this.f114419b.equals(uVar.f114419b);
            }
            if (uVar.f114419b == null && mVar.equals(uVar.f114418a)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.p
    public boolean f() {
        return false;
    }

    public u<C> h(long j10, j jVar) {
        m0 m0Var = this.f114420c;
        m0Var.getClass();
        m mVarE = m0.c.e(m0Var, j10, jVar);
        net.time4j.engine.i iVarI = net.time4j.engine.i.i(mVarE.a());
        net.time4j.engine.m<?> mVar = this.f114418a;
        net.time4j.engine.m mVarS = mVar == null ? null : mVar.S(iVarI);
        net.time4j.engine.n<?, ?> nVar = this.f114419b;
        return new u<>(mVarS, nVar != null ? nVar.f0(iVarI) : null, mVarE.b());
    }

    public int hashCode() {
        net.time4j.engine.m<?> mVar = this.f114418a;
        return this.f114420c.hashCode() + (mVar == null ? this.f114419b.hashCode() : mVar.hashCode());
    }

    @Override // net.time4j.engine.p
    public <V> V i(net.time4j.engine.q<V> qVar) {
        return qVar.s0() ? (V) l().i(qVar) : (V) this.f114420c.i(qVar);
    }

    public u<C> j(net.time4j.engine.i iVar) {
        net.time4j.engine.m<?> mVar = this.f114418a;
        net.time4j.engine.m mVarS = mVar == null ? null : mVar.S(iVar);
        net.time4j.engine.n<?, ?> nVar = this.f114419b;
        return new u<>(mVarS, nVar != null ? nVar.f0(iVar) : null, this.f114420c);
    }

    public C k() {
        C c10 = (C) this.f114418a;
        return c10 == null ? (C) this.f114419b : c10;
    }

    public m0 m() {
        return this.f114420c;
    }

    @Override // net.time4j.engine.p
    public boolean o(net.time4j.engine.q<?> qVar) {
        return qVar.s0() ? l().o(qVar) : this.f114420c.o(qVar);
    }

    @Override // net.time4j.engine.p
    public <V> V p(net.time4j.engine.q<V> qVar) {
        return qVar.s0() ? (V) l().p(qVar) : (V) this.f114420c.p(qVar);
    }

    @Override // net.time4j.engine.p
    public int s(net.time4j.engine.q<Integer> qVar) {
        return qVar.s0() ? l().s(qVar) : this.f114420c.s(qVar);
    }

    @Override // net.time4j.engine.q0
    public String t() {
        net.time4j.engine.m<?> mVar = this.f114418a;
        return mVar == null ? "" : mVar.t();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        net.time4j.engine.m<?> mVar = this.f114418a;
        if (mVar == null) {
            sb2.append(this.f114419b);
        } else {
            sb2.append(mVar);
        }
        sb2.append(this.f114420c);
        return sb2.toString();
    }

    @Override // net.time4j.engine.p
    public <V> V v(net.time4j.engine.q<V> qVar) {
        return qVar.s0() ? (V) l().v(qVar) : (V) this.f114420c.v(qVar);
    }

    @Override // net.time4j.engine.p
    public net.time4j.tz.k x() {
        throw new ChronoException("Timezone not available: " + this);
    }
}