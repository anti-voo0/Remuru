package net.time4j.format.expert;

import androidx.camera.core.impl.r3;
import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: LocalizedGMTProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class p implements i<net.time4j.tz.k> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final net.time4j.tz.p f113751i = net.time4j.tz.p.s(64800);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ConcurrentMap<Locale, String> f113752j = new ConcurrentHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ConcurrentMap<Locale, a> f113753k = new ConcurrentHashMap();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ boolean f113754l = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f113755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f113756b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f113757c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Locale f113758d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f113759e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f113760f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final char f113761g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final net.time4j.format.g f113762h;

    /* JADX INFO: compiled from: LocalizedGMTProcessor.java */
    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f113763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f113764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f113765c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f113766d;

        a(String str, String str2, int i10, int i11) {
            this.f113763a = str;
            this.f113764b = str2;
            this.f113765c = i10;
            this.f113766d = i11;
        }
    }

    p(boolean z10) {
        this(z10, true, false, Locale.ROOT, "+", "-", '0', net.time4j.format.g.SMART);
    }

    private static boolean g(char c10, char c11) {
        return c10 == c11 || Character.toUpperCase(c10) == Character.toUpperCase(c11) || Character.toLowerCase(c10) == Character.toLowerCase(c11);
    }

    private static String h(Locale locale) {
        String strPutIfAbsent;
        ConcurrentMap<Locale, String> concurrentMap = f113752j;
        String strP = concurrentMap.get(locale);
        return (strP != null || (strPutIfAbsent = concurrentMap.putIfAbsent(locale, (strP = net.time4j.tz.p.f114398k.p(locale)))) == null) ? strP : strPutIfAbsent;
    }

    private static net.time4j.tz.p i(net.time4j.engine.p pVar, net.time4j.engine.d dVar) {
        net.time4j.engine.c cVar = net.time4j.format.a.f113522d;
        if (dVar.c(cVar)) {
            net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.a(cVar);
            if (kVar instanceof net.time4j.tz.p) {
                return (net.time4j.tz.p) kVar;
            }
        }
        throw new IllegalArgumentException("Cannot extract timezone offset from format attributes for: " + pVar);
    }

    private static a j(Locale locale) {
        a aVar = f113753k.get(locale);
        if (aVar == null) {
            String strP = f113751i.p(locale);
            int length = strP.length();
            for (int i10 = 0; i10 < length; i10++) {
                if (strP.charAt(i10) == 177) {
                    int iIndexOf = strP.indexOf("hh", i10) + 2;
                    int iIndexOf2 = strP.indexOf("mm", iIndexOf);
                    a aVar2 = new a(strP, strP.substring(iIndexOf, iIndexOf2), i10, iIndexOf2 + 2);
                    a aVarPutIfAbsent = f113753k.putIfAbsent(locale, aVar2);
                    return aVarPutIfAbsent != null ? aVarPutIfAbsent : aVar2;
                }
            }
        }
        return aVar;
    }

    private static int k(CharSequence charSequence, int i10, char c10) {
        int i11 = 0;
        for (int i12 = 0; i12 < 2; i12++) {
            int i13 = i10 + i12;
            if (i13 >= charSequence.length()) {
                if (i12 == 0) {
                    return -1000;
                }
                return ~i11;
            }
            int iCharAt = charSequence.charAt(i13) - c10;
            if (iCharAt < 0 || iCharAt > 9) {
                if (i12 == 0) {
                    return -1000;
                }
                return ~i11;
            }
            i11 = (i11 * 10) + iCharAt;
        }
        return i11;
    }

    private static int l(CharSequence charSequence, int i10, char c10) {
        int iCharAt;
        int i11 = 0;
        for (int i12 = 0; i12 < 2; i12++) {
            int i13 = i10 + i12;
            if (i13 >= charSequence.length() || (iCharAt = charSequence.charAt(i13) - c10) < 0 || iCharAt > 9) {
                return -1000;
            }
            i11 = (i11 * 10) + iCharAt;
        }
        return i11;
    }

    private static int m(CharSequence charSequence, int i10, int i11, Locale locale, boolean z10) {
        String[] strArr = {"GMT", h(locale), "UTC", "UT"};
        for (int i12 = 0; i12 < 4; i12++) {
            String str = strArr[i12];
            int length = str.length();
            if (i10 - i11 >= length) {
                String string = charSequence.subSequence(i11, i11 + length).toString();
                if ((z10 && string.equalsIgnoreCase(str)) || (!z10 && string.equals(str))) {
                    return length;
                }
            }
        }
        return 0;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<net.time4j.tz.k> a() {
        return f0.TIMEZONE_OFFSET;
    }

    @Override // net.time4j.format.expert.i
    public i<net.time4j.tz.k> b(net.time4j.engine.q<net.time4j.tz.k> qVar) {
        return this;
    }

    @Override // net.time4j.format.expert.i
    public i<net.time4j.tz.k> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new p(this.f113755a, ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue(), ((Boolean) dVar.b(net.time4j.format.a.f113532n, Boolean.FALSE)).booleanValue(), (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), (String) dVar.b(b.f113569g, "+"), (String) dVar.b(b.f113570h, "-"), ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue(), (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART));
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        String str;
        String str2;
        net.time4j.tz.f fVar;
        int i10;
        net.time4j.format.g gVar;
        int i11;
        int iL;
        net.time4j.tz.p pVarR;
        int iN;
        p pVar = this;
        net.time4j.engine.d dVar2 = dVar;
        int length = charSequence.length();
        int iF = wVar.f();
        if (iF >= length) {
            wVar.l(iF, "Missing localized time zone offset.");
            return;
        }
        Locale locale = z10 ? pVar.f113758d : (Locale) dVar2.b(net.time4j.format.a.f113521c, Locale.ROOT);
        boolean zS = net.time4j.format.b.s(locale);
        boolean zBooleanValue = z10 ? pVar.f113757c : ((Boolean) dVar2.b(net.time4j.format.a.f113532n, Boolean.FALSE)).booleanValue();
        boolean zBooleanValue2 = z10 ? pVar.f113756b : ((Boolean) dVar2.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
        char cCharValue = z10 ? pVar.f113761g : ((Character) dVar2.b(net.time4j.format.a.f113531m, '0')).charValue();
        String str3 = z10 ? pVar.f113759e : (String) dVar2.b(b.f113569g, "+");
        String str4 = z10 ? pVar.f113760f : (String) dVar2.b(b.f113570h, "-");
        a aVarJ = j(locale);
        int length2 = aVarJ.f113763a.length();
        boolean z11 = zBooleanValue;
        net.time4j.tz.p pVar2 = null;
        int i12 = 0;
        int i13 = iF;
        while (i12 < length2) {
            int i14 = length2;
            char cCharAt = aVarJ.f113763a.charAt(i12);
            if (aVarJ.f113765c > i12 || aVarJ.f113766d <= i12) {
                str = str3;
                str2 = str4;
                if (z11) {
                    continue;
                } else {
                    char cCharAt2 = i13 < length ? charSequence.charAt(i13) : (char) 0;
                    if ((zBooleanValue2 || cCharAt != cCharAt2) && !(zBooleanValue2 && g(cCharAt, cCharAt2))) {
                        int iM = m(charSequence, length, iF, locale, zBooleanValue2);
                        if (iM <= 0) {
                            wVar.l(iF, "Literal mismatched in localized time zone offset.");
                            return;
                        } else {
                            xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.f114398k);
                            wVar.m(iF + iM);
                            return;
                        }
                    }
                    i13++;
                }
            } else {
                int iN2 = o.n(charSequence, i13, str3, zBooleanValue2, zS);
                if (iN2 == -1) {
                    iN2 = o.n(charSequence, i13, str4, zBooleanValue2, zS);
                    if (iN2 == -1) {
                        int iM2 = z11 ? 0 : m(charSequence, length, iF, locale, zBooleanValue2);
                        if (iM2 <= 0) {
                            wVar.l(iF, "Missing sign in localized time zone offset.");
                            return;
                        } else {
                            xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.f114398k);
                            wVar.m(iF + iM2);
                            return;
                        }
                    }
                    fVar = net.time4j.tz.f.BEHIND_UTC;
                } else {
                    fVar = net.time4j.tz.f.AHEAD_OF_UTC;
                }
                net.time4j.tz.f fVar2 = fVar;
                int i15 = i13 + iN2;
                int iK = k(charSequence, i15, cCharValue);
                str = str3;
                if (iK == -1000) {
                    wVar.l(i15, "Missing hour part in localized time zone offset.");
                    return;
                }
                if (iK < 0) {
                    iK = ~iK;
                    i10 = i15 + 1;
                } else {
                    i10 = i15 + 2;
                }
                if (i10 >= length) {
                    if (!pVar.f113755a) {
                        wVar.l(i10, "Missing minute part in localized time zone offset.");
                        return;
                    } else {
                        xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.r(fVar2, iK, 0));
                        wVar.m(i10);
                        return;
                    }
                }
                if (z10) {
                    gVar = pVar.f113762h;
                    str2 = str4;
                } else {
                    str2 = str4;
                    gVar = (net.time4j.format.g) dVar2.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
                }
                int iN3 = o.n(charSequence, i10, aVarJ.f113764b, zBooleanValue2, zS);
                if (iN3 != -1) {
                    i10 += iN3;
                } else if (pVar.f113755a) {
                    xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.r(fVar2, iK, 0));
                    wVar.m(i10);
                    return;
                } else if (gVar.c()) {
                    wVar.l(i10, "Mismatch of localized time zone offset separator.");
                    return;
                }
                int iL2 = l(charSequence, i10, cCharValue);
                if (iL2 == -1000) {
                    wVar.l(i10, "Minute part in localized time zone offset does not match expected pattern mm.");
                    return;
                }
                i13 = i10 + 2;
                if (i13 >= length || (iN = o.n(charSequence, i13, aVarJ.f113764b, zBooleanValue2, zS)) == -1) {
                    i11 = -1000;
                    iL = 0;
                } else {
                    int i16 = i13 + iN;
                    iL = l(charSequence, i16, cCharValue);
                    i11 = -1000;
                    i13 = iL == -1000 ? i16 - iN : i16 + 2;
                }
                if (iL == 0 || iL == i11) {
                    pVarR = net.time4j.tz.p.r(fVar2, iK, iL2);
                } else {
                    int iA = androidx.compose.runtime.composer.gapbuffer.b.a(iL2, 60, iK * 3600, iL);
                    if (fVar2 == net.time4j.tz.f.BEHIND_UTC) {
                        iA = -iA;
                    }
                    pVarR = net.time4j.tz.p.t(iA, 0);
                }
                i12 = aVarJ.f113766d - 1;
                pVar2 = pVarR;
            }
            i12++;
            pVar = this;
            dVar2 = dVar;
            length2 = i14;
            str3 = str;
            str4 = str2;
        }
        net.time4j.tz.p pVar3 = pVar2;
        if (pVar3 == null) {
            wVar.l(i13, "Unable to determine localized time zone offset.");
        } else {
            xVar.N(f0.TIMEZONE_OFFSET, pVar3);
            wVar.m(i13);
        }
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f113755a == ((p) obj).f113755a;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        net.time4j.tz.p pVarI;
        int length;
        net.time4j.tz.p pVar2;
        int length2;
        int length3 = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        net.time4j.tz.k kVarX = pVar.f() ? pVar.x() : null;
        if (kVarX == null) {
            pVarI = i(pVar, dVar);
        } else if (kVarX instanceof net.time4j.tz.p) {
            pVarI = (net.time4j.tz.p) kVarX;
        } else {
            if (!(pVar instanceof net.time4j.base.f)) {
                throw new IllegalArgumentException("Cannot extract timezone offset from: " + pVar);
            }
            pVarI = net.time4j.tz.l.c0(kVarX).I((net.time4j.base.f) pVar);
        }
        Locale locale = z10 ? this.f113758d : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT);
        char c10 = '0';
        char cCharValue = z10 ? this.f113761g : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        String str = z10 ? this.f113759e : (String) dVar.b(b.f113569g, "+");
        String str2 = z10 ? this.f113760f : (String) dVar.b(b.f113570h, "-");
        boolean zBooleanValue = z10 ? this.f113757c : ((Boolean) dVar.b(net.time4j.format.a.f113532n, Boolean.FALSE)).booleanValue();
        int iM = pVarI.m();
        int iL = pVarI.l();
        if (!zBooleanValue && iM == 0 && iL == 0) {
            String strH = h(locale);
            appendable.append(strH);
            length = strH.length();
        } else {
            a aVarJ = j(locale);
            int length4 = aVarJ.f113763a.length();
            int i10 = 0;
            int i11 = 0;
            while (i11 < length4) {
                char c11 = c10;
                char cCharAt = aVarJ.f113763a.charAt(i11);
                if (aVarJ.f113765c > i11 || aVarJ.f113766d <= i11) {
                    pVar2 = pVarI;
                    if (!zBooleanValue) {
                        appendable.append(cCharAt);
                        i10++;
                    }
                } else {
                    if (pVarI.o() == net.time4j.tz.f.BEHIND_UTC) {
                        appendable.append(str2);
                        length2 = str2.length();
                    } else {
                        appendable.append(str);
                        length2 = str.length();
                    }
                    int i12 = length2 + i10;
                    int i13 = pVarI.i();
                    int iJ = pVarI.j();
                    int iK = pVarI.k();
                    if (i13 < 10 && !this.f113755a) {
                        appendable.append(cCharValue);
                        i12++;
                    }
                    String strValueOf = String.valueOf(i13);
                    pVar2 = pVarI;
                    for (int i14 = 0; i14 < strValueOf.length(); i14++) {
                        appendable.append((char) ((strValueOf.charAt(i14) - '0') + cCharValue));
                        i12++;
                    }
                    if (iJ == 0 && iK == 0 && this.f113755a) {
                        i10 = i12;
                    } else {
                        appendable.append(aVarJ.f113764b);
                        int length5 = aVarJ.f113764b.length() + i12;
                        if (iJ < 10) {
                            appendable.append(cCharValue);
                            length5++;
                        }
                        String strValueOf2 = String.valueOf(iJ);
                        for (int i15 = 0; i15 < strValueOf2.length(); i15++) {
                            appendable.append((char) ((strValueOf2.charAt(i15) - '0') + cCharValue));
                            length5++;
                        }
                        if (iK != 0) {
                            appendable.append(aVarJ.f113764b);
                            int length6 = aVarJ.f113764b.length() + length5;
                            if (iK < 10) {
                                appendable.append(cCharValue);
                                length6++;
                            }
                            String strValueOf3 = String.valueOf(iK);
                            for (int i16 = 0; i16 < strValueOf3.length(); i16++) {
                                appendable.append((char) ((strValueOf3.charAt(i16) - '0') + cCharValue));
                                length6++;
                            }
                            i10 = length6;
                        } else {
                            i10 = length5;
                        }
                    }
                    i11 = aVarJ.f113766d - 1;
                }
                i11++;
                c10 = c11;
                pVarI = pVar2;
            }
            length = i10;
        }
        if (length3 != -1 && length > 0 && set != null) {
            set.add(new h(f0.TIMEZONE_ID, length3, length3 + length));
        }
        return length;
    }

    public int hashCode() {
        return this.f113755a ? 1 : 0;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(p.class, sb2, "[abbreviated=");
        return r3.a(sb2, this.f113755a, ']');
    }

    private p(boolean z10, boolean z11, boolean z12, Locale locale, String str, String str2, char c10, net.time4j.format.g gVar) {
        this.f113755a = z10;
        this.f113756b = z11;
        this.f113757c = z12;
        this.f113758d = locale;
        this.f113759e = str;
        this.f113760f = str2;
        this.f113761g = c10;
        this.f113762h = gVar;
    }
}