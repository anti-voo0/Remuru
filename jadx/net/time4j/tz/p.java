package net.time4j.tz;

import androidx.media3.extractor.ts.c0;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.objectweb.asm.w;

/* JADX INFO: compiled from: ZonalOffset.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p implements Comparable<p>, k, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ConcurrentMap<Integer, p> f114391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigDecimal f114392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigDecimal f114393f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigDecimal f114394g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final BigDecimal f114395h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final BigDecimal f114396i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final BigDecimal f114397j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p f114398k;
    private static final long serialVersionUID = -1410512619471503090L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient int f114399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient int f114400b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient String f114401c;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        f114391d = concurrentHashMap;
        f114392e = new BigDecimal(60);
        f114393f = new BigDecimal(3600);
        f114394g = new BigDecimal(-180);
        f114395h = new BigDecimal(w.f117711o3);
        f114396i = new BigDecimal(c0.A);
        f114397j = new BigDecimal(1000000000);
        p pVar = new p(0, 0);
        f114398k = pVar;
        concurrentHashMap.put(0, pVar);
    }

    private p(int i10, int i11) {
        if (i11 != 0) {
            if (Math.abs(i11) > 999999999) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Fraction out of range: ", i11));
            }
            if (i10 < -39600 || i10 > 39600) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Total seconds out of range while fraction is non-zero: ", i10));
            }
            if ((i10 < 0 && i11 > 0) || (i10 > 0 && i11 < 0)) {
                throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Different signs: offset=", i10, ", fraction=", i11));
            }
        } else if (i10 < -64800 || i10 > 64800) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Total seconds out of range: ", i10));
        }
        boolean z10 = i10 < 0 || i11 < 0;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z10 ? org.objectweb.asm.signature.b.f117578c : '+');
        int iAbs = Math.abs(i10);
        int i12 = iAbs / 3600;
        int i13 = (iAbs / 60) % 60;
        int i14 = iAbs % 60;
        if (i12 < 10) {
            sb2.append('0');
        }
        sb2.append(i12);
        sb2.append(':');
        if (i13 < 10) {
            sb2.append('0');
        }
        sb2.append(i13);
        if (i14 != 0 || i11 != 0) {
            sb2.append(':');
            if (i14 < 10) {
                sb2.append('0');
            }
            sb2.append(i14);
            if (i11 != 0) {
                sb2.append(org.apache.commons.io.j.f116242a);
                String strValueOf = String.valueOf(Math.abs(i11));
                int length = 9 - strValueOf.length();
                for (int i15 = 0; i15 < length; i15++) {
                    sb2.append('0');
                }
                sb2.append(strValueOf);
            }
        }
        this.f114401c = sb2.toString();
        this.f114399a = i10;
        this.f114400b = i11;
    }

    public static p e(BigDecimal bigDecimal) {
        if (bigDecimal.compareTo(f114395h) > 0 || bigDecimal.compareTo(f114394g) < 0) {
            throw new IllegalArgumentException("Out of range: " + bigDecimal);
        }
        BigDecimal bigDecimalMultiply = bigDecimal.multiply(f114396i);
        BigDecimal scale = bigDecimalMultiply.setScale(0, RoundingMode.DOWN);
        BigDecimal bigDecimalMultiply2 = bigDecimalMultiply.subtract(scale).setScale(9, RoundingMode.HALF_UP).multiply(f114397j);
        int iIntValueExact = scale.intValueExact();
        int iIntValueExact2 = bigDecimalMultiply2.intValueExact();
        return iIntValueExact2 == 0 ? t(iIntValueExact, 0) : iIntValueExact2 == 1000000000 ? t(iIntValueExact + 1, 0) : iIntValueExact2 == -1000000000 ? t(iIntValueExact - 1, 0) : new p(iIntValueExact, iIntValueExact2);
    }

    public static p f(f fVar, int i10, int i11, double d10) {
        if (fVar == null) {
            throw new NullPointerException("Missing sign.");
        }
        if (i10 < 0 || i10 > 180) {
            throw new IllegalArgumentException("Degrees of longitude out of range (0 <= degrees <= 180).");
        }
        if (i11 < 0 || i11 > 59) {
            throw new IllegalArgumentException("Arc minute out of range (0 <= arcMinutes <= 59).");
        }
        if (Double.compare(d10, 0.0d) < 0 || Double.compare(d10, 60.0d) >= 0) {
            throw new IllegalArgumentException("Arc second out of range (0.0 <= arcSeconds < 60.0).");
        }
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(i10);
        if (i11 != 0) {
            bigDecimalValueOf = bigDecimalValueOf.add(BigDecimal.valueOf(i11).setScale(15, RoundingMode.UNNECESSARY).divide(f114392e, RoundingMode.HALF_UP));
        }
        if (d10 != 0.0d) {
            bigDecimalValueOf = bigDecimalValueOf.add(BigDecimal.valueOf(d10).setScale(15, RoundingMode.FLOOR).divide(f114393f, RoundingMode.HALF_UP));
        }
        if (fVar == f.BEHIND_UTC) {
            bigDecimalValueOf = bigDecimalValueOf.negate();
        }
        return e(bigDecimalValueOf);
    }

    private static String h(int i10, int i11) {
        return "[hours=" + i10 + ",minutes=" + i11 + ']';
    }

    public static p q(f fVar, int i10) {
        return r(fVar, i10, 0);
    }

    public static p r(f fVar, int i10, int i11) {
        if (fVar == null) {
            throw new NullPointerException("Missing sign.");
        }
        if (i10 < 0 || i10 > 18) {
            throw new IllegalArgumentException("Hour part out of range (0 <= hours <= 18) in: " + h(i10, i11));
        }
        if (i11 < 0 || i11 > 59) {
            throw new IllegalArgumentException("Minute part out of range (0 <= minutes <= 59) in: " + h(i10, i11));
        }
        if (i10 == 18 && i11 != 0) {
            throw new IllegalArgumentException("Time zone offset out of range (-18:00:00 <= offset <= 18:00:00) in: " + h(i10, i11));
        }
        int i12 = (i11 * 60) + (i10 * 3600);
        if (fVar == f.BEHIND_UTC) {
            i12 = -i12;
        }
        return t(i12, 0);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    public static p s(int i10) {
        return t(i10, 0);
    }

    public static p t(int i10, int i11) {
        if (i11 != 0) {
            return new p(i10, i11);
        }
        if (i10 == 0) {
            return f114398k;
        }
        if (i10 % 900 != 0) {
            return new p(i10, 0);
        }
        Integer numValueOf = Integer.valueOf(i10);
        ConcurrentMap<Integer, p> concurrentMap = f114391d;
        p pVar = concurrentMap.get(numValueOf);
        if (pVar != null) {
            return pVar;
        }
        concurrentMap.putIfAbsent(numValueOf, new p(i10, 0));
        return concurrentMap.get(numValueOf);
    }

    private static int u(String str, int i10, int i11) {
        int iMin = Math.min(str.length() - i10, i11);
        int i12 = -1;
        for (int i13 = 0; i13 < iMin; i13++) {
            char cCharAt = str.charAt(i10 + i13);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i12 = i12 == -1 ? cCharAt - '0' : (cCharAt - '0') + (i12 * 10);
        }
        return i12;
    }

    public static p v(String str) {
        return w(str, true);
    }

    static p w(String str, boolean z10) {
        String strSubstring;
        int iU;
        int iU2;
        if (str.equals("Z")) {
            return f114398k;
        }
        int length = str.length();
        if (length < 3) {
            strSubstring = str;
        } else if (str.startsWith("UTC")) {
            strSubstring = str.substring(3);
            length -= 3;
        } else {
            if (str.startsWith("GMT")) {
                if (z10) {
                    throw new IllegalArgumentException("Use UTC-prefix for canonical offset instead: ".concat(str));
                }
                return null;
            }
            strSubstring = str;
        }
        if (length >= 2) {
            f fVar = strSubstring.charAt(0) == '-' ? f.BEHIND_UTC : strSubstring.charAt(0) == '+' ? f.AHEAD_OF_UTC : null;
            int iU3 = u(strSubstring, 1, 2);
            if (iU3 >= 0) {
                if (length <= 3) {
                    return r(fVar, iU3, 0);
                }
                int i10 = strSubstring.charAt(2) != ':' ? 4 : 3;
                int iU4 = u(strSubstring, i10, 2);
                if (strSubstring.charAt(i10 - 1) == ':' && iU4 >= 0) {
                    int i11 = i10 + 2;
                    if (length == i11) {
                        return r(fVar, iU3, iU4);
                    }
                    int i12 = i10 + 5;
                    if (length >= i12 && strSubstring.charAt(i11) == ':' && (iU = u(strSubstring, i10 + 3, 2)) >= 0) {
                        int iA = androidx.compose.runtime.composer.gapbuffer.b.a(iU4, 60, iU3 * 3600, iU);
                        f fVar2 = f.BEHIND_UTC;
                        if (fVar == fVar2) {
                            iA = -iA;
                        }
                        if (length == i12) {
                            return t(iA, 0);
                        }
                        if (length == i10 + 15 && strSubstring.charAt(i12) == '.' && (iU2 = u(strSubstring, i10 + 6, 9)) >= 0) {
                            if (fVar == fVar2) {
                                iU2 = -iU2;
                            }
                            return t(iA, iU2);
                        }
                    }
                }
            }
        }
        if (z10) {
            throw new IllegalArgumentException("No canonical zonal offset: ".concat(str));
        }
        return null;
    }

    private Object writeReplace() {
        return new SPX(this, 15);
    }

    @Override // net.time4j.tz.k
    public String b() {
        if (this.f114399a == 0 && this.f114400b == 0) {
            return "Z";
        }
        return "UTC" + this.f114401c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f114399a == pVar.f114399a && this.f114400b == pVar.f114400b) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public int compareTo(p pVar) {
        int i10 = this.f114399a;
        int i11 = pVar.f114399a;
        if (i10 < i11) {
            return -1;
        }
        if (i10 > i11) {
            return 1;
        }
        int i12 = this.f114400b - pVar.f114400b;
        if (i12 < 0) {
            return -1;
        }
        return i12 == 0 ? 0 : 1;
    }

    public int hashCode() {
        return (this.f114400b % 64000) + (~this.f114399a);
    }

    public int i() {
        return Math.abs(this.f114399a) / 3600;
    }

    public int j() {
        return (Math.abs(this.f114399a) / 60) % 60;
    }

    public int k() {
        return Math.abs(this.f114399a) % 60;
    }

    public int l() {
        return this.f114400b;
    }

    public int m() {
        return this.f114399a;
    }

    j n() {
        return j.i0(this);
    }

    public f o() {
        return (this.f114399a < 0 || this.f114400b < 0) ? f.BEHIND_UTC : f.AHEAD_OF_UTC;
    }

    public String p(Locale locale) {
        boolean z10 = this.f114399a == 0 && this.f114400b == 0;
        try {
            return l.f114325w.c(z10, locale);
        } catch (Throwable unused) {
            return z10 ? "GMT" : "GMT±hh:mm";
        }
    }

    public String toString() {
        return this.f114401c;
    }
}