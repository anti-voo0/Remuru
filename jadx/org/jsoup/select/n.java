package org.jsoup.select;

import org.jsoup.select.m;

/* JADX INFO: compiled from: NodeTraversor.java */
/* JADX INFO: loaded from: classes7.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f117226a = false;

    public static m.a a(m mVar, org.jsoup.nodes.v vVar) {
        org.jsoup.nodes.v vVarW = vVar;
        int i10 = 0;
        while (vVarW != null) {
            m.a aVarC = mVar.c(vVarW, i10);
            if (aVarC == m.a.STOP) {
                return aVarC;
            }
            if (aVarC != m.a.CONTINUE || vVarW.x() <= 0) {
                while (vVarW.q0() == null && i10 > 0) {
                    m.a aVar = m.a.CONTINUE;
                    if ((aVarC == aVar || aVarC == m.a.SKIP_CHILDREN) && (aVarC = mVar.a(vVarW, i10)) == m.a.STOP) {
                        return aVarC;
                    }
                    org.jsoup.nodes.v vVarI0 = vVarW.I0();
                    i10--;
                    if (aVarC == m.a.REMOVE) {
                        vVarW.M0();
                    }
                    aVarC = aVar;
                    vVarW = vVarI0;
                }
                if ((aVarC == m.a.CONTINUE || aVarC == m.a.SKIP_CHILDREN) && (aVarC = mVar.a(vVarW, i10)) == m.a.STOP) {
                    return aVarC;
                }
                if (vVarW == vVar) {
                    return aVarC;
                }
                org.jsoup.nodes.v vVarQ0 = vVarW.q0();
                if (aVarC == m.a.REMOVE) {
                    vVarW.M0();
                }
                vVarW = vVarQ0;
            } else {
                vVarW = vVarW.w(0);
                i10++;
            }
        }
        return m.a.CONTINUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void b(m mVar, h hVar) {
        org.jsoup.helper.k.q(mVar);
        org.jsoup.helper.k.q(hVar);
        int size = hVar.size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = hVar.get(i10);
            i10++;
            if (a(mVar, (org.jsoup.nodes.o) t10) == m.a.STOP) {
                return;
            }
        }
    }

    public static void c(o oVar, org.jsoup.nodes.v vVar) {
        org.jsoup.helper.k.q(oVar);
        org.jsoup.helper.k.q(vVar);
        org.jsoup.nodes.v vVarW = vVar;
        int i10 = 0;
        while (vVarW != null) {
            org.jsoup.nodes.v vVarI0 = vVarW.I0();
            int iX = vVarI0 != null ? vVarI0.x() : 0;
            org.jsoup.nodes.v vVarQ0 = vVarW.q0();
            oVar.c(vVarW, i10);
            if (vVarI0 != null && !vVarW.h0()) {
                if (iX == vVarI0.x()) {
                    vVarW = vVarI0.w(vVarW.Y0());
                } else if (vVarQ0 == null) {
                    i10--;
                    vVarW = vVarI0;
                } else {
                    vVarW = vVarQ0;
                }
            }
            if (vVarW.x() > 0) {
                vVarW = vVarW.w(0);
                i10++;
            } else {
                while (vVarW.q0() == null && i10 > 0) {
                    oVar.a(vVarW, i10);
                    vVarW = vVarW.I0();
                    i10--;
                }
                oVar.a(vVarW, i10);
                if (vVarW == vVar) {
                    return;
                } else {
                    vVarW = vVarW.q0();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void d(o oVar, h hVar) {
        org.jsoup.helper.k.q(oVar);
        org.jsoup.helper.k.q(hVar);
        int size = hVar.size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = hVar.get(i10);
            i10++;
            c(oVar, (org.jsoup.nodes.o) t10);
        }
    }
}