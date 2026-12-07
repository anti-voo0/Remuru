package net.time4j;

import java.io.IOException;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: AmPmElement.java */
/* JADX INFO: loaded from: classes7.dex */
enum d implements m1<c0>, ec.e<c0> {
    AM_PM_OF_DAY;

    private net.time4j.format.u a(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return net.time4j.format.b.f(locale).j(xVar, mVar);
    }

    private net.time4j.format.u d(net.time4j.engine.d dVar) {
        return net.time4j.format.b.f((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)).j((net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT));
    }

    static c0 r(CharSequence charSequence, ParsePosition parsePosition) {
        int index = parsePosition.getIndex();
        int i10 = index + 2;
        if (charSequence.length() < i10) {
            return null;
        }
        char cCharAt = charSequence.charAt(index + 1);
        if (cCharAt != 'M' && cCharAt != 'm') {
            return null;
        }
        char cCharAt2 = charSequence.charAt(index);
        if (cCharAt2 == 'A' || cCharAt2 == 'a') {
            parsePosition.setIndex(i10);
            return c0.AM;
        }
        if (cCharAt2 != 'P' && cCharAt2 != 'p') {
            return null;
        }
        parsePosition.setIndex(i10);
        return c0.PM;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, c0> B(net.time4j.tz.l lVar) {
        return new n1(this, lVar);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        return ((c0) pVar.v(this)).compareTo((Enum) pVar2.v(this));
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, c0> I0(net.time4j.tz.k kVar) {
        return new n1(this, net.time4j.tz.l.c0(kVar));
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
        appendable.append(d(dVar).g((Enum) pVar.v(this)));
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        String str = net.time4j.format.b.f(locale).o().get("L_dayperiod");
        return str == null ? name() : str;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, c0> V0() {
        return new n1(this, net.time4j.tz.p.f114398k);
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return c0.AM;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return true;
    }

    public c0 g() {
        return c0.PM;
    }

    @Override // net.time4j.engine.q
    public Class<c0> getType() {
        return c0.class;
    }

    public c0 h() {
        return c0.AM;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, c0> i0() {
        return new n1(this, net.time4j.tz.l.e0());
    }

    @Override // ec.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public c0 Y(CharSequence charSequence, ParsePosition parsePosition, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar, net.time4j.format.g gVar) {
        c0 c0VarR = r(charSequence, parsePosition);
        return c0VarR == null ? (c0) a(locale, xVar, mVar).e(charSequence, parsePosition, c0.class, gVar) : c0VarR;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return 'a';
    }

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public c0 z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        c0 c0VarR = r(charSequence, parsePosition);
        return c0VarR == null ? (c0) d(dVar).d(charSequence, parsePosition, c0.class, dVar) : c0VarR;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return false;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }

    @Override // net.time4j.m1
    public net.time4j.engine.t<d0, c0> x0(net.time4j.tz.p pVar) {
        return new n1(this, pVar);
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return c0.PM;
    }

    @Override // ec.e
    public void z0(net.time4j.engine.p pVar, Appendable appendable, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) throws IOException, ChronoException {
        appendable.append(a(locale, xVar, mVar).g((Enum) pVar.v(this)));
    }
}