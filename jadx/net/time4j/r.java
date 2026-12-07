package net.time4j;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectStreamException;
import java.lang.Enum;
import java.text.ParsePosition;
import java.util.Locale;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: EnumElement.java */
/* JADX INFO: loaded from: classes7.dex */
final class r<V extends Enum<V>> extends a<V> implements f0<V>, net.time4j.format.l<V>, ec.e<V> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final int f114254i = 101;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final int f114255j = 102;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final int f114256k = 103;
    private static final long serialVersionUID = 2055272540517425102L;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient Class<V> f114257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient V f114258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient V f114259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int f114260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient char f114261h;

    r(String str, Class<V> cls, V v10, V v11, int i10, char c10) {
        super(str);
        this.f114257d = cls;
        this.f114258e = v10;
        this.f114259f = v11;
        this.f114260g = i10;
        this.f114261h = c10;
    }

    private net.time4j.format.u P(Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) {
        switch (this.f114260g) {
            case 101:
                return net.time4j.format.b.f(locale).n(xVar, mVar);
            case 102:
                return net.time4j.format.b.f(locale).r(xVar, mVar);
            case 103:
                return net.time4j.format.b.f(locale).m(xVar, mVar);
            default:
                throw new UnsupportedOperationException(name());
        }
    }

    private Object readResolve() throws ObjectStreamException {
        Object objT1 = l0.t1(name());
        if (objT1 != null) {
            return objT1;
        }
        throw new InvalidObjectException(name());
    }

    @Override // net.time4j.f0
    public q<l0> C0(V v10) {
        return new h0(this, 12, v10);
    }

    @Override // net.time4j.f0
    public q<l0> G(V v10) {
        return new h0(this, 11, v10);
    }

    @Override // net.time4j.f0
    public q<l0> H0(V v10) {
        return new h0(this, 10, v10);
    }

    @Override // net.time4j.format.v
    public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException {
        appendable.append(P((Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT)).g((Enum) pVar.v(this)));
    }

    @Override // net.time4j.engine.e
    protected boolean K() {
        return true;
    }

    @Override // net.time4j.format.l
    public boolean L0(net.time4j.engine.r<?> rVar, int i10) {
        for (V v10 : this.f114257d.getEnumConstants()) {
            if (d0(v10) == i10) {
                rVar.J(this, v10);
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.f0
    public q<l0> O(V v10) {
        return new h0(this, 9, v10);
    }

    public V Q() {
        return this.f114259f;
    }

    public V R() {
        return this.f114258e;
    }

    int V() {
        return this.f114260g;
    }

    @Override // net.time4j.format.l
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public int d0(V v10) {
        return v10.ordinal() + 1;
    }

    @Override // net.time4j.engine.q
    public Object Y0() {
        return this.f114258e;
    }

    @Override // ec.e
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public V Y(CharSequence charSequence, ParsePosition parsePosition, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar, net.time4j.format.g gVar) {
        int index = parsePosition.getIndex();
        V v10 = (V) P(locale, xVar, mVar).e(charSequence, parsePosition, this.f114257d, gVar);
        if (v10 != null || gVar.c()) {
            return v10;
        }
        parsePosition.setErrorIndex(-1);
        parsePosition.setIndex(index);
        net.time4j.format.m mVar2 = net.time4j.format.m.FORMAT;
        if (mVar == mVar2) {
            mVar2 = net.time4j.format.m.STANDALONE;
        }
        return (V) P(locale, xVar, mVar2).e(charSequence, parsePosition, this.f114257d, gVar);
    }

    @Override // net.time4j.engine.q
    public boolean Z0() {
        return false;
    }

    @Override // net.time4j.format.v
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public V z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
        int index = parsePosition.getIndex();
        Locale locale = (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
        net.time4j.engine.c cVar = net.time4j.format.a.f113526h;
        net.time4j.format.m mVar = net.time4j.format.m.FORMAT;
        net.time4j.format.m mVar2 = (net.time4j.format.m) dVar.b(cVar, mVar);
        V v10 = (V) P(locale, xVar, mVar2).d(charSequence, parsePosition, this.f114257d, dVar);
        if (v10 != null || !((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
            return v10;
        }
        parsePosition.setErrorIndex(-1);
        parsePosition.setIndex(index);
        if (mVar2 == mVar) {
            mVar = net.time4j.format.m.STANDALONE;
        }
        return (V) P(locale, xVar, mVar).d(charSequence, parsePosition, this.f114257d, dVar);
    }

    @Override // net.time4j.format.l
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public int E(V v10, net.time4j.engine.p pVar, net.time4j.engine.d dVar) {
        return v10.ordinal() + 1;
    }

    @Override // net.time4j.engine.q
    public Class<V> getType() {
        return this.f114257d;
    }

    @Override // net.time4j.engine.e, net.time4j.engine.q
    public char l() {
        return this.f114261h;
    }

    @Override // net.time4j.engine.q
    public boolean s0() {
        return true;
    }

    @Override // net.time4j.engine.q
    public Object y0() {
        return this.f114259f;
    }

    @Override // ec.e
    public void z0(net.time4j.engine.p pVar, Appendable appendable, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar) throws IOException, ChronoException {
        appendable.append(P(locale, xVar, mVar).g((Enum) pVar.v(this)));
    }
}