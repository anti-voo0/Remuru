package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Set;

/* JADX INFO: compiled from: FractionProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class k implements i<Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f113699h = 999999999;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i<Void> f113700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final net.time4j.engine.q<Integer> f113701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f113704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final char f113705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final net.time4j.format.g f113706g;

    k(net.time4j.engine.q<Integer> qVar, int i10, int i11, boolean z10) {
        this.f113701b = qVar;
        this.f113702c = i10;
        this.f113703d = i11;
        this.f113704e = !z10 && i10 == i11;
        this.f113700a = z10 ? new o((net.time4j.engine.c<Character>) net.time4j.format.a.f113533o) : null;
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Negative min digits: ", i10));
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.input.j.a("Max smaller than min: ", i11, " < ", i10));
        }
        if (i10 > 9) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Min digits out of range: ", i10));
        }
        if (i11 > 9) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Max digits out of range: ", i11));
        }
        this.f113705f = '0';
        this.f113706g = net.time4j.format.g.SMART;
    }

    private int g(BigDecimal bigDecimal, int i10, int i11) {
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(i10);
        return bigDecimal.multiply(BigDecimal.valueOf(i11).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).intValueExact();
    }

    private boolean h() {
        return this.f113700a != null;
    }

    private static BigDecimal i(Number number) {
        return BigDecimal.valueOf(number.longValue());
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<Integer> a() {
        return this.f113701b;
    }

    @Override // net.time4j.format.expert.i
    public i<Integer> b(net.time4j.engine.q<Integer> qVar) {
        return this.f113701b == qVar ? this : new k(qVar, this.f113702c, this.f113703d, h());
    }

    @Override // net.time4j.format.expert.i
    public i<Integer> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new k(this.f113700a, this.f113701b, this.f113702c, this.f113703d, this.f113704e, ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue(), (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int i10;
        int i11;
        net.time4j.format.g gVar = z10 ? this.f113706g : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        int i12 = 9;
        if (!gVar.a() || this.f113704e) {
            i10 = this.f113702c;
            i11 = this.f113703d;
        } else {
            i11 = 9;
            i10 = 0;
        }
        int length = charSequence.length();
        if (wVar.f() >= length) {
            if (i10 > 0) {
                wVar.l(wVar.f(), "Expected fraction digits not found for: " + this.f113701b.name());
                return;
            }
            return;
        }
        if (h()) {
            this.f113700a.d(charSequence, wVar, dVar, null, z10);
            if (wVar.i()) {
                if (i10 == 0) {
                    wVar.a();
                    return;
                }
                return;
            }
        }
        int iF = wVar.f();
        int i13 = iF + i10;
        int iMin = Math.min(i11 + iF, length);
        if (i13 > length && gVar.c()) {
            wVar.l(wVar.f(), "Expected at least " + i10 + " digits.");
            return;
        }
        char cCharValue = z10 ? this.f113705f : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        long j10 = 0;
        while (iF < iMin) {
            int iCharAt = charSequence.charAt(iF) - cCharValue;
            if (iCharAt < 0 || iCharAt > i12) {
                if (iF < i13 && gVar.c()) {
                    wVar.l(wVar.f(), "Expected at least " + i10 + " digits.");
                    return;
                }
                BigDecimal bigDecimalMovePointLeft = new BigDecimal(j10).movePointLeft(iF - wVar.f());
                if (this.f113701b.name().equals("NANO_OF_SECOND")) {
                    xVar.N(l.FRACTION, bigDecimalMovePointLeft);
                    net.time4j.engine.q<Integer> qVar = this.f113701b;
                    xVar.N(qVar, qVar.Y0());
                } else {
                    xVar.M(this.f113701b, g(bigDecimalMovePointLeft, 0, 999999999));
                }
                wVar.m(iF);
            }
            j10 = (j10 * 10) + ((long) iCharAt);
            iF++;
            i12 = 9;
        }
        BigDecimal bigDecimalMovePointLeft2 = new BigDecimal(j10).movePointLeft(iF - wVar.f());
        if (this.f113701b.name().equals("NANO_OF_SECOND")) {
        }
        wVar.m(iF);
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f113701b.equals(kVar.f113701b) && this.f113702c == kVar.f113702c && this.f113703d == kVar.f113703d && h() == kVar.h()) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        net.time4j.engine.d dVar2;
        char cCharValue;
        Set<h> set2;
        int i10;
        int i11;
        BigDecimal bigDecimalI = i((Number) pVar.v(this.f113701b));
        BigDecimal bigDecimalI2 = i((Number) pVar.i(this.f113701b));
        BigDecimal bigDecimalI3 = i((Number) pVar.p(this.f113701b));
        if (bigDecimalI.compareTo(bigDecimalI3) > 0) {
            bigDecimalI = bigDecimalI3;
        }
        BigDecimal bigDecimalSubtract = bigDecimalI.subtract(bigDecimalI2);
        BigDecimal bigDecimalAdd = bigDecimalI3.subtract(bigDecimalI2).add(BigDecimal.ONE);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimalA = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimalA) != 0) {
            bigDecimalA = com.google.android.gms.internal.measurement.b.a(bigDecimalDivide);
        }
        BigDecimal bigDecimal = bigDecimalA;
        if (z10) {
            cCharValue = this.f113705f;
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            cCharValue = ((Character) dVar2.b(net.time4j.format.a.f113531m, '0')).charValue();
        }
        char c10 = cCharValue;
        int length = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        int i12 = 0;
        if (bigDecimal.scale() == 0) {
            if (this.f113702c > 0) {
                if (h()) {
                    this.f113700a.f(pVar, appendable, dVar2, set, z10);
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                while (true) {
                    i11 = this.f113702c;
                    if (i12 >= i11) {
                        break;
                    }
                    appendable.append(c10);
                    i12++;
                }
                i12 = i10 + i11;
            }
            set2 = set;
        } else {
            if (h()) {
                set2 = set;
                this.f113700a.f(pVar, appendable, dVar, set2, z10);
                i12 = 1;
            } else {
                set2 = set;
            }
            String plainString = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), this.f113702c), this.f113703d), roundingMode).toPlainString();
            int i13 = c10 - '0';
            int length2 = plainString.length();
            for (int i14 = 2; i14 < length2; i14++) {
                appendable.append((char) (plainString.charAt(i14) + i13));
                i12++;
            }
        }
        if (length != -1 && i12 > 1 && set2 != null) {
            set2.add(new h(this.f113701b, length + 1, length + i12));
        }
        return i12;
    }

    public int hashCode() {
        return (((this.f113703d * 10) + this.f113702c) * 31) + (this.f113701b.hashCode() * 7);
    }

    net.time4j.engine.r<?> j(net.time4j.engine.r<?> rVar, net.time4j.engine.r<?> rVar2) {
        l lVar = l.FRACTION;
        if (!rVar2.o(lVar)) {
            return rVar;
        }
        int iG = g((BigDecimal) rVar2.v(lVar), ((Integer) rVar.i(this.f113701b)).intValue(), ((Integer) rVar.p(this.f113701b)).intValue());
        rVar2.J(lVar, null);
        rVar2.H(this.f113701b, iG);
        return rVar.H(this.f113701b, iG);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(k.class, sb2, "[element=");
        sb2.append(this.f113701b.name());
        sb2.append(", min-digits=");
        sb2.append(this.f113702c);
        sb2.append(", max-digits=");
        return androidx.collection.j0.a(sb2, this.f113703d, ']');
    }

    private k(i<Void> iVar, net.time4j.engine.q<Integer> qVar, int i10, int i11, boolean z10, char c10, net.time4j.format.g gVar) {
        this.f113700a = iVar;
        this.f113701b = qVar;
        this.f113702c = i10;
        this.f113703d = i11;
        this.f113704e = z10;
        this.f113705f = c10;
        this.f113706g = gVar;
    }
}