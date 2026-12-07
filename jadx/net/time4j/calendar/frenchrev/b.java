package net.time4j.calendar.frenchrev;

import androidx.camera.camera2.internal.u;
import com.amap.api.services.core.AMapException;
import net.time4j.calendar.astro.j;
import net.time4j.engine.b0;
import net.time4j.h;
import net.time4j.l0;
import net.time4j.n0;
import net.time4j.tz.p;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FrenchRepublicanAlgorithm.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    private static final /* synthetic */ b[] $VALUES;
    private static final long ABOLITION;
    private static final net.time4j.engine.c<b> ATTRIBUTE;
    private static final long EPOCH;
    public static final b EQUINOX;
    private static final p PARIS_OBSERVATORY;
    public static final b ROMME;

    /* JADX INFO: compiled from: FrenchRepublicanAlgorithm.java */
    enum a extends b {
        a(String str, int i10) {
            super(str, i10);
        }

        private l0 j(int i10) {
            return ((n0) net.time4j.calendar.astro.b.AUTUMNAL_EQUINOX.c(i10 + 1791).y(j.m(b.PARIS_OBSERVATORY))).i0();
        }

        @Override // net.time4j.calendar.frenchrev.b
        public boolean g(int i10) {
            if (i10 < 1 || i10 > 1202) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
            }
            return j(i10 + 1).d() - j(i10).d() == 366;
        }

        @Override // net.time4j.calendar.frenchrev.b
        long h(c cVar) {
            return (j(cVar.l()).d() + ((long) cVar.D0())) - 1;
        }

        @Override // net.time4j.calendar.frenchrev.b
        c i(long j10) {
            b.f(j10);
            l0 l0VarC1 = l0.C1(j10, b0.UTC);
            int iL = l0VarC1.l();
            int i10 = iL - 1791;
            if (l0VarC1.u() < 9) {
                i10 = iL - 1792;
            }
            long jB = h.DAYS.b(j(i10), l0VarC1);
            while (jB < 0) {
                i10--;
                jB = h.DAYS.b(j(i10), l0VarC1);
            }
            return new c(i10, (int) (jB + 1));
        }
    }

    static {
        a aVar = new a("EQUINOX", 0);
        EQUINOX = aVar;
        b bVar = new b("ROMME", 1) { // from class: net.time4j.calendar.frenchrev.b.b
            @Override // net.time4j.calendar.frenchrev.b
            public boolean g(int i10) {
                if (i10 < 1 || i10 > 1202) {
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Out of range: ", i10));
                }
                if (i10 == 3 || i10 == 7 || i10 == 11) {
                    return true;
                }
                return i10 >= 15 && (i10 & 3) == 0 && (i10 % 100 != 0 || i10 % 400 == 0);
            }

            @Override // net.time4j.calendar.frenchrev.b
            long h(c cVar) {
                if (cVar.l() < 15) {
                    return b.EQUINOX.h(cVar);
                }
                int iL = cVar.l() - 1;
                return ((((b.EPOCH - 1) + ((long) (iL * 365))) + ((long) net.time4j.base.c.a(iL, 4))) - ((long) net.time4j.base.c.a(iL, 100))) + ((long) net.time4j.base.c.a(iL, 400)) + ((long) cVar.D0());
            }

            @Override // net.time4j.calendar.frenchrev.b
            c i(long j10) {
                if (j10 < b.ABOLITION) {
                    return b.EQUINOX.i(j10);
                }
                b.f(j10);
                int iB = (int) (net.time4j.base.c.b(((j10 - b.EPOCH) + 2) * 4000, 1460969) + 1);
                long jH = h(new c(iB, 1));
                if (jH > j10) {
                    jH = h(new c(iB - 1, 1));
                    iB--;
                }
                return new c(iB, (int) ((j10 - jH) + 1));
            }
        };
        ROMME = bVar;
        $VALUES = new b[]{aVar, bVar};
        PARIS_OBSERVATORY = p.f(net.time4j.tz.f.AHEAD_OF_UTC, 2, 20, 14.025d);
        l0 l0VarX1 = l0.x1(AMapException.f71884m3, 1, 1);
        b0 b0Var = b0.UTC;
        ABOLITION = ((Long) l0VarX1.v(b0Var)).longValue();
        EPOCH = ((Long) l0.x1(1792, 9, 22).v(b0Var)).longValue();
        ATTRIBUTE = net.time4j.format.a.e("FRENCH_REPUBLICAN_ALGORITHM", b.class);
    }

    private b(String str, int i10) {
    }

    public static net.time4j.engine.c<b> e() {
        return ATTRIBUTE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void f(long j10) {
        if (j10 < -65478 || j10 > 373542) {
            throw new IllegalArgumentException(u.a("Out of range: ", j10));
        }
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public boolean g(int i10) {
        throw new AbstractMethodError();
    }

    abstract long h(c cVar);

    abstract c i(long j10);

    b(String str, int i10, a aVar) {
    }
}