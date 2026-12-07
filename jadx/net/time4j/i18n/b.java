package net.time4j.i18n;

import java.util.Locale;
import java.util.Set;
import net.time4j.engine.q;
import net.time4j.engine.r;
import net.time4j.engine.s;
import net.time4j.history.j;
import net.time4j.history.p;
import net.time4j.l0;

/* JADX INFO: compiled from: HistoricExtension.java */
/* JADX INFO: loaded from: classes7.dex */
public class b implements s {
    private static net.time4j.history.d e(Locale locale, net.time4j.engine.d dVar) {
        net.time4j.engine.c<String> cVar = net.time4j.format.a.f113520b;
        if (((String) dVar.b(cVar, "iso8601")).equals("julian")) {
            return net.time4j.history.d.f113900r;
        }
        net.time4j.engine.c<net.time4j.history.d> cVar2 = net.time4j.history.internal.a.f113943a;
        if (dVar.c(cVar2)) {
            return (net.time4j.history.d) dVar.a(cVar2);
        }
        if (((String) dVar.b(cVar, "iso8601")).equals("historic")) {
            net.time4j.engine.c<String> cVar3 = net.time4j.format.a.f113538t;
            if (dVar.c(cVar3)) {
                return net.time4j.history.d.j((String) dVar.a(cVar3));
            }
        }
        return net.time4j.history.d.D(locale);
    }

    @Override // net.time4j.engine.s
    public r<?> a(r<?> rVar, Locale locale, net.time4j.engine.d dVar) {
        return f(rVar, e(locale, dVar), dVar);
    }

    @Override // net.time4j.engine.s
    public Set<q<?>> b(Locale locale, net.time4j.engine.d dVar) {
        return e(locale, dVar).n();
    }

    @Override // net.time4j.engine.s
    public boolean c(Class<?> cls) {
        return cls == l0.class;
    }

    @Override // net.time4j.engine.s
    public boolean d(q<?> qVar) {
        return qVar instanceof net.time4j.history.internal.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public r<?> f(r<?> rVar, net.time4j.history.d dVar, net.time4j.engine.d dVar2) {
        j jVar;
        j jVar2;
        if (rVar.o(dVar.i())) {
            jVar2 = (j) rVar.v(dVar.i());
        } else {
            if (!((net.time4j.format.g) dVar2.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).a()) {
                jVar = null;
                if (jVar == null && rVar.o(dVar.M())) {
                    int iS = rVar.s(dVar.M());
                    if (rVar.o(dVar.C()) && rVar.o(dVar.g())) {
                        l0 l0VarD = dVar.d(net.time4j.history.h.h(jVar, iS, rVar.s(dVar.C()), rVar.s(dVar.g()), (p) dVar2.b(net.time4j.history.d.f113898p, p.DUAL_DATING), dVar.w()));
                        rVar.J(dVar.i(), null);
                        rVar.J(dVar.M(), null);
                        rVar.J(dVar.C(), null);
                        rVar.J(dVar.g(), null);
                        return rVar.J(l0.f114066p, l0VarD);
                    }
                    if (!rVar.o(dVar.h())) {
                        return rVar;
                    }
                    int iS2 = rVar.s(dVar.h());
                    q<Integer> qVar = net.time4j.history.internal.c.f113947e;
                    if (rVar.o(qVar)) {
                        iS = rVar.s(qVar);
                    }
                    return rVar.J(l0.f114066p, (l0) dVar.d(dVar.m(jVar, iS)).H(dVar.h(), iS2));
                }
            }
            jVar2 = j.AD;
        }
        jVar = jVar2;
        return jVar == null ? rVar : rVar;
    }
}