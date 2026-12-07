package net.time4j.history;

import java.util.Locale;
import net.time4j.format.x;

/* JADX INFO: compiled from: HistoricEra.java */
/* JADX INFO: loaded from: classes7.dex */
public enum j implements net.time4j.engine.j {
    BC,
    AD,
    HISPANIC,
    BYZANTINE,
    AB_URBE_CONDITA;

    /* JADX INFO: compiled from: HistoricEra.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113951a;

        static {
            int[] iArr = new int[j.values().length];
            f113951a = iArr;
            try {
                iArr[j.BC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113951a[j.AD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113951a[j.HISPANIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f113951a[j.BYZANTINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113951a[j.AB_URBE_CONDITA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public int a(int i10) {
        try {
            int i11 = a.f113951a[ordinal()];
            if (i11 == 1) {
                return net.time4j.base.c.l(1, i10);
            }
            if (i11 == 2) {
                return i10;
            }
            if (i11 == 3) {
                return net.time4j.base.c.l(i10, 38);
            }
            if (i11 == 4) {
                return net.time4j.base.c.l(i10, 5508);
            }
            if (i11 == 5) {
                return net.time4j.base.c.l(i10, 753);
            }
            throw new UnsupportedOperationException(name());
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
    }

    public String b(Locale locale, x xVar) {
        return net.time4j.format.b.f(locale).q(d.E().i(), xVar == x.WIDE ? "w" : "a", "alt").g(this);
    }

    public String c(Locale locale, x xVar) {
        return net.time4j.format.b.f(locale).c(xVar).g(this);
    }

    int d(j jVar, int i10) {
        int iA = jVar.a(i10);
        try {
            int i11 = a.f113951a[ordinal()];
            if (i11 == 1) {
                return net.time4j.base.c.l(1, iA);
            }
            if (i11 == 2) {
                return iA;
            }
            if (i11 == 3) {
                return net.time4j.base.c.e(iA, 38);
            }
            if (i11 == 4) {
                return net.time4j.base.c.e(iA, 5508);
            }
            if (i11 == 5) {
                return net.time4j.base.c.e(iA, 753);
            }
            throw new UnsupportedOperationException(name());
        } catch (ArithmeticException unused) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
        }
    }
}