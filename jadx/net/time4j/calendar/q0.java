package net.time4j.calendar;

import java.util.Locale;

/* JADX INFO: compiled from: ThaiSolarEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum q0 implements net.time4j.engine.j {
    RATTANAKOSIN,
    BUDDHIST;

    public String a(Locale locale) {
        return b(locale, net.time4j.format.x.WIDE);
    }

    public String b(Locale locale, net.time4j.format.x xVar) {
        return net.time4j.format.b.d("buddhist", locale).c(xVar).g(this);
    }

    public int c(net.time4j.engine.h hVar) {
        int i10;
        net.time4j.l0 l0VarC1 = net.time4j.l0.C1(hVar.d(), net.time4j.engine.b0.UTC);
        if (this == RATTANAKOSIN) {
            int iL = l0VarC1.l();
            i10 = iL - 1781;
            if (l0VarC1.u() < 4) {
                i10 = iL - 1782;
            }
        } else {
            int iL2 = l0VarC1.l();
            i10 = iL2 + 543;
            if (i10 < 2484 && l0VarC1.u() < 4) {
                i10 = iL2 + 542;
            }
        }
        if (i10 >= 1) {
            return i10;
        }
        throw new IllegalArgumentException("Out of range: " + hVar);
    }

    int d(int i10, int i11) {
        if (i10 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: ", i10));
        }
        if (this == RATTANAKOSIN) {
            int iE = net.time4j.base.c.e(i10, 1781);
            return i11 < 4 ? net.time4j.base.c.e(iE, 1) : iE;
        }
        int iL = net.time4j.base.c.l(i10, 543);
        if (i11 < 4) {
            if (iL == 1940) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Buddhist year 2483 does not know month: ", i11));
            }
            if (iL < 1940) {
                return net.time4j.base.c.e(iL, 1);
            }
        }
        return iL;
    }
}