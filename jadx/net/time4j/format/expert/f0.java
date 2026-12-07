package net.time4j.format.expert;

import java.util.Locale;

/* JADX INFO: compiled from: TimezoneElement.java */
/* JADX INFO: loaded from: classes7.dex */
enum f0 implements net.time4j.engine.q<net.time4j.tz.k> {
    TIMEZONE_ID,
    TIMEZONE_OFFSET;

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        return pVar.x().b().compareTo(pVar2.x().b());
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        String str = (String) net.time4j.format.b.f(locale).o().get("L_zone");
        return str == null ? name() : str;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public net.time4j.tz.k y0() {
        return net.time4j.tz.p.q(net.time4j.tz.f.AHEAD_OF_UTC, 14);
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public net.time4j.tz.k Y0() {
        return net.time4j.tz.p.q(net.time4j.tz.f.BEHIND_UTC, 14);
    }

    @Override // net.time4j.engine.q
    public Class<net.time4j.tz.k> getType() {
        return net.time4j.tz.k.class;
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
}