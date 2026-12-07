package net.time4j;

/* JADX INFO: compiled from: ZonalQuery.java */
/* JADX INFO: loaded from: classes7.dex */
class n1<V> implements net.time4j.engine.t<d0, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<V> f114160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.tz.l f114161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final net.time4j.tz.p f114162c;

    n1(net.time4j.engine.q<V> qVar, net.time4j.tz.l lVar) {
        if (lVar == null) {
            throw new NullPointerException("Missing timezone.");
        }
        this.f114160a = qVar;
        this.f114161b = lVar;
        this.f114162c = null;
    }

    @Override // net.time4j.engine.t
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public V apply(d0 d0Var) {
        net.time4j.tz.p pVarI = this.f114162c;
        if (pVarI == null) {
            pVarI = this.f114161b.I(d0Var);
        }
        return (this.f114160a == m0.B && d0Var.k() && pVarI.l() == 0 && pVarI.k() % 60 == 0) ? this.f114160a.getType().cast(60) : (V) n0.h0(d0Var, pVarI).v(this.f114160a);
    }

    n1(net.time4j.engine.q<V> qVar, net.time4j.tz.p pVar) {
        if (pVar != null) {
            this.f114160a = qVar;
            this.f114161b = null;
            this.f114162c = pVar;
            return;
        }
        throw new NullPointerException("Missing timezone offset.");
    }
}