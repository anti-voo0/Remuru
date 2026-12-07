package net.time4j.calendar;

import java.io.IOException;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: EastAsianCY.java */
/* JADX INFO: loaded from: classes7.dex */
class i implements net.time4j.format.v<g>, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final i f113307a = new i();
    private static final long serialVersionUID = -4211396220263977858L;

    i() {
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(net.time4j.engine.p pVar, net.time4j.engine.p pVar2) {
        return ((g) pVar.v(this)).compareTo((m0) pVar2.v(this));
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
        appendable.append(((g) pVar.v(this)).g((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT)));
    }

    @Override // net.time4j.engine.q
    public String S(Locale locale) {
        String str = net.time4j.format.b.f(locale).o().get("L_year");
        return str == null ? "CYCLIC_YEAR" : str;
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public g y0() {
        return g.r(60);
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public g Y0() {
        return g.r(1);
    }

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public g z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        return g.t(charSequence, parsePosition, (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), !((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).c());
    }

    @Override // net.time4j.engine.q
    public Class<g> getType() {
        return g.class;
    }

    @Override // net.time4j.engine.q
    public char l() {
        return 'U';
    }

    @Override // net.time4j.engine.q
    public String name() {
        return "CYCLIC_YEAR";
    }

    protected Object readResolve() throws ObjectStreamException {
        return f113307a;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public boolean x() {
        return false;
    }
}