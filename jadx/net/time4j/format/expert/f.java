package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import net.time4j.l1;

/* JADX INFO: compiled from: CustomizedProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class f<V> implements i<V> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final net.time4j.engine.t<net.time4j.engine.p, Void> f113644h = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<V> f113645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<V> f113646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d<V> f113647c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f113648d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f113649e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f113650f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f113651g;

    /* JADX INFO: compiled from: CustomizedProcessor.java */
    static class a implements net.time4j.engine.t<net.time4j.engine.p, Void> {
        a() {
        }

        public Void a(net.time4j.engine.p pVar) {
            return null;
        }

        @Override // net.time4j.engine.t
        public /* bridge */ /* synthetic */ Void apply(net.time4j.engine.p pVar) {
            return null;
        }
    }

    f(net.time4j.engine.q<V> qVar, e<V> eVar, d<V> dVar) {
        this(qVar, eVar, dVar, false, false, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Map<net.time4j.engine.q<?>, Object> g(Map<net.time4j.engine.q<?>, Object> map, c<?> cVar) {
        net.time4j.engine.x<?> xVarY = cVar.y();
        HashMap map2 = new HashMap();
        for (net.time4j.engine.q<?> qVar : map.keySet()) {
            if (xVarY.V(qVar)) {
                map2.put(qVar, map.get(qVar));
            }
        }
        return map2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> Set<h> i(c<T> cVar, Object obj, StringBuilder sb2, net.time4j.engine.d dVar) throws IOException {
        return cVar.d0(cVar.y().D().cast(obj), sb2, dVar);
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<V> a() {
        return this.f113645a;
    }

    @Override // net.time4j.format.expert.i
    public i<V> b(net.time4j.engine.q<V> qVar) {
        return this.f113645a == qVar ? this : new f(qVar, this.f113646b, this.f113647c);
    }

    @Override // net.time4j.format.expert.i
    public i<V> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        boolean z10;
        boolean z11;
        boolean z12 = cVar.J() && this.f113645a.getType().equals(cVar.y().D());
        if (!(dVar instanceof b)) {
            return (this.f113649e || this.f113650f) ? new f(this.f113645a, this.f113646b, this.f113647c) : this;
        }
        e eVarR0 = this.f113646b;
        d dVarR0 = this.f113647c;
        Map<net.time4j.engine.q<?>, Object> mapZ = cVar.z();
        b bVar = (b) dVar;
        e<V> eVar = this.f113646b;
        if (eVar instanceof c) {
            c cVar2 = (c) c.class.cast(eVar);
            eVarR0 = cVar2.r0(g(mapZ, cVar2), bVar);
            z10 = true;
        } else {
            z10 = false;
        }
        e eVar2 = eVarR0;
        d<V> dVar2 = this.f113647c;
        if (dVar2 instanceof c) {
            c cVar3 = (c) c.class.cast(dVar2);
            dVarR0 = cVar3.r0(g(mapZ, cVar3), bVar);
            z11 = true;
        } else {
            z11 = false;
        }
        return new f(this.f113645a, eVar2, dVarR0, z10, z11, z12);
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int iF = wVar.f();
        if (z10) {
            try {
                if (this.f113650f) {
                    dVar = ((c) c.class.cast(this.f113647c)).c();
                }
            } catch (IndexOutOfBoundsException e10) {
                wVar.l(iF, e10.getMessage());
                return;
            }
        }
        V vG = this.f113647c.g(charSequence, wVar, dVar);
        if (vG == null) {
            wVar.l(iF, wVar.d());
            return;
        }
        if (this.f113651g && (xVar instanceof y)) {
            xVar.O(vG);
            return;
        }
        net.time4j.engine.r<?> rVarG = wVar.g();
        for (net.time4j.engine.q<?> qVar : rVarG.B()) {
            if (qVar.getType() == Integer.class) {
                xVar.M(qVar, rVarG.s(qVar));
            } else {
                xVar.N(qVar, rVarG.v(qVar));
            }
        }
        xVar.N(this.f113645a, vG);
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f113645a.equals(fVar.f113645a) && this.f113646b.equals(fVar.f113646b) && this.f113647c.equals(fVar.f113647c)) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        if (z10 && this.f113649e) {
            dVar = ((c) c.class.cast(this.f113646b)).c();
        }
        if (this.f113648d && (pVar instanceof l1) && set == null) {
            ((c) this.f113646b).f0(pVar, appendable, dVar, false);
            return Integer.MAX_VALUE;
        }
        Object objV = pVar.v(this.f113645a);
        StringBuilder sb2 = new StringBuilder();
        if (!(appendable instanceof CharSequence) || set == null) {
            this.f113646b.k((V) objV, sb2, dVar, (net.time4j.engine.t<net.time4j.engine.p, R>) f113644h);
        } else {
            int length = ((CharSequence) appendable).length();
            e<V> eVar = this.f113646b;
            if (eVar instanceof c) {
                Set<h> setI = i((c) c.class.cast(eVar), objV, sb2, dVar);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                for (h hVar : setI) {
                    linkedHashSet.add(new h(hVar.a(), hVar.c() + length, hVar.b() + length));
                }
                set.addAll(linkedHashSet);
            } else {
                eVar.k((V) objV, sb2, dVar, (net.time4j.engine.t<net.time4j.engine.p, R>) f113644h);
            }
            set.add(new h(this.f113645a, length, sb2.length() + length));
        }
        appendable.append(sb2);
        return sb2.length();
    }

    boolean h() {
        return this.f113651g;
    }

    public int hashCode() {
        return (this.f113647c.hashCode() * 37) + (this.f113646b.hashCode() * 31) + (this.f113645a.hashCode() * 7);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(f.class, sb2, "[element=");
        sb2.append(this.f113645a.name());
        sb2.append(", printer=");
        sb2.append(this.f113646b);
        sb2.append(", parser=");
        sb2.append(this.f113647c);
        sb2.append(']');
        return sb2.toString();
    }

    private f(net.time4j.engine.q<V> qVar, e<V> eVar, d<V> dVar, boolean z10, boolean z11, boolean z12) {
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        if (eVar == null) {
            throw new NullPointerException("Missing printer.");
        }
        if (dVar == null) {
            throw new NullPointerException("Missing parser.");
        }
        this.f113645a = qVar;
        this.f113646b = eVar;
        this.f113647c = dVar;
        this.f113648d = (eVar instanceof c) && qVar.getType() == net.time4j.d0.class;
        this.f113649e = z10;
        this.f113650f = z11;
        this.f113651g = z12;
    }
}