package net.time4j;

import java.util.ArrayList;
import java.util.Comparator;
import net.time4j.engine.n0;
import net.time4j.z;

/* JADX INFO: compiled from: StdNormalizer.java */
/* JADX INFO: loaded from: classes7.dex */
class v0<U extends z> implements net.time4j.engine.f0<U>, Comparator<n0.a<? extends net.time4j.engine.w>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f114432b = 1000000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f114433c = 1000000000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f114434a;

    /* JADX INFO: compiled from: StdNormalizer.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f114436b;

        static {
            int[] iArr = new int[j.values().length];
            f114436b = iArr;
            try {
                iArr[j.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114436b[j.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114436b[j.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114436b[j.MILLIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114436b[j.MICROS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114436b[j.NANOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[h.values().length];
            f114435a = iArr2;
            try {
                iArr2[h.MILLENNIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f114435a[h.CENTURIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f114435a[h.DECADES.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f114435a[h.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f114435a[h.QUARTERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f114435a[h.MONTHS.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f114435a[h.WEEKS.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f114435a[h.DAYS.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private v0(boolean z10) {
        this.f114434a = z10;
    }

    static Comparator<n0.a<? extends net.time4j.engine.w>> a() {
        return new v0(false);
    }

    static int d(net.time4j.engine.w wVar, net.time4j.engine.w wVar2) {
        int iCompare = Double.compare(wVar2.getLength(), wVar.getLength());
        if (iCompare != 0 || wVar.equals(wVar2)) {
            return iCompare;
        }
        throw new IllegalArgumentException("Mixing different units of same length not allowed.");
    }

    static v0<h> p() {
        return new v0<>(false);
    }

    static v0<j> r() {
        return new v0<>(false);
    }

    static v0<z> u() {
        return new v0<>(true);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public int compare(n0.a<? extends net.time4j.engine.w> aVar, n0.a<? extends net.time4j.engine.w> aVar2) {
        return d((net.time4j.engine.w) aVar.b(), (net.time4j.engine.w) aVar2.b());
    }

    @Override // net.time4j.engine.f0
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p<U> g(net.time4j.engine.n0<? extends U> n0Var) {
        long j10;
        long jF;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        int size = n0Var.f().size();
        ArrayList arrayList = new ArrayList(size);
        int i10 = 0;
        long jF2 = 0;
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        long jF3 = 0;
        long jF4 = 0;
        long j20 = 0;
        long j21 = 0;
        long j22 = 0;
        while (i10 < size) {
            long j23 = j20;
            n0.a aVar = (n0.a) n0Var.f().get(i10);
            int i11 = i10;
            long j24 = j17;
            long jA = aVar.a();
            z zVar = (z) aVar.b();
            long j25 = j18;
            if (zVar instanceof h) {
                switch (a.f114435a[((h) h.class.cast(zVar)).ordinal()]) {
                    case 1:
                        jF2 = net.time4j.base.c.f(net.time4j.base.c.i(jA, 1000L), jF2);
                        break;
                    case 2:
                        jF2 = net.time4j.base.c.f(net.time4j.base.c.i(jA, 100L), jF2);
                        break;
                    case 3:
                        jF2 = net.time4j.base.c.f(net.time4j.base.c.i(jA, 10L), jF2);
                        break;
                    case 4:
                        jF2 = net.time4j.base.c.f(jA, jF2);
                        break;
                    case 5:
                        jF4 = net.time4j.base.c.f(net.time4j.base.c.i(jA, 3L), jF4);
                        break;
                    case 6:
                        jF4 = net.time4j.base.c.f(jA, jF4);
                        break;
                    case 7:
                        j22 = jA;
                        break;
                    case 8:
                        j21 = jA;
                        break;
                    default:
                        throw new UnsupportedOperationException(zVar.toString());
                }
            } else if (zVar instanceof j) {
                switch (a.f114436b[((j) j.class.cast(zVar)).ordinal()]) {
                    case 1:
                        j17 = jA;
                        j18 = j25;
                        i10 = i11 + 1;
                        j20 = j23;
                        break;
                    case 2:
                        j18 = jA;
                        j17 = j24;
                        i10 = i11 + 1;
                        j20 = j23;
                        break;
                    case 3:
                        j19 = jA;
                        break;
                    case 4:
                        jF3 = net.time4j.base.c.f(net.time4j.base.c.i(jA, 1000000L), jF3);
                        break;
                    case 5:
                        jF3 = net.time4j.base.c.f(net.time4j.base.c.i(jA, 1000L), jF3);
                        break;
                    case 6:
                        jF3 = net.time4j.base.c.f(jA, jF3);
                        break;
                    default:
                        throw new UnsupportedOperationException(zVar.toString());
                }
            } else {
                arrayList.add(n0.a.c(jA, zVar));
            }
            j17 = j24;
            j18 = j25;
            i10 = i11 + 1;
            j20 = j23;
        }
        long j26 = j17;
        long j27 = j18;
        long j28 = j20;
        if ((j26 | j27 | j19 | jF3) != j28) {
            long j29 = jF3 % androidx.media3.common.z.f49248k;
            long jF5 = net.time4j.base.c.f(j19, jF3 / androidx.media3.common.z.f49248k);
            j12 = jF5 % 60;
            long jF6 = net.time4j.base.c.f(j27, jF5 / 60);
            j11 = jF6 % 60;
            jF = net.time4j.base.c.f(j26, jF6 / 60);
            if (this.f114434a) {
                long j30 = jF % 24;
                long jF7 = net.time4j.base.c.f(j21, jF / 24);
                j14 = j29;
                j10 = jF4;
                j13 = jF7;
                jF = j30;
            } else {
                j13 = j21;
                j14 = j29;
                j10 = jF4;
            }
        } else {
            j10 = jF4;
            jF = j28;
            j11 = jF;
            j12 = j11;
            j13 = j21;
            j14 = j12;
        }
        if ((jF2 | j10 | j13) != j28) {
            long j31 = j10;
            long jF8 = net.time4j.base.c.f(jF2, j31 / 12);
            long j32 = j31 % 12;
            j15 = j14;
            j16 = j12;
            long jF9 = net.time4j.base.c.f(net.time4j.base.c.i(j22, 7L), j13);
            if (jF8 != j28) {
                arrayList.add(n0.a.c(jF8, h.YEARS));
            }
            if (j32 != j28) {
                arrayList.add(n0.a.c(j32, h.MONTHS));
            }
            if (jF9 != j28) {
                arrayList.add(n0.a.c(jF9, h.DAYS));
            }
        } else {
            j15 = j14;
            j16 = j12;
            long j33 = j22;
            if (j33 != j28) {
                arrayList.add(n0.a.c(j33, h.WEEKS));
            }
        }
        if (jF != j28) {
            arrayList.add(n0.a.c(jF, j.HOURS));
        }
        if (j11 != j28) {
            arrayList.add(n0.a.c(j11, j.MINUTES));
        }
        if (j16 != j28) {
            arrayList.add(n0.a.c(j16, j.SECONDS));
        }
        if (j15 != j28) {
            arrayList.add(n0.a.c(j15, j.NANOS));
        }
        return new p<>(arrayList, n0Var.d());
    }
}