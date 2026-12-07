package net.time4j;

import java.io.Serializable;
import net.time4j.h;

/* JADX INFO: compiled from: OverflowUnit.java */
/* JADX INFO: loaded from: classes7.dex */
final class k0 extends net.time4j.engine.f implements x, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f114044a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int f114045b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final int f114046c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final int f114047d = 3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final int f114048e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final int f114049f = 5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final int f114050g = 6;
    private static final long serialVersionUID = 1988843503875912054L;
    private final int policy;
    private final h unit;

    k0(h hVar, int i10) {
        this.unit = hVar;
        this.policy = i10;
    }

    @Override // net.time4j.engine.f
    protected <T extends net.time4j.engine.r<T>> net.time4j.engine.o0<T> b(net.time4j.engine.x<T> xVar) {
        if (xVar.R(l0.f114065o)) {
            return new h.j(this.unit, this.policy);
        }
        return null;
    }

    h c() {
        return this.unit;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k0) {
            k0 k0Var = (k0) obj;
            if (this.unit == k0Var.unit && this.policy == k0Var.policy) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.engine.w
    public double getLength() {
        return this.unit.getLength();
    }

    public int hashCode() {
        return (this.policy * 37) + (this.unit.hashCode() * 23);
    }

    @Override // net.time4j.z
    public char l() {
        return (char) 0;
    }

    @Override // net.time4j.engine.f, net.time4j.engine.w
    public boolean o() {
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.unit.l());
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        switch (this.policy) {
            case 1:
                sb2.append("NEXT_VALID_DATE");
                break;
            case 2:
                sb2.append("END_OF_MONTH");
                break;
            case 3:
                sb2.append("CARRY_OVER");
                break;
            case 4:
                sb2.append("UNLESS_INVALID");
                break;
            case 5:
                sb2.append("KEEPING_LAST_DATE");
                break;
            case 6:
                sb2.append("JODA_METRIC");
                break;
            default:
                sb2.append("PREVIOUS_VALID_DATE");
                break;
        }
        return sb2.toString();
    }
}