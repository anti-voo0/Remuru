package net.time4j.calendar;

import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

/* JADX INFO: compiled from: AstronomicalHijriData.java */
/* JADX INFO: loaded from: classes7.dex */
final class b implements o<HijriCalendar> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final b f113099j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f113100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f113102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f113104e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f113105f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f113106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int[] f113107h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long[] f113108i;

    static {
        try {
            f113099j = new b("islamic-umalqura");
        } catch (IOException e10) {
            throw new IllegalStateException(e10);
        }
    }

    b(x xVar) {
        this.f113100a = "islamic-" + xVar.name();
        int i10 = 0;
        this.f113101b = 0;
        this.f113102c = xVar.version();
        int iD = xVar.d();
        this.f113103d = iD;
        int iB = xVar.b();
        this.f113104e = iB;
        if (iB < iD) {
            throw new IllegalArgumentException("Maximum year before minimum year.");
        }
        if (xVar.name().startsWith("islamic")) {
            throw new IllegalArgumentException("Name must not start with \"islamic\".");
        }
        this.f113105f = xVar.a().d();
        int i11 = ((iB - iD) + 1) * 12;
        this.f113107h = new int[i11];
        this.f113108i = new long[i11];
        long j10 = 0;
        while (iD <= this.f113104e) {
            for (int i12 = 1; i12 <= 12; i12++) {
                int iC = xVar.c(iD, i12);
                this.f113107h[i10] = iC;
                this.f113108i[i10] = this.f113105f + j10;
                j10 += (long) iC;
                i10++;
            }
            iD++;
        }
        this.f113106g = (this.f113105f + j10) - 1;
    }

    private static int j(long j10, long[] jArr) {
        int length = jArr.length - 1;
        int i10 = 0;
        while (i10 <= length) {
            int i11 = (i10 + length) / 2;
            if (jArr[i11] <= j10) {
                i10 = i11 + 1;
            } else {
                length = i11 - 1;
            }
        }
        return i10 - 1;
    }

    @Override // net.time4j.engine.l
    public List<net.time4j.engine.j> b() {
        return Collections.singletonList(y.ANNO_HEGIRAE);
    }

    @Override // net.time4j.calendar.o
    public int c(net.time4j.engine.j jVar, int i10, int i11) {
        if (jVar != y.ANNO_HEGIRAE) {
            throw new IllegalArgumentException("Wrong era: " + jVar);
        }
        int i12 = (((i10 - this.f113103d) * 12) + i11) - 1;
        if (i12 >= 0) {
            int[] iArr = this.f113107h;
            if (i12 < iArr.length) {
                return iArr[i12];
            }
        }
        throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Out of bounds: year=", i10, ", month=", i11));
    }

    @Override // net.time4j.calendar.o
    public boolean d(net.time4j.engine.j jVar, int i10, int i11, int i12) {
        int i13;
        return jVar == y.ANNO_HEGIRAE && i10 >= (i13 = this.f113103d) && i10 <= this.f113104e && i11 >= 1 && i11 <= 12 && i12 >= 1 && (((i10 - i13) * 12) + i11) - 1 < this.f113107h.length && i12 <= c(jVar, i10, i11);
    }

    @Override // net.time4j.engine.l
    public long e() {
        return net.time4j.base.c.m(this.f113106g, this.f113101b);
    }

    @Override // net.time4j.engine.l
    public long g() {
        return net.time4j.base.c.m(this.f113105f, this.f113101b);
    }

    @Override // net.time4j.calendar.o
    public int h(net.time4j.engine.j jVar, int i10) {
        if (jVar != y.ANNO_HEGIRAE) {
            throw new IllegalArgumentException("Wrong era: " + jVar);
        }
        if (i10 < this.f113103d || i10 > this.f113104e) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Out of bounds: yearOfEra=", i10));
        }
        int i11 = 0;
        for (int i12 = 1; i12 <= 12; i12++) {
            int i13 = (((i10 - this.f113103d) * 12) + i12) - 1;
            int[] iArr = this.f113107h;
            if (i13 >= iArr.length) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Year range is not fully covered by underlying data: ", i10));
            }
            i11 += iArr[i13];
        }
        return i11;
    }

    String i() {
        return this.f113102c;
    }

    @Override // net.time4j.engine.l
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public long a(HijriCalendar hijriCalendar) {
        if (hijriCalendar.t().equals(this.f113100a)) {
            return net.time4j.base.c.m((this.f113108i[(hijriCalendar.v0().c() + ((hijriCalendar.l() - this.f113103d) * 12)) - 1] + ((long) hijriCalendar.w())) - 1, this.f113101b);
        }
        throw new IllegalArgumentException("Given date does not belong to this calendar system: " + hijriCalendar + " (calendar variants are different).");
    }

    @Override // net.time4j.engine.l
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public HijriCalendar f(long j10) {
        long jF = net.time4j.base.c.f(j10, this.f113101b);
        int iJ = j(jF, this.f113108i);
        if (iJ >= 0) {
            long[] jArr = this.f113108i;
            if (iJ < jArr.length - 1 || jArr[iJ] + ((long) this.f113107h[iJ]) > jF) {
                return HijriCalendar.H0(this.f113100a, (iJ / 12) + this.f113103d, (iJ % 12) + 1, (int) ((jF - jArr[iJ]) + 1));
            }
        }
        throw new IllegalArgumentException(androidx.camera.camera2.internal.u.a("Out of range: ", j10));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0132, code lost:
    
        r18.f113106g = r9 - 1;
        r18.f113107h = r11;
        r18.f113108i = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x013b, code lost:
    
        r5.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x013e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x013f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0140, code lost:
    
        r0.printStackTrace(java.lang.System.err);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0145, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    b(String str) throws IOException {
        v vVarA = v.a(str);
        this.f113100a = str;
        String strB = vVarA.b();
        this.f113101b = vVarA.c();
        String str2 = "data/" + strB.replace(org.objectweb.asm.signature.b.f117578c, '_') + ".data";
        InputStream inputStreamE = net.time4j.base.d.c().e(net.time4j.base.d.c().f("calendar", b.class, str2), true);
        inputStreamE = inputStreamE == null ? net.time4j.base.d.c().d(b.class, str2, true) : inputStreamE;
        try {
            try {
                Properties properties = new Properties();
                properties.load(inputStreamE);
                String property = properties.getProperty("type");
                if (strB.equals(property)) {
                    this.f113102c = properties.getProperty("version", "1.0");
                    long jLongValue = ((Long) net.time4j.format.expert.n.f113726g.j(properties.getProperty("iso-start", "")).v(net.time4j.engine.b0.UTC)).longValue();
                    this.f113105f = jLongValue;
                    int i10 = Integer.parseInt(properties.getProperty("min", "1"));
                    this.f113103d = i10;
                    int i11 = Integer.parseInt(properties.getProperty("max", "0"));
                    this.f113104e = i11;
                    int i12 = 12;
                    int i13 = ((i11 - i10) + 1) * 12;
                    int[] iArr = new int[i13];
                    long[] jArr = new long[i13];
                    int i14 = 0;
                    while (true) {
                        if (i10 > i11) {
                            break;
                        }
                        String property2 = properties.getProperty(String.valueOf(i10));
                        if (property2 == null) {
                            throw new IOException("Wrong file format: " + str2 + " (missing year=" + i10 + ")");
                        }
                        String[] strArrSplit = property2.split(" ");
                        int i15 = 0;
                        while (i15 < Math.min(strArrSplit.length, i12)) {
                            int i16 = Integer.parseInt(strArrSplit[i15]);
                            iArr[i14] = i16;
                            jArr[i14] = jLongValue;
                            jLongValue += (long) i16;
                            i14++;
                            i15++;
                            i12 = 12;
                        }
                        long j10 = jLongValue;
                        if (strArrSplit.length < 12) {
                            int[] iArr2 = new int[i14];
                            long[] jArr2 = new long[i14];
                            System.arraycopy(iArr, 0, iArr2, 0, i14);
                            System.arraycopy(jArr, 0, jArr2, 0, i14);
                            iArr = iArr2;
                            jArr = jArr2;
                            jLongValue = j10;
                            break;
                        }
                        i10++;
                        i12 = 12;
                        jLongValue = j10;
                    }
                } else {
                    throw new IOException("Wrong hijri variant: expected=" + strB + ", found=" + property);
                }
            } finally {
            }
        } catch (NumberFormatException e10) {
            throw new IOException("Wrong file format: " + str2, e10);
        } catch (ParseException e11) {
            throw new IOException("Wrong file format: " + str2, e11);
        }
    }
}