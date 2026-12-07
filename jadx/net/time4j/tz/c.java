package net.time4j.tz;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.List;

/* JADX INFO: compiled from: HistorizedTimezone.java */
/* JADX INFO: loaded from: classes7.dex */
final class c extends l {
    private static final long serialVersionUID = 1738909257417361021L;
    private final transient m A;
    private final transient o B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final transient k f114297z;

    c(k kVar, m mVar) {
        this(kVar, mVar, l.f114306d);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private Object writeReplace() {
        return new SPX(this, 14);
    }

    @Override // net.time4j.tz.l
    public p B(net.time4j.base.f fVar) {
        q qVarB = this.A.b(fVar);
        return qVarB == null ? p.f114398k : p.s(qVarB.d());
    }

    @Override // net.time4j.tz.l
    public m F() {
        return this.A;
    }

    @Override // net.time4j.tz.l
    public k G() {
        return this.f114297z;
    }

    @Override // net.time4j.tz.l
    public p H(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        List<p> listH = this.A.h(aVar, gVar);
        return listH.size() == 1 ? listH.get(0) : p.s(this.A.e(aVar, gVar).i());
    }

    @Override // net.time4j.tz.l
    public p I(net.time4j.base.f fVar) {
        q qVarB = this.A.b(fVar);
        return qVarB == null ? this.A.g() : p.s(qVarB.i());
    }

    @Override // net.time4j.tz.l
    public p N(net.time4j.base.f fVar) {
        q qVarB = this.A.b(fVar);
        return qVarB == null ? this.A.g() : p.s(qVarB.h());
    }

    @Override // net.time4j.tz.l
    public o O() {
        return this.B;
    }

    @Override // net.time4j.tz.l
    public boolean T(net.time4j.base.f fVar) {
        net.time4j.base.f fVarB;
        q qVarB;
        q qVarB2 = this.A.b(fVar);
        if (qVarB2 == null) {
            return false;
        }
        int iD = qVarB2.d();
        if (iD > 0) {
            return true;
        }
        if (iD >= 0 && this.A.c() && (qVarB = this.A.b((fVarB = i.b(qVarB2.e(), 0)))) != null) {
            return qVarB.h() == qVarB2.h() ? qVarB.d() < 0 : T(fVarB);
        }
        return false;
    }

    @Override // net.time4j.tz.l
    public boolean U() {
        return this.A.isEmpty();
    }

    @Override // net.time4j.tz.l
    public boolean V(net.time4j.base.a aVar, net.time4j.base.g gVar) {
        q qVarE = this.A.e(aVar, gVar);
        return qVarE != null && qVarE.j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f114297z.b().equals(cVar.f114297z.b()) && this.A.equals(cVar.A) && this.B.equals(cVar.B)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.tz.l
    public l h0(o oVar) {
        return this.B == oVar ? this : new c(this.f114297z, this.A, oVar);
    }

    public int hashCode() {
        return this.f114297z.b().hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(32);
        sb2.append('[');
        sb2.append(c.class.getName());
        sb2.append(':');
        sb2.append(this.f114297z.b());
        sb2.append(",history={");
        sb2.append(this.A);
        sb2.append("},strategy=");
        sb2.append(this.B);
        sb2.append(']');
        return sb2.toString();
    }

    c(k kVar, m mVar, o oVar) {
        if (kVar == null) {
            throw new NullPointerException("Missing timezone id.");
        }
        if ((kVar instanceof p) && !mVar.isEmpty()) {
            throw new IllegalArgumentException("Fixed zonal offset can't be combined with offset transitions: " + kVar.b());
        }
        if (mVar == null) {
            throw new NullPointerException("Missing timezone history.");
        }
        if (oVar == null) {
            throw new NullPointerException("Missing transition strategy.");
        }
        this.f114297z = kVar;
        this.A = mVar;
        this.B = oVar;
    }
}