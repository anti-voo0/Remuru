package net.time4j.history;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: NewYearRule.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class n {
    private static final /* synthetic */ n[] $VALUES;
    public static final n BEGIN_OF_JANUARY;
    public static final n BEGIN_OF_MARCH;
    public static final n BEGIN_OF_SEPTEMBER;
    public static final n CALCULUS_PISANUS;
    public static final n CHRISTMAS_STYLE;
    private static final int COUNCIL_OF_TOURS = 567;
    public static final n EASTER_STYLE;
    public static final n EPIPHANY;
    public static final n GOOD_FRIDAY;
    public static final n MARIA_ANUNCIATA;

    /* JADX INFO: compiled from: NewYearRule.java */
    enum a extends n {
        a(String str, int i10) {
            super(str, i10);
        }

        @Override // net.time4j.history.n
        int a(o oVar, net.time4j.history.h hVar) {
            return hVar.e();
        }

        @Override // net.time4j.history.n
        net.time4j.history.h b(j jVar, int i10) {
            return net.time4j.history.h.g(jVar, i10, 1, 1);
        }
    }

    static {
        a aVar = new a("BEGIN_OF_JANUARY", 0);
        BEGIN_OF_JANUARY = aVar;
        n nVar = new n("BEGIN_OF_MARCH", 1) { // from class: net.time4j.history.n.b
            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                return net.time4j.history.h.g(jVar, i10, 3, 1);
            }
        };
        BEGIN_OF_MARCH = nVar;
        n nVar2 = new n("BEGIN_OF_SEPTEMBER", 2) { // from class: net.time4j.history.n.c
            @Override // net.time4j.history.n
            int a(o oVar, net.time4j.history.h hVar) {
                j jVarC = hVar.c();
                int iE = hVar.e();
                int i10 = iE + 1;
                return hVar.compareTo(oVar.d(jVarC, i10)) >= 0 ? i10 : iE;
            }

            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                return net.time4j.history.h.g(jVar, i10 - 1, 9, 1);
            }
        };
        BEGIN_OF_SEPTEMBER = nVar2;
        n nVar3 = new n("CHRISTMAS_STYLE", 3) { // from class: net.time4j.history.n.d
            @Override // net.time4j.history.n
            int a(o oVar, net.time4j.history.h hVar) {
                int iE = hVar.e();
                int i10 = iE + 1;
                return hVar.compareTo(oVar.d(hVar.c(), i10)) >= 0 ? i10 : iE;
            }

            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                return net.time4j.history.h.g(jVar, i10 - 1, 12, 25);
            }
        };
        CHRISTMAS_STYLE = nVar3;
        n nVar4 = new n("EASTER_STYLE", 4) { // from class: net.time4j.history.n.e
            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                int i11;
                int iB = net.time4j.history.e.EASTERN.b(jVar.a(i10));
                int i12 = iB - 1;
                if (i12 > 31) {
                    i12 = iB - 32;
                    i11 = 4;
                } else {
                    i11 = 3;
                }
                return net.time4j.history.h.g(jVar, i10, i11, i12);
            }
        };
        EASTER_STYLE = nVar4;
        n nVar5 = new n("GOOD_FRIDAY", 5) { // from class: net.time4j.history.n.f
            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                int i11;
                int iB = net.time4j.history.e.EASTERN.b(jVar.a(i10));
                int i12 = iB - 2;
                if (i12 > 31) {
                    i12 = iB - 33;
                    i11 = 4;
                } else {
                    i11 = 3;
                }
                return net.time4j.history.h.g(jVar, i10, i11, i12);
            }
        };
        GOOD_FRIDAY = nVar5;
        n nVar6 = new n("MARIA_ANUNCIATA", 6) { // from class: net.time4j.history.n.g
            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                return net.time4j.history.h.g(jVar, i10, 3, 25);
            }
        };
        MARIA_ANUNCIATA = nVar6;
        n nVar7 = new n("CALCULUS_PISANUS", 7) { // from class: net.time4j.history.n.h
            @Override // net.time4j.history.n
            int a(o oVar, net.time4j.history.h hVar) {
                int iE = hVar.e();
                int i10 = iE - 1;
                return hVar.compareTo(b(hVar.c(), i10)) < 0 ? iE - 2 : i10;
            }

            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                return n.MARIA_ANUNCIATA.b(jVar, i10 + 1);
            }

            @Override // net.time4j.history.n
            int c(boolean z10, o oVar, j jVar, int i10, int i11, int i12) {
                return n.MARIA_ANUNCIATA.c(z10, oVar, jVar, i10 + 1, i11, i12);
            }
        };
        CALCULUS_PISANUS = nVar7;
        n nVar8 = new n("EPIPHANY", 8) { // from class: net.time4j.history.n.i
            @Override // net.time4j.history.n
            net.time4j.history.h b(j jVar, int i10) {
                return net.time4j.history.h.g(jVar, i10, 1, 6);
            }
        };
        EPIPHANY = nVar8;
        $VALUES = new n[]{aVar, nVar, nVar2, nVar3, nVar4, nVar5, nVar6, nVar7, nVar8};
    }

    private n(String str, int i10) {
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) $VALUES.clone();
    }

    int a(o oVar, net.time4j.history.h hVar) {
        int iE = hVar.e();
        return hVar.compareTo(b(hVar.c(), iE)) < 0 ? iE - 1 : iE;
    }

    abstract net.time4j.history.h b(j jVar, int i10);

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d A[PHI: r1 r9
      0x002d: PHI (r1v2 int) = (r1v1 int), (r1v0 int) binds: [B:22:0x0042, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r9v5 int) = (r9v2 int), (r9v8 int) binds: [B:22:0x0042, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    int c(boolean z10, o oVar, j jVar, int i10, int i11, int i12) {
        int i13;
        if (i11 >= 5 && i11 <= 8) {
            return i10;
        }
        net.time4j.history.h hVarB = b(jVar, i10);
        int i14 = i10 + 1;
        net.time4j.history.h hVarD = oVar.d(jVar, i14);
        net.time4j.history.h hVarG = net.time4j.history.h.g(jVar, i10, i11, i12);
        if (i11 <= 4) {
            net.time4j.history.h hVarG2 = net.time4j.history.h.g(jVar, i14, i11, i12);
            i13 = hVarG.compareTo(hVarB) >= 0 ? i10 : i14;
            if (hVarG2.compareTo(hVarD) < 0) {
                i10 = i14;
            }
        } else {
            i14 = i10 - 1;
            i13 = net.time4j.history.h.g(jVar, i14, i11, i12).compareTo(hVarB) >= 0 ? i14 : i10;
            if (hVarG.compareTo(hVarD) >= 0) {
            }
        }
        if (i13 <= i10) {
            return z10 ? i13 : i10;
        }
        throw new IllegalArgumentException("Invalid date due to changing new year rule (year too short to cover month and day-of-month): " + hVarG);
    }

    public o d(int i10) {
        if (i10 <= COUNCIL_OF_TOURS) {
            throw new IllegalArgumentException("Defining New-Year-strategy is not supported before Council of Tours in AD 567.");
        }
        o oVar = new o(this, i10);
        n nVar = BEGIN_OF_JANUARY;
        return this != nVar ? new o(nVar, COUNCIL_OF_TOURS).b(oVar) : oVar;
    }

    n(String str, int i10, a aVar) {
    }
}