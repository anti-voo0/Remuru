package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Set;

/* JADX INFO: compiled from: DecimalProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class g implements i<BigDecimal> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<Void> f113652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.q<BigDecimal> f113653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113655d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char f113656e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final net.time4j.format.g f113657f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f113658g;

    g(net.time4j.engine.q<BigDecimal> qVar, int i10, int i11) {
        this.f113652a = new o((net.time4j.engine.c<Character>) net.time4j.format.a.f113533o);
        this.f113653b = qVar;
        this.f113654c = i10;
        this.f113655d = i11;
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        if (i10 < 2) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Precision must be >= 2: ", i10));
        }
        if (i11 >= i10) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Precision must be bigger than scale: ", i10, ",", i11));
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("Scale must be bigger than zero.");
        }
        this.f113656e = '0';
        this.f113657f = net.time4j.format.g.SMART;
        this.f113658g = 0;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<BigDecimal> a() {
        return this.f113653b;
    }

    @Override // net.time4j.format.expert.i
    public i<BigDecimal> b(net.time4j.engine.q<BigDecimal> qVar) {
        return this.f113653b == qVar ? this : new g(qVar, this.f113654c, this.f113655d);
    }

    @Override // net.time4j.format.expert.i
    public i<BigDecimal> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new g(this.f113652a, this.f113653b, this.f113654c, this.f113655d, ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue(), (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue());
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int i10;
        int i11;
        int iCharAt;
        int length = charSequence.length();
        int iF = wVar.f();
        int iIntValue = z10 ? this.f113658g : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        int i12 = length;
        if (iF >= i12) {
            wVar.l(iF, "Missing digits for: " + this.f113653b.name());
            wVar.o();
            return;
        }
        char cCharValue = z10 ? this.f113656e : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        int iMin = Math.min(i12, iF + 18);
        boolean z11 = true;
        int i13 = 0;
        long j10 = 0;
        while (true) {
            i10 = iF + i13;
            if (i10 >= iMin) {
                break;
            }
            int iCharAt2 = charSequence.charAt(i10) - cCharValue;
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                break;
            }
            j10 = (j10 * 10) + ((long) iCharAt2);
            i13++;
            z11 = false;
        }
        if (z11) {
            wVar.l(iF, "Digit expected.");
            return;
        }
        net.time4j.format.g gVar = z10 ? this.f113657f : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        if (!gVar.a() && i13 != this.f113654c - this.f113655d) {
            wVar.l(iF, "Integer part of decimal element does not match expected width.");
            return;
        }
        wVar.m(i10);
        this.f113652a.d(charSequence, wVar, dVar, null, z10);
        if (wVar.i()) {
            return;
        }
        int i14 = i10 + 1;
        int iMin2 = Math.min(i12, i10 + 19);
        int i15 = 0;
        long j11 = 0;
        while (true) {
            i11 = i14 + i15;
            if (i11 >= iMin2 || (iCharAt = charSequence.charAt(i11) - cCharValue) < 0 || iCharAt > 9) {
                break;
            }
            j11 = (j11 * 10) + ((long) iCharAt);
            i15++;
        }
        if (i15 == 0) {
            wVar.l(i14, "Fraction part expected.");
        } else if (gVar.c() && i15 != this.f113655d) {
            wVar.l(i14, "Fraction part of decimal element does not match expected width.");
        } else {
            wVar.m(i11);
            xVar.N(this.f113653b, com.google.android.gms.internal.measurement.b.a(new BigDecimal(j10).add(new BigDecimal(BigInteger.valueOf(j11), i15))));
        }
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f113653b.equals(gVar.f113653b) && this.f113654c == gVar.f113654c && this.f113655d == gVar.f113655d) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        String plainString = ((BigDecimal) pVar.v(this.f113653b)).setScale(this.f113655d, RoundingMode.FLOOR).toPlainString();
        int length = plainString.length();
        int i10 = 0;
        int i11 = 0;
        int i12 = -1;
        for (int i13 = 0; i13 < length; i13++) {
            if (plainString.charAt(i13) == '.') {
                i12 = i13;
            } else if (i12 >= 0) {
                i11++;
            } else {
                i10++;
            }
        }
        int i14 = this.f113654c;
        int i15 = (i14 - this.f113655d) - i10;
        if (i15 < 0) {
            throw new IllegalArgumentException("Integer part of element value exceeds fixed format width: ".concat(plainString));
        }
        StringBuilder sb2 = new StringBuilder(i14 + 1);
        for (int i16 = 0; i16 < i15; i16++) {
            sb2.append('0');
        }
        for (int i17 = 0; i17 < i10; i17++) {
            sb2.append(plainString.charAt(i17));
        }
        this.f113652a.f(pVar, sb2, dVar, set, z10);
        for (int i18 = 0; i18 < i11; i18++) {
            sb2.append(plainString.charAt(i10 + 1 + i18));
        }
        for (int i19 = 0; i19 < this.f113655d - i11; i19++) {
            sb2.append('0');
        }
        String string = sb2.toString();
        char cCharValue = z10 ? this.f113656e : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        if (cCharValue != '0') {
            int i20 = cCharValue - '0';
            char[] charArray = string.toCharArray();
            for (int i21 = 0; i21 < charArray.length; i21++) {
                char c10 = charArray[i21];
                if (c10 >= '0' && c10 <= '9') {
                    charArray[i21] = (char) (c10 + i20);
                }
            }
            string = new String(charArray);
        }
        int length2 = string.length();
        int length3 = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        appendable.append(string);
        if (length3 != -1 && length2 > 0 && set != null) {
            set.add(new h(this.f113653b, length3, length3 + length2));
        }
        return length2;
    }

    public int hashCode() {
        return (((this.f113654c * 10) + this.f113655d) * 31) + (this.f113653b.hashCode() * 7);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(g.class, sb2, "[element=");
        sb2.append(this.f113653b.name());
        sb2.append(", precision=");
        sb2.append(this.f113654c);
        sb2.append(", scale=");
        return androidx.collection.j0.a(sb2, this.f113655d, ']');
    }

    private g(i<Void> iVar, net.time4j.engine.q<BigDecimal> qVar, int i10, int i11, char c10, net.time4j.format.g gVar, int i12) {
        this.f113652a = iVar;
        this.f113653b = qVar;
        this.f113654c = i10;
        this.f113655d = i11;
        this.f113656e = c10;
        this.f113657f = gVar;
        this.f113658g = i12;
    }
}