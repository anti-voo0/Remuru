package net.time4j.calendar;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.calendar.j;
import net.time4j.calendar.n0.b;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: EastAsianST.java */
/* JADX INFO: loaded from: classes7.dex */
class m<D extends j<?, D>> implements net.time4j.format.v<n0>, net.time4j.engine.a0<D, n0>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final m f113337a = new m();
    private static final long serialVersionUID = 4572549754637955194L;

    m() {
    }

    static <D extends j<?, D>> m<D> H() {
        return f113337a;
    }

    public net.time4j.engine.q<?> A(D d10) {
        throw new AbstractMethodError();
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public n0 y0() {
        return n0.MAJOR_12_DAHAN_300;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public n0 Y0() {
        return n0.MINOR_01_LICHUN_315;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        return ((n0) pVar.v(this)).compareTo((Enum) pVar2.v(this));
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
        appendable.append(((n0) pVar.v(this)).c((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)));
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public n0 u(D d10) {
        h hVarS0 = d10.s0();
        return n0.l(hVarS0.s(hVarS0.v(d10.t0(), d10.J0().getNumber()) + ((long) d10.P0())));
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public n0 v(D d10) {
        h hVarS0 = d10.s0();
        return n0.l(hVarS0.s(hVarS0.v(d10.t0(), d10.J0().getNumber()) + 1));
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public n0 p(D d10) {
        return n0.l(d10.s0().s(d10.d() + 1));
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public boolean l(D d10, n0 n0Var) {
        return n0Var != null;
    }

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public n0 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        int length = charSequence.length();
        if (parsePosition.getIndex() < length) {
            return n0.q(charSequence, locale, parsePosition);
        }
        parsePosition.setErrorIndex(length);
        return null;
    }

    @Override // net.time4j.engine.a0
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public D o(D d10, n0 n0Var, boolean z10) {
        if (n0Var != null) {
            return (D) d10.K(n0Var.new b());
        }
        throw new IllegalArgumentException("Missing solar term.");
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        String language = locale.getLanguage();
        return language.equals("zh") ? locale.getCountry().equals("TW") ? "節氣" : "节气" : language.equals("ko") ? "절기" : language.equals("vi") ? "tiết khí" : language.equals("ja") ? "節気" : language.isEmpty() ? "jieqi" : "jiéqì";
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.a0
    public /* bridge */ /* synthetic */ net.time4j.engine.q a(Object obj) {
        A((j) obj);
        throw null;
    }

    @Override // net.time4j.engine.q
    public Class<n0> getType() {
        return n0.class;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return (char) 0;
    }

    @Override // net.time4j.engine.q
    public String name() {
        return "SOLAR_TERM";
    }

    @Override // net.time4j.engine.a0
    public /* bridge */ /* synthetic */ net.time4j.engine.q r(Object obj) {
        y((j) obj);
        throw null;
    }

    protected Object readResolve() throws ObjectStreamException {
        return f113337a;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }

    public net.time4j.engine.q<?> y(D d10) {
        throw new AbstractMethodError();
    }
}