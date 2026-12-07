package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Set;

/* JADX INFO: compiled from: TwoDigitYearProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class k0 implements i<Integer> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final /* synthetic */ boolean f113707g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<Integer> f113708a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f113709b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final char f113710c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final net.time4j.format.g f113711d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f113712e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f113713f;

    k0(net.time4j.engine.q<Integer> qVar) {
        if (!qVar.name().startsWith("YEAR")) {
            throw new IllegalArgumentException("Year element required: " + qVar);
        }
        this.f113708a = qVar;
        this.f113709b = 0;
        this.f113710c = '0';
        this.f113711d = net.time4j.format.g.SMART;
        this.f113712e = 0;
        this.f113713f = 100;
    }

    private int g(boolean z10, net.time4j.engine.d dVar) {
        int iIntValue = z10 ? this.f113713f : ((Integer) dVar.b(net.time4j.format.a.f113535q, Integer.valueOf(this.f113713f))).intValue();
        if (iIntValue >= 100) {
            return iIntValue;
        }
        throw new IllegalArgumentException(android.support.v4.media.a.a("Pivot year must not be smaller than 100: ", iIntValue));
    }

    private static int h(int i10, int i11) {
        return ((i10 >= i11 % 100 ? (i11 / 100) - 1 : i11 / 100) * 100) + i10;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<Integer> a() {
        return this.f113708a;
    }

    @Override // net.time4j.format.expert.i
    public i<Integer> b(net.time4j.engine.q<Integer> qVar) {
        return this.f113708a == qVar ? this : new k0(qVar);
    }

    @Override // net.time4j.format.expert.i
    public i<Integer> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new k0(this.f113708a, i10, ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue(), (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue(), ((Integer) dVar.b(net.time4j.format.a.f113535q, Integer.valueOf(cVar.y().g()))).intValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int length = charSequence.length();
        int iF = wVar.f();
        int iIntValue = z10 ? this.f113712e : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing digits for: " + this.f113708a.name());
            wVar.o();
            return;
        }
        int iMin = (z10 ? this.f113711d : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART)).c() ? 2 : 9;
        char cCharValue = z10 ? this.f113710c : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        if (this.f113709b > 0 && iIntValue <= 0) {
            int i10 = 0;
            for (int i11 = iF; i11 < length; i11++) {
                int iCharAt = charSequence.charAt(i11) - cCharValue;
                if (iCharAt < 0 || iCharAt > 9) {
                    break;
                }
                i10++;
            }
            iMin = Math.min(iMin, i10 - this.f113709b);
        }
        int i12 = iF + 2;
        int iMin2 = Math.min(length, iMin + iF);
        boolean z11 = true;
        int i13 = iF;
        int iH = 0;
        while (i13 < iMin2) {
            int iCharAt2 = charSequence.charAt(i13) - cCharValue;
            if (iCharAt2 < 0 || iCharAt2 > 9) {
                if (z11) {
                    wVar.l(iF, "Digit expected.");
                    return;
                }
                if (i13 >= i12) {
                    wVar.l(iF, "Not enough digits found for: " + this.f113708a.name());
                    return;
                }
                if (i13 == i12) {
                    iH = h(iH, g(z10, dVar));
                }
                xVar.M(this.f113708a, iH);
                wVar.m(i13);
                return;
            }
            iH = (iH * 10) + iCharAt2;
            i13++;
            z11 = false;
        }
        if (i13 >= i12) {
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
        if (obj instanceof k0) {
            return this.f113708a.equals(((k0) obj).f113708a);
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        int iS = pVar.s(this.f113708a);
        if (iS < 0) {
            if (iS != Integer.MIN_VALUE) {
                throw new IllegalArgumentException(android.support.v4.media.a.a("Negative year cannot be printed as two-digit-year: ", iS));
            }
            throw new IllegalArgumentException("Format context has no year: " + pVar);
        }
        if (g(z10, dVar) != 100) {
            iS = net.time4j.base.c.c(iS, 100);
        }
        String string = Integer.toString(iS);
        char cCharValue = z10 ? this.f113710c : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        int i10 = 0;
        if (cCharValue != '0') {
            int i11 = cCharValue - '0';
            char[] charArray = string.toCharArray();
            for (int i12 = 0; i12 < charArray.length; i12++) {
                charArray[i12] = (char) (charArray[i12] + i11);
            }
            string = new String(charArray);
        }
        int length = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        if (iS < 10) {
            appendable.append(cCharValue);
            i10 = 1;
        }
        appendable.append(string);
        int length2 = string.length() + i10;
        if (length != -1 && length2 > 0 && set != null) {
            set.add(new h(this.f113708a, length, length + length2));
        }
        return length2;
    }

    public int hashCode() {
        return this.f113708a.hashCode();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(k0.class, sb2, "[element=");
        sb2.append(this.f113708a.name());
        sb2.append(']');
        return sb2.toString();
    }

    private k0(net.time4j.engine.q<Integer> qVar, int i10, char c10, net.time4j.format.g gVar, int i11, int i12) {
        this.f113708a = qVar;
        this.f113709b = i10;
        this.f113710c = c10;
        this.f113711d = gVar;
        this.f113712e = i11;
        this.f113713f = i12;
    }
}