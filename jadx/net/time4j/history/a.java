package net.time4j.history;

import androidx.camera.camera2.internal.u;
import java.util.Arrays;

/* JADX INFO: compiled from: AncientJulianLeapYears.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f113890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f113891d = h.g(j.AD, 8, 1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f113892e = h.g(j.BC, 45, 1, 1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f113893f = -676021;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f113894g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f113895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f113896b;

    /* JADX INFO: renamed from: net.time4j.history.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AncientJulianLeapYears.java */
    class C1242a implements b {
        C1242a() {
        }

        private int e(int i10, int i11) {
            switch (i11) {
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    return 31;
                case 2:
                    return g(i10) ? 29 : 28;
                case 4:
                case 6:
                case 9:
                case 11:
                    return 30;
                default:
                    throw new IllegalArgumentException(android.support.v4.media.a.a("Invalid month: ", i11));
            }
        }

        private int f(h hVar) {
            return hVar.c().a(hVar.e());
        }

        private boolean g(int i10) {
            return Arrays.binarySearch(a.this.f113895a, i10) >= 0;
        }

        @Override // net.time4j.history.b
        public h a(long j10) {
            long j11 = a.f113893f;
            if (j10 >= a.f113893f) {
                return c.JULIAN.a(j10);
            }
            int i10 = 7;
            while (i10 >= -44) {
                j11 -= g(i10) ? 366L : 365L;
                if (j11 <= j10) {
                    int i11 = 1;
                    while (i11 <= 12) {
                        long jE = ((long) e(i10, i11)) + j11;
                        if (jE > j10) {
                            j jVar = i10 <= 0 ? j.BC : j.AD;
                            if (i10 <= 0) {
                                i10 = 1 - i10;
                            }
                            return h.g(jVar, i10, i11, (int) ((j10 - j11) + 1));
                        }
                        i11++;
                        j11 = jE;
                    }
                }
                i10--;
            }
            throw new IllegalArgumentException(u.a("Not valid before 45 BC: ", j10));
        }

        @Override // net.time4j.history.b
        public boolean b(h hVar) {
            int iA;
            if (hVar != null && (iA = hVar.c().a(hVar.e())) >= -44) {
                if (iA >= 8) {
                    return c.JULIAN.b(hVar);
                }
                if (hVar.b() <= e(iA, hVar.d())) {
                    return true;
                }
            }
            return false;
        }

        @Override // net.time4j.history.b
        public long c(h hVar) {
            if (hVar.compareTo(a.f113891d) >= 0) {
                return c.JULIAN.c(hVar);
            }
            if (hVar.compareTo(a.f113892e) < 0) {
                throw new IllegalArgumentException("Not valid before 45 BC: " + hVar);
            }
            int iA = hVar.c().a(hVar.e());
            long jE = a.f113893f;
            for (int i10 = 7; i10 >= iA; i10--) {
                jE -= g(i10) ? 366L : 365L;
            }
            for (int i11 = 1; i11 < hVar.d(); i11++) {
                jE += (long) e(iA, i11);
            }
            return (jE + ((long) hVar.b())) - 1;
        }

        @Override // net.time4j.history.b
        public int d(h hVar) {
            if (hVar.compareTo(a.f113891d) >= 0) {
                return c.JULIAN.d(hVar);
            }
            if (hVar.compareTo(a.f113892e) >= 0) {
                return e(hVar.c().a(hVar.e()), hVar.d());
            }
            throw new IllegalArgumentException("Not valid before 45 BC: " + hVar);
        }
    }

    static {
        int[] iArr = {42, 39, 36, 33, 30, 27, 24, 21, 18, 15, 12, 9};
        f113890c = iArr;
        f113894g = new a(iArr);
    }

    private a(int... iArr) {
        int i10;
        int[] iArr2 = new int[iArr.length];
        int i11 = 0;
        while (true) {
            i10 = 1;
            if (i11 >= iArr.length) {
                break;
            }
            iArr2[i11] = 1 - iArr[i11];
            i11++;
        }
        Arrays.sort(iArr2);
        this.f113895a = iArr2;
        if (iArr2.length == 0) {
            throw new IllegalArgumentException("Missing leap years.");
        }
        int i12 = iArr2[0];
        if (i12 < -44 || iArr2[iArr2.length - 1] >= 8) {
            throw new IllegalArgumentException("Out of range: " + Arrays.toString(iArr));
        }
        while (i10 < iArr.length) {
            int i13 = iArr2[i10];
            if (i13 == i12) {
                throw new IllegalArgumentException("Contains duplicates: " + Arrays.toString(iArr));
            }
            i10++;
            i12 = i13;
        }
        this.f113896b = new C1242a();
    }

    public static a f(int... iArr) {
        return Arrays.equals(iArr, f113890c) ? f113894g : new a(iArr);
    }

    b d() {
        return this.f113896b;
    }

    int[] e() {
        return this.f113895a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f113895a == ((a) obj).f113895a;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f113895a);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < this.f113895a.length; i10++) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            int i11 = 1 - this.f113895a[i10];
            if (i11 > 0) {
                sb2.append("BC ");
                sb2.append(i11);
            } else {
                sb2.append("AD ");
                sb2.append(this.f113895a[i10]);
            }
        }
        return sb2.toString();
    }
}