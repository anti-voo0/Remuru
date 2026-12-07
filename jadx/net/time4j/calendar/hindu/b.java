package net.time4j.calendar.hindu;

import java.util.Collections;
import java.util.List;
import net.time4j.engine.b0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AryaSiddhanta.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b LUNAR;
    static final String PREFIX = "AryaSiddhanta@";
    public static final b SOLAR;

    /* JADX INFO: compiled from: AryaSiddhanta.java */
    enum a extends b {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.calendar.hindu.b
        public net.time4j.calendar.hindu.c a() {
            return new c(true);
        }
    }

    /* JADX INFO: compiled from: AryaSiddhanta.java */
    private static class c extends net.time4j.calendar.hindu.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final double f113237c = 365.25868055555554d;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final double f113238d = 30.43822337962963d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final double f113239e = 29.530581807581694d;

        c(boolean z10) {
            super(z10 ? j.f113274k : j.f113275l);
        }

        private boolean q() {
            return this.f113241a == j.f113274k;
        }

        @Override // net.time4j.calendar.hindu.c, net.time4j.engine.l
        public List<net.time4j.engine.j> b() {
            return Collections.singletonList(f.KALI_YUGA);
        }

        @Override // net.time4j.engine.l
        public long e() {
            return q() ? 338699L : 338671L;
        }

        @Override // net.time4j.engine.l
        public long g() {
            return b0.UTC.h(q() ? -1132959L : -1132988L, b0.RATA_DIE);
        }

        @Override // net.time4j.calendar.hindu.c
        d i(int i10, g gVar, e eVar) {
            double dC;
            if (q()) {
                dC = (((((double) (gVar.f() - 1)) * f113238d) + (((double) i10) * f113237c)) + ((double) eVar.c())) - 1.25d;
            } else {
                double d10 = ((double) ((i10 * 12) - 1)) * f113238d;
                double dFloor = (Math.floor(d10 / f113239e) + 1.0d) * f113239e;
                int iC = gVar.h().c();
                if (gVar.a() || Math.ceil((dFloor - d10) / 0.907641572047936d) > iC) {
                    iC--;
                }
                dC = ((((double) (eVar.c() - 1)) * 0.9843527269193898d) + ((((double) iC) * f113239e) + dFloor)) - 0.25d;
            }
            return new d(this.f113241a, i10, gVar, eVar, b0.UTC.h((long) Math.ceil(dC - 1132959.0d), b0.RATA_DIE));
        }

        @Override // net.time4j.calendar.hindu.c
        d j(long j10) {
            double dH = (b0.RATA_DIE.h(j10, b0.UTC) - (-1132959)) + 0.25d;
            if (q()) {
                return new d(this.f113241a, (int) Math.floor(dH / f113237c), g.k(((int) net.time4j.calendar.hindu.c.n(Math.floor(dH / f113238d), 12.0d)) + 1), e.e(((int) Math.floor(net.time4j.calendar.hindu.c.n(dH, f113238d))) + 1), j10);
            }
            double dN = dH - net.time4j.calendar.hindu.c.n(dH, f113239e);
            double dN2 = net.time4j.calendar.hindu.c.n(dN, f113238d);
            boolean z10 = 0.907641572047936d >= dN2 && dN2 > 0.0d;
            int iCeil = (int) (Math.ceil((dN + f113238d) / f113237c) - 1.0d);
            int iN = (int) (net.time4j.calendar.hindu.c.n(Math.ceil(dN / f113238d), 12.0d) + 1.0d);
            int iN2 = (int) (net.time4j.calendar.hindu.c.n(Math.floor((dH * 30.0d) / f113239e), 30.0d) + 1.0d);
            g gVarJ = g.j(iN);
            j jVar = this.f113241a;
            if (z10) {
                gVarJ = gVarJ.m();
            }
            return new d(jVar, iCeil, gVarJ, e.e(iN2), j10);
        }

        @Override // net.time4j.calendar.hindu.c
        boolean m(int i10, g gVar, e eVar) {
            if (i10 < 0 || i10 > 5999 || gVar == null || eVar == null) {
                return false;
            }
            if (q() && (gVar.a() || eVar.a())) {
                return false;
            }
            if (eVar.c() > (q() ? 31 : 30)) {
                return false;
            }
            return !l(i10, gVar, eVar);
        }
    }

    static {
        a aVar = new a("SOLAR", 0);
        SOLAR = aVar;
        b bVar = new b("LUNAR", 1) { // from class: net.time4j.calendar.hindu.b.b
            @Override // net.time4j.calendar.hindu.b
            public net.time4j.calendar.hindu.c a() {
                return new c(false);
            }
        };
        LUNAR = bVar;
        $VALUES = new b[]{aVar, bVar};
    }

    private b(String str, int i10) {
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    abstract net.time4j.calendar.hindu.c a();

    public j b() {
        return this == SOLAR ? j.f113274k : j.f113275l;
    }

    b(String str, int i10, a aVar) {
    }
}