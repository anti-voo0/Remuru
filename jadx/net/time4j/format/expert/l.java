package net.time4j.format.expert;

import java.math.BigDecimal;
import java.util.Locale;

/* JADX INFO: compiled from: FractionalElement.java */
/* JADX INFO: loaded from: classes7.dex */
enum l implements net.time4j.engine.q<BigDecimal> {
    FRACTION;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        return ((BigDecimal) pVar.v(this)).compareTo((BigDecimal) pVar2.v(this));
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        return name();
    }

    @Override // net.time4j.engine.q
    public BigDecimal Y0() {
        return BigDecimal.ZERO;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    public BigDecimal a() {
        return BigDecimal.ONE;
    }

    public BigDecimal d() {
        return BigDecimal.ZERO;
    }

    @Override // net.time4j.engine.q
    public Class<BigDecimal> getType() {
        return BigDecimal.class;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return (char) 0;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }

    @Override // net.time4j.engine.q
    public BigDecimal y0() {
        return BigDecimal.ONE;
    }
}