package net.time4j.history;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CalendarAlgorithm.java */
/* JADX INFO: loaded from: classes7.dex */
abstract class c implements net.time4j.history.b {
    private static final /* synthetic */ c[] $VALUES;
    public static final c GREGORIAN;
    public static final c JULIAN;
    public static final c SWEDISH;

    /* JADX INFO: compiled from: CalendarAlgorithm.java */
    enum a extends c {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.history.b
        public h a(long j10) {
            long jL = net.time4j.base.b.l(j10);
            int i10 = (int) (jL >> 32);
            int iH = net.time4j.base.b.h(jL);
            int i11 = (int) (jL & 255);
            j jVar = i10 <= 0 ? j.BC : j.AD;
            if (i10 <= 0) {
                i10 = 1 - i10;
            }
            return new h(jVar, i10, iH, i11);
        }

        @Override // net.time4j.history.b
        public boolean b(h hVar) {
            return net.time4j.base.b.f(c.f(hVar), hVar.d(), hVar.b());
        }

        @Override // net.time4j.history.b
        public long c(h hVar) {
            return net.time4j.base.b.j(c.f(hVar), hVar.d(), hVar.b());
        }

        @Override // net.time4j.history.b
        public int d(h hVar) {
            return net.time4j.base.b.d(c.f(hVar), hVar.d());
        }
    }

    static {
        a aVar = new a("GREGORIAN", 0);
        GREGORIAN = aVar;
        c cVar = new c("JULIAN", 1) { // from class: net.time4j.history.c.b
            @Override // net.time4j.history.b
            public h a(long j10) {
                long jI = m.i(j10);
                int i10 = (int) (jI >> 32);
                int iF = m.f(jI);
                int i11 = (int) (jI & 255);
                j jVar = i10 <= 0 ? j.BC : j.AD;
                if (i10 <= 0) {
                    i10 = 1 - i10;
                }
                return new h(jVar, i10, iF, i11);
            }

            @Override // net.time4j.history.b
            public boolean b(h hVar) {
                return m.d(c.f(hVar), hVar.d(), hVar.b());
            }

            @Override // net.time4j.history.b
            public long c(h hVar) {
                return m.h(c.f(hVar), hVar.d(), hVar.b());
            }

            @Override // net.time4j.history.b
            public int d(h hVar) {
                return m.b(c.f(hVar), hVar.d());
            }
        };
        JULIAN = cVar;
        c cVar2 = new c("SWEDISH", 2) { // from class: net.time4j.history.c.c
            @Override // net.time4j.history.b
            public h a(long j10) {
                return j10 == -53576 ? new h(j.AD, 1712, 2, 30) : c.JULIAN.a(j10 + 1);
            }

            @Override // net.time4j.history.b
            public boolean b(h hVar) {
                int iF = c.f(hVar);
                if (hVar.b() == 30 && hVar.d() == 2 && iF == 1712) {
                    return true;
                }
                return m.d(iF, hVar.d(), hVar.b());
            }

            @Override // net.time4j.history.b
            public long c(h hVar) {
                int iF = c.f(hVar);
                if (hVar.b() == 30 && hVar.d() == 2 && iF == 1712) {
                    return -53576L;
                }
                return m.h(iF, hVar.d(), hVar.b()) - 1;
            }

            @Override // net.time4j.history.b
            public int d(h hVar) {
                int iF = c.f(hVar);
                if (hVar.d() == 2 && iF == 1712) {
                    return 30;
                }
                return m.b(iF, hVar.d());
            }
        };
        SWEDISH = cVar2;
        $VALUES = new c[]{aVar, cVar, cVar2};
    }

    private c(String str, int i10) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int f(h hVar) {
        return hVar.c().a(hVar.e());
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }

    c(String str, int i10, a aVar) {
    }
}