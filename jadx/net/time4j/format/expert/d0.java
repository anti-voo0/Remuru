package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import net.time4j.m0;
import net.time4j.n0;

/* JADX INFO: compiled from: StyleProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class d0<T> implements i<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final /* synthetic */ boolean f113632d = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c<T> f113633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.z f113634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final net.time4j.engine.z f113635c;

    d0(net.time4j.engine.z zVar, net.time4j.engine.z zVar2) {
        this(null, zVar, zVar2);
    }

    private static <T> c<T> g(net.time4j.engine.x<?> xVar, net.time4j.engine.z zVar, net.time4j.engine.z zVar2, Locale locale, boolean z10, net.time4j.tz.l lVar) {
        String strR;
        if (xVar.equals(net.time4j.l0.Y0())) {
            strR = net.time4j.format.b.t((net.time4j.format.e) zVar, locale);
        } else if (xVar.equals(m0.B0())) {
            strR = net.time4j.format.b.w((net.time4j.format.e) zVar2, locale);
        } else if (xVar.equals(n0.f0())) {
            strR = net.time4j.format.b.x((net.time4j.format.e) zVar, (net.time4j.format.e) zVar2, locale);
        } else if (xVar.equals(net.time4j.d0.t0())) {
            strR = net.time4j.format.b.v((net.time4j.format.e) zVar, (net.time4j.format.e) zVar2, locale);
        } else {
            if (!net.time4j.format.h.class.isAssignableFrom(xVar.D())) {
                throw new UnsupportedOperationException("Localized format patterns not available: " + xVar);
            }
            strR = xVar.r(zVar, locale);
        }
        if (z10 && strR.contains("yy") && !strR.contains("yyy")) {
            strR = strR.replace("yy", "yyyy");
        }
        c<T> cVarR = c.R(strR, a0.CLDR, locale, xVar);
        return lVar != null ? cVarR.A0(lVar) : cVarR;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<T> a() {
        return null;
    }

    @Override // net.time4j.format.expert.i
    public i<T> b(net.time4j.engine.q<T> qVar) {
        return this;
    }

    @Override // net.time4j.format.expert.i
    public i<T> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        net.time4j.tz.o oVar = (net.time4j.tz.o) dVar.b(net.time4j.format.a.f113523e, net.time4j.tz.l.f114306d);
        net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.b(net.time4j.format.a.f113522d, null);
        return new d0(g(cVar.y(), this.f113634b, this.f113635c, (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), ((Boolean) dVar.b(net.time4j.format.a.f113540v, Boolean.FALSE)).booleanValue(), kVar != null ? net.time4j.tz.l.c0(kVar).h0(oVar) : null), this.f113634b, this.f113635c);
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        c<T> cVarG;
        if (z10) {
            cVarG = this.f113633a;
        } else {
            net.time4j.engine.d dVarC = this.f113633a.c();
            net.time4j.engine.c cVar = net.time4j.format.a.f113523e;
            b bVar = (b) dVarC;
            net.time4j.tz.o oVar = (net.time4j.tz.o) dVar.b(cVar, bVar.b(cVar, net.time4j.tz.l.f114306d));
            net.time4j.engine.c cVar2 = net.time4j.format.a.f113522d;
            net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.b(cVar2, bVar.b(cVar2, null));
            cVarG = g(this.f113633a.y(), this.f113634b, this.f113635c, (Locale) dVar.b(net.time4j.format.a.f113521c, this.f113633a.C()), ((Boolean) dVar.b(net.time4j.format.a.f113540v, Boolean.FALSE)).booleanValue(), kVar != null ? net.time4j.tz.l.c0(kVar).h0(oVar) : null);
        }
        T tG = cVarG.g(charSequence, wVar, dVar);
        if (wVar.i() || tG == null) {
            return;
        }
        xVar.O(tG);
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (this.f113634b.equals(d0Var.f113634b) && this.f113635c.equals(d0Var.f113635c)) {
                c<T> cVar = this.f113633a;
                return cVar == null ? d0Var.f113633a == null : cVar.equals(d0Var.f113633a);
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        Set<h> setF0 = this.f113633a.f0(pVar, appendable, dVar, set != null);
        if (set == null) {
            return Integer.MAX_VALUE;
        }
        set.addAll(setF0);
        return Integer.MAX_VALUE;
    }

    String h() {
        c<T> cVar = this.f113633a;
        return cVar == null ? "" : cVar.D();
    }

    public int hashCode() {
        c<T> cVar = this.f113633a;
        if (cVar == null) {
            return 0;
        }
        return cVar.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(d0.class, sb2, "[date-style=");
        sb2.append(this.f113634b);
        sb2.append(",time-style=");
        sb2.append(this.f113635c);
        sb2.append(",delegate=");
        sb2.append(this.f113633a);
        sb2.append(']');
        return sb2.toString();
    }

    private d0(c<T> cVar, net.time4j.engine.z zVar, net.time4j.engine.z zVar2) {
        if (zVar == null || zVar2 == null) {
            throw new NullPointerException("Missing display style.");
        }
        this.f113634b = zVar;
        this.f113635c = zVar2;
        this.f113633a = cVar;
    }
}