package net.time4j.format.expert;

import java.util.Set;
import net.time4j.format.expert.x;

/* JADX INFO: compiled from: ParsedEntity.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class x<T extends x<T>> extends net.time4j.engine.r<T> {
    x() {
    }

    @Override // net.time4j.engine.r
    public <V> boolean F(net.time4j.engine.q<V> qVar, V v10) {
        if (qVar != null) {
            return true;
        }
        throw new NullPointerException("Missing chronological element.");
    }

    abstract <E> E L();

    abstract void M(net.time4j.engine.q<?> qVar, int i10);

    abstract void N(net.time4j.engine.q<?> qVar, Object obj);

    abstract void O(Object obj);

    @Override // net.time4j.engine.r
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public T H(net.time4j.engine.q<Integer> qVar, int i10) {
        M(qVar, i10);
        return this;
    }

    @Override // net.time4j.engine.r
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public <V> T J(net.time4j.engine.q<V> qVar, V v10) {
        N(qVar, v10);
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        Set<net.time4j.engine.q> setB = B();
        Set setB2 = xVar.B();
        if (setB.size() != setB2.size()) {
            return false;
        }
        for (net.time4j.engine.q qVar : setB) {
            if (!setB2.contains(qVar) || !v(qVar).equals(xVar.v(qVar))) {
                return false;
            }
        }
        Object objL = L();
        Object objL2 = xVar.L();
        return objL == null ? objL2 == null : objL.equals(objL2);
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public final boolean f() {
        return o(f0.TIMEZONE_ID) || o(f0.TIMEZONE_OFFSET);
    }

    public final int hashCode() {
        int iHashCode = B().hashCode();
        Object objL = L();
        return objL != null ? (objL.hashCode() * 31) + iHashCode : iHashCode;
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public <V> V i(net.time4j.engine.q<V> qVar) {
        return (V) qVar.Y0();
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public <V> V p(net.time4j.engine.q<V> qVar) {
        return (V) qVar.y0();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append('{');
        boolean z10 = true;
        for (net.time4j.engine.q qVar : B()) {
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(qVar.name());
            sb2.append(org.objectweb.asm.signature.b.f117579d);
            sb2.append(v(qVar));
        }
        sb2.append('}');
        Object objL = L();
        if (objL != null) {
            sb2.append(">>>result=");
            sb2.append(objL);
        }
        return sb2.toString();
    }

    @Override // net.time4j.engine.r, net.time4j.engine.p
    public final net.time4j.tz.k x() {
        Object objV;
        f0 f0Var = f0.TIMEZONE_ID;
        if (o(f0Var)) {
            objV = v(f0Var);
        } else {
            f0 f0Var2 = f0.TIMEZONE_OFFSET;
            objV = o(f0Var2) ? v(f0Var2) : null;
        }
        if (objV instanceof net.time4j.tz.k) {
            return (net.time4j.tz.k) net.time4j.tz.k.class.cast(objV);
        }
        super.x();
        throw null;
    }

    @Override // net.time4j.engine.r
    protected final net.time4j.engine.x<T> z() {
        throw new UnsupportedOperationException("Parsed values do not have any chronology.");
    }
}