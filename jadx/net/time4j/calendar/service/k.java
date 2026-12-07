package net.time4j.calendar.service;

import net.time4j.engine.p;
import net.time4j.engine.r;
import net.time4j.g1;
import net.time4j.i1;

/* JADX INFO: compiled from: StdWeekdayElement.java */
/* JADX INFO: loaded from: classes7.dex */
public class k<T extends r<T>> extends i<g1, T> {
    private static final long serialVersionUID = -84764920511581480L;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient i1 f113396h;

    public k(Class<T> cls, i1 i1Var) {
        super("DAY_OF_WEEK", cls, g1.class, 'E');
        this.f113396h = i1Var;
    }

    @Override // net.time4j.engine.e, java.util.Comparator
    /* JADX INFO: renamed from: F0 */
    public int compare(p pVar, p pVar2) {
        int iE = ((g1) pVar.v(this)).e(this.f113396h);
        int iE2 = ((g1) pVar2.v(this)).e(this.f113396h);
        if (iE < iE2) {
            return -1;
        }
        return iE == iE2 ? 0 : 1;
    }

    @Override // net.time4j.calendar.service.i, net.time4j.engine.q
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public g1 y0() {
        return this.f113396h.f().i(6);
    }

    @Override // net.time4j.calendar.service.i, net.time4j.engine.q
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public g1 Y0() {
        return this.f113396h.f();
    }

    @Override // net.time4j.calendar.service.i
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public int d0(g1 g1Var) {
        return g1Var.e(this.f113396h);
    }
}