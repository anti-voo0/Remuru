package net.time4j.calendar;

import java.util.Locale;
import net.time4j.calendar.j;

/* JADX INFO: compiled from: AbstractMergerEA.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class a<C extends j<?, C>> implements net.time4j.engine.u<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<C> f113009a;

    a(Class<C> cls) {
        this.f113009a = cls;
    }

    @Override // net.time4j.engine.u
    public net.time4j.engine.x<?> a() {
        return null;
    }

    @Override // net.time4j.engine.u
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C k(net.time4j.base.e<?> eVar, net.time4j.engine.d dVar) {
        net.time4j.tz.k kVarG;
        net.time4j.engine.c<net.time4j.tz.k> cVar = net.time4j.format.a.f113522d;
        if (dVar.c(cVar)) {
            kVarG = (net.time4j.tz.k) dVar.a(cVar);
        } else {
            if (!((net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                return null;
            }
            kVarG = net.time4j.tz.l.e0().G();
        }
        net.time4j.engine.g0 g0Var = (net.time4j.engine.g0) dVar.b(net.time4j.format.a.f113539u, p());
        return (C) net.time4j.d0.B0(eVar.a()).o1(kVarG).Q(g0Var.c(r4.i0(), kVarG), net.time4j.j.SECONDS).i0().j0(this.f113009a);
    }

    @Override // net.time4j.engine.u
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public abstract C d(net.time4j.engine.r<?> rVar, net.time4j.engine.d dVar, boolean z10, boolean z11);

    @Override // net.time4j.engine.u
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public net.time4j.engine.p h(C c10, net.time4j.engine.d dVar) {
        return c10;
    }

    @Override // net.time4j.engine.u
    public int g() {
        return 100;
    }

    @Override // net.time4j.engine.u
    public net.time4j.engine.g0 p() {
        return net.time4j.engine.g0.f113460a;
    }

    @Override // net.time4j.engine.u
    public String r(net.time4j.engine.z zVar, Locale locale) {
        return net.time4j.calendar.service.c.a("chinese", zVar, locale);
    }
}