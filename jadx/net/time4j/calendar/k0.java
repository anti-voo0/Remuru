package net.time4j.calendar;

import java.io.ObjectStreamException;

/* JADX INFO: compiled from: RelatedGregorianYearElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class k0 extends net.time4j.engine.e<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final k0 f113330a = new k0();
    private static final long serialVersionUID = -1117064522468823402L;

    private k0() {
        super("RELATED_GREGORIAN_YEAR");
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    public Integer L() {
        return 999999999;
    }

    public Integer N() {
        return -999999999;
    }

    @Override // net.time4j.engine.q
    public /* bridge */ /* synthetic */ Object Y0() {
        return -999999999;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public Class<Integer> getType() {
        return Integer.class;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return 'r';
    }

    protected Object readResolve() throws ObjectStreamException {
        return f113330a;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public /* bridge */ /* synthetic */ Object y0() {
        return 999999999;
    }
}