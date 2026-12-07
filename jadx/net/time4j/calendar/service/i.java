package net.time4j.calendar.service;

import java.io.IOException;
import java.lang.Enum;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.engine.p;
import net.time4j.engine.r;
import net.time4j.format.m;
import net.time4j.format.u;
import net.time4j.format.v;
import net.time4j.format.x;

/* JADX INFO: compiled from: StdEnumDateElement.java */
/* JADX INFO: loaded from: classes7.dex */
public class i<V extends Enum<V>, T extends r<T>> extends h<V, T> implements net.time4j.format.l<V>, v<V> {
    private static final long serialVersionUID = -2452569351302286113L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Class<V> f113388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient String f113389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient net.time4j.engine.v<T> f113390f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient net.time4j.engine.v<T> f113391g;

    public i(String str, Class<T> cls, Class<V> cls2, char c10) {
        super(str, cls, c10, c0(c10));
        this.f113388d = cls2;
        this.f113389e = P(cls);
        this.f113390f = null;
        this.f113391g = null;
    }

    private static String P(Class<?> cls) {
        net.time4j.format.c cVar = (net.time4j.format.c) cls.getAnnotation(net.time4j.format.c.class);
        return cVar == null ? "iso8601" : cVar.value();
    }

    private static boolean c0(char c10) {
        return c10 == 'E';
    }

    public void J0(p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
        appendable.append(N(dVar, (m) dVar.b(net.time4j.format.a.f113526h, m.FORMAT), W(pVar)).g((Enum) pVar.v(this)));
    }

    public boolean L0(r<?> rVar, int i10) {
        for (V v10 : getType().getEnumConstants()) {
            if (d0(v10) == i10) {
                rVar.J(this, v10);
                return true;
            }
        }
        return false;
    }

    protected u N(net.time4j.engine.d dVar, m mVar, boolean z10) {
        Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        x xVar = (x) dVar.b(net.time4j.format.a.f113525g, x.WIDE);
        net.time4j.format.b bVarD = net.time4j.format.b.d(Q(dVar), locale);
        return a0() ? z10 ? bVarD.i(xVar, mVar) : bVarD.n(xVar, mVar) : b0() ? bVarD.r(xVar, mVar) : Z() ? bVarD.c(xVar) : bVarD.p(name(), this.f113388d, new String[0]);
    }

    protected String Q(net.time4j.engine.d dVar) {
        return (a0() || Z()) ? (String) dVar.b(net.time4j.format.a.f113520b, this.f113389e) : b0() ? "iso8601" : this.f113389e;
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: R */
    public V y0() {
        return this.f113388d.getEnumConstants()[r0.length - 1];
    }

    @Override // net.time4j.engine.q
    /* JADX INFO: renamed from: V */
    public V Y0() {
        return this.f113388d.getEnumConstants()[0];
    }

    protected boolean W(p pVar) {
        return false;
    }

    protected boolean Z() {
        return l() == 'G';
    }

    protected boolean a0() {
        return l() == 'M';
    }

    protected boolean b0() {
        return c0(l());
    }

    @Override // net.time4j.format.l
    public int d0(V v10) {
        return v10.ordinal() + 1;
    }

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public V z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        int index = parsePosition.getIndex();
        net.time4j.engine.c<m> cVar = net.time4j.format.a.f113526h;
        m mVar = m.FORMAT;
        m mVar2 = (m) dVar.b(cVar, mVar);
        V v10 = (V) N(dVar, mVar2, false).d(charSequence, parsePosition, getType(), dVar);
        if (v10 == null && a0()) {
            parsePosition.setErrorIndex(-1);
            parsePosition.setIndex(index);
            v10 = (V) N(dVar, mVar2, true).d(charSequence, parsePosition, getType(), dVar);
        }
        if (v10 != null || !((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
            return v10;
        }
        parsePosition.setErrorIndex(-1);
        parsePosition.setIndex(index);
        if (mVar2 == mVar) {
            mVar = m.STANDALONE;
        }
        V v11 = (V) N(dVar, mVar, false).d(charSequence, parsePosition, getType(), dVar);
        if (v11 != null || !a0()) {
            return v11;
        }
        parsePosition.setErrorIndex(-1);
        parsePosition.setIndex(index);
        return (V) N(dVar, mVar, true).d(charSequence, parsePosition, getType(), dVar);
    }

    @Override // net.time4j.format.l
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public int E(V v10, p pVar, net.time4j.engine.d dVar) {
        return d0(v10);
    }

    @Override // net.time4j.engine.q
    public Class<V> getType() {
        return this.f113388d;
    }

    @Override // net.time4j.calendar.service.h, net.time4j.calendar.o0
    public net.time4j.engine.v<T> i() {
        net.time4j.engine.v<T> vVar = this.f113390f;
        return vVar != null ? vVar : super.i();
    }

    @Override // net.time4j.calendar.service.h, net.time4j.calendar.o0
    public net.time4j.engine.v<T> m() {
        net.time4j.engine.v<T> vVar = this.f113391g;
        return vVar != null ? vVar : super.m();
    }

    public i(String str, Class<T> cls, Class<V> cls2, char c10, String str2) {
        super(str, cls, c10, c0(c10));
        this.f113388d = cls2;
        this.f113389e = str2;
        this.f113390f = null;
        this.f113391g = null;
    }

    public i(String str, Class<T> cls, Class<V> cls2, char c10, net.time4j.engine.v<T> vVar, net.time4j.engine.v<T> vVar2) {
        super(str, cls, c10, false);
        this.f113388d = cls2;
        this.f113389e = P(cls);
        this.f113390f = vVar;
        this.f113391g = vVar2;
    }
}