package net.time4j.format.expert;

import androidx.camera.core.impl.r3;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: compiled from: TextProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class e0<V> implements i<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.format.v<V> f113636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f113637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ec.e<V> f113638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Locale f113639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final net.time4j.format.x f113640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final net.time4j.format.m f113641f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final net.time4j.format.g f113642g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f113643h;

    private e0(net.time4j.format.v<V> vVar, boolean z10, Locale locale, net.time4j.format.x xVar, net.time4j.format.m mVar, net.time4j.format.g gVar, int i10) {
        if (vVar == null) {
            throw new NullPointerException("Missing element.");
        }
        this.f113636a = vVar;
        this.f113637b = z10;
        this.f113638c = vVar instanceof ec.e ? (ec.e) vVar : null;
        this.f113639d = locale;
        this.f113640e = xVar;
        this.f113641f = mVar;
        this.f113642g = gVar;
        this.f113643h = i10;
    }

    static <V> e0<V> g(net.time4j.format.v<V> vVar) {
        return new e0<>(vVar, false, Locale.ROOT, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT, net.time4j.format.g.SMART, 0);
    }

    static <V> e0<V> h(net.time4j.format.v<V> vVar) {
        return new e0<>(vVar, true, Locale.ROOT, net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT, net.time4j.format.g.SMART, 0);
    }

    private boolean i(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, boolean z10) throws IOException {
        ec.e<V> eVar = this.f113638c;
        if (eVar != null && z10) {
            eVar.z0(pVar, appendable, this.f113639d, this.f113640e, this.f113641f);
            return true;
        }
        if (!pVar.o(this.f113636a)) {
            return false;
        }
        this.f113636a.J0(pVar, appendable, dVar);
        return true;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<V> a() {
        return this.f113636a;
    }

    @Override // net.time4j.format.expert.i
    public i<V> b(net.time4j.engine.q<V> qVar) {
        if (this.f113637b || this.f113636a == qVar) {
            return this;
        }
        if (qVar instanceof net.time4j.format.v) {
            return g((net.time4j.format.v) qVar);
        }
        throw new IllegalArgumentException("Text element required: ".concat(qVar.getClass().getName()));
    }

    @Override // net.time4j.format.expert.i
    public i<V> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        net.time4j.engine.c cVar2 = net.time4j.format.a.f113524f;
        net.time4j.format.g gVar = net.time4j.format.g.SMART;
        net.time4j.format.g gVar2 = (net.time4j.format.g) dVar.b(cVar2, gVar);
        net.time4j.engine.c cVar3 = net.time4j.format.a.f113529k;
        Boolean bool = Boolean.TRUE;
        boolean zBooleanValue = ((Boolean) dVar.b(cVar3, bool)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) dVar.b(net.time4j.format.a.f113527i, bool)).booleanValue();
        boolean zBooleanValue3 = ((Boolean) dVar.b(net.time4j.format.a.f113528j, Boolean.FALSE)).booleanValue();
        return new e0(this.f113636a, this.f113637b, (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE), (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT), (!(gVar2 == net.time4j.format.g.STRICT && (zBooleanValue || zBooleanValue2 || zBooleanValue3)) && (gVar2 != gVar || (zBooleanValue && zBooleanValue2 && !zBooleanValue3)) && zBooleanValue && zBooleanValue2 && zBooleanValue3) ? gVar2 : null, ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue());
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        Object objF;
        ec.e<V> eVar;
        int iF = wVar.f();
        int length = charSequence.length();
        int iIntValue = z10 ? this.f113643h : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing chars for: " + this.f113636a.name());
            wVar.o();
            return;
        }
        if (!z10 || (eVar = this.f113638c) == null || this.f113642g == null) {
            net.time4j.format.v<V> vVar = this.f113636a;
            objF = vVar instanceof ec.a ? ((ec.a) vVar).F(charSequence, wVar.e(), dVar, xVar) : vVar.z(charSequence, wVar.e(), dVar);
        } else {
            objF = eVar.Y(charSequence, wVar.e(), this.f113639d, this.f113640e, this.f113641f, this.f113642g);
        }
        if (wVar.i()) {
            Class type = this.f113636a.getType();
            if (type.isEnum()) {
                wVar.l(wVar.c(), "No suitable enum found: ".concat(type.getName()));
                return;
            }
            wVar.l(wVar.c(), "Unparseable element: " + this.f113636a.name());
            return;
        }
        if (objF == null) {
            wVar.l(iF, "No interpretable value.");
            return;
        }
        net.time4j.format.v<V> vVar2 = this.f113636a;
        if (vVar2 == net.time4j.l0.f114070t) {
            xVar.M(net.time4j.l0.f114071u, ((net.time4j.e0) net.time4j.e0.class.cast(objF)).h());
        } else {
            xVar.N(vVar2, objF);
        }
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (this.f113636a.equals(e0Var.f113636a) && this.f113637b == e0Var.f113637b) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        if (!(appendable instanceof CharSequence)) {
            return i(pVar, appendable, dVar, z10) ? Integer.MAX_VALUE : -1;
        }
        CharSequence charSequence = (CharSequence) appendable;
        int length = charSequence.length();
        if (!i(pVar, appendable, dVar, z10)) {
            return -1;
        }
        if (set != null) {
            set.add(new h(this.f113636a, length, charSequence.length()));
        }
        return charSequence.length() - length;
    }

    public int hashCode() {
        return this.f113636a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(e0.class, sb2, "[element=");
        sb2.append(this.f113636a.name());
        sb2.append(",protected-mode=");
        return r3.a(sb2, this.f113637b, ']');
    }
}