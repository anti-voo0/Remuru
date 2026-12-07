package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: TimezoneOffsetProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class j0 implements i<net.time4j.tz.k> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final j0 f113693f = new j0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.format.e f113694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f113695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f113696c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f113697d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final net.time4j.format.g f113698e;

    j0(net.time4j.format.e eVar, boolean z10, List<String> list) {
        if (eVar == null) {
            throw new NullPointerException("Missing display mode.");
        }
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Missing zero offsets.");
        }
        ArrayList arrayList = new ArrayList(list);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            if (((String) obj).trim().isEmpty()) {
                throw new IllegalArgumentException("Zero offset must not be white-space-only.");
            }
        }
        this.f113694a = eVar;
        this.f113695b = z10;
        this.f113696c = Collections.unmodifiableList(arrayList);
        this.f113697d = true;
        this.f113698e = net.time4j.format.g.SMART;
    }

    private static net.time4j.tz.p g(net.time4j.engine.p pVar, net.time4j.engine.d dVar) {
        net.time4j.engine.c cVar = net.time4j.format.a.f113522d;
        if (dVar.c(cVar)) {
            net.time4j.tz.k kVar = (net.time4j.tz.k) dVar.a(cVar);
            if (kVar instanceof net.time4j.tz.p) {
                return (net.time4j.tz.p) kVar;
            }
            if (kVar != null) {
                throw new IllegalArgumentException("Use a timezone offset instead of [" + kVar.b() + "] when formatting [" + pVar + "].");
            }
        }
        throw new IllegalArgumentException("Cannot extract timezone offset from format attributes for: " + pVar);
    }

    private static int h(CharSequence charSequence, int i10, net.time4j.format.g gVar) {
        int i11 = 0;
        for (int i12 = 0; i12 < 2; i12++) {
            int i13 = i10 + i12;
            char cCharAt = i13 >= charSequence.length() ? (char) 0 : charSequence.charAt(i13);
            if (cCharAt < '0' || cCharAt > '9') {
                if (i12 == 0 || gVar.c()) {
                    return -1000;
                }
                return ~i11;
            }
            i11 = (i11 * 10) + (cCharAt - '0');
        }
        return i11;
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
        return new j0(this.f113694a, this.f113695b, this.f113696c, ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue(), (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015a  */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        net.time4j.tz.f fVar;
        int iH;
        int i10;
        int i11;
        int i12;
        int i13;
        net.time4j.tz.p pVarT;
        net.time4j.format.e eVar;
        int iH2;
        int i14;
        int length = charSequence.length();
        int iF = wVar.f();
        if (iF >= length) {
            wVar.l(iF, "Missing timezone offset.");
            return;
        }
        for (String str : this.f113696c) {
            int length2 = str.length();
            if (length - iF >= length2) {
                int i15 = length2 + iF;
                String string = charSequence.subSequence(iF, i15).toString();
                boolean zBooleanValue = z10 ? this.f113697d : ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
                if ((zBooleanValue && string.equalsIgnoreCase(str)) || (!zBooleanValue && string.equals(str))) {
                    xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.f114398k);
                    wVar.m(i15);
                    return;
                }
            }
        }
        net.time4j.format.g gVar = z10 ? this.f113698e : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        char cCharAt = charSequence.charAt(iF);
        if (cCharAt == '+') {
            fVar = net.time4j.tz.f.AHEAD_OF_UTC;
        } else {
            if (cCharAt != '-') {
                if (!Character.isDigit(cCharAt) || !gVar.a()) {
                    wVar.l(iF, "Missing sign of timezone offset.");
                    return;
                }
                fVar = net.time4j.tz.f.AHEAD_OF_UTC;
                iH = h(charSequence, iF, gVar);
                if (iH != -1000) {
                    wVar.l(iF, "Hour part in timezone offset does not match expected pattern HH.");
                    return;
                }
                if (iH < 0) {
                    iH = ~iH;
                    i10 = iF + 1;
                } else {
                    i10 = iF + 2;
                }
                if (i10 >= length) {
                    if (this.f113694a != net.time4j.format.e.SHORT) {
                        wVar.l(i10, "Missing minute part in timezone offset.");
                        return;
                    } else {
                        xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.q(fVar, iH));
                        wVar.m(i10);
                        return;
                    }
                }
                if (!this.f113695b) {
                    i11 = 0;
                } else {
                    if (charSequence.charAt(i10) != ':') {
                        if (this.f113694a != net.time4j.format.e.SHORT) {
                            wVar.l(i10, "Colon expected in timezone offset.");
                            return;
                        } else {
                            xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.q(fVar, iH));
                            wVar.m(i10);
                            return;
                        }
                    }
                    i11 = 1;
                }
                int i16 = i11 + i10;
                net.time4j.format.g gVar2 = net.time4j.format.g.STRICT;
                int iH3 = h(charSequence, i16, gVar2);
                if (iH3 == -1000) {
                    if (this.f113694a != net.time4j.format.e.SHORT) {
                        wVar.l(i16, "Minute part in timezone offset does not match expected pattern mm.");
                        return;
                    } else {
                        xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.q(fVar, iH));
                        wVar.m(i10);
                        return;
                    }
                }
                int i17 = i16 + 2;
                if (i17 >= length || !((eVar = this.f113694a) == net.time4j.format.e.LONG || eVar == net.time4j.format.e.FULL)) {
                    i12 = 0;
                    i13 = 0;
                } else {
                    if (!this.f113695b) {
                        iH2 = h(charSequence, i17, gVar2);
                    } else if (charSequence.charAt(i17) == ':') {
                        iH2 = h(charSequence, i16 + 3, gVar2);
                        i14 = 1;
                        if (iH2 != -1000) {
                            if (this.f113694a == net.time4j.format.e.FULL) {
                                wVar.l(i17, "Second part in timezone offset does not match expected pattern ss.");
                                return;
                            }
                            i12 = 0;
                            i13 = 0;
                        } else {
                            int i18 = i17 + i14;
                            int i19 = i18 + 2;
                            if (i18 + 12 > length || charSequence.charAt(i19) != '.') {
                                i17 = i19;
                                i13 = iH2;
                                i12 = 0;
                            } else {
                                int i20 = i18 + 3;
                                int i21 = i18 + 12;
                                int i22 = i20;
                                int i23 = 0;
                                while (i20 < i21) {
                                    char cCharAt2 = charSequence.charAt(i20);
                                    if (cCharAt2 < '0' || cCharAt2 > '9') {
                                        wVar.l(i22, "9 digits in fractional part of timezone offset expected.");
                                        return;
                                    } else {
                                        i23 = (i23 * 10) + (cCharAt2 - '0');
                                        i22++;
                                        i20++;
                                    }
                                }
                                i17 = i22;
                                i12 = i23;
                                i13 = iH2;
                            }
                        }
                    } else {
                        if (this.f113694a == net.time4j.format.e.FULL) {
                            wVar.l(i17, "Colon expected in timezone offset.");
                            return;
                        }
                        iH2 = -1000;
                    }
                    i14 = 0;
                    if (iH2 != -1000) {
                    }
                }
                if (i13 == 0 && i12 == 0) {
                    pVarT = net.time4j.tz.p.r(fVar, iH, iH3);
                } else {
                    int iA = androidx.compose.runtime.composer.gapbuffer.b.a(iH3, 60, iH * 3600, i13);
                    if (fVar == net.time4j.tz.f.BEHIND_UTC) {
                        iA = -iA;
                        i12 = -i12;
                    }
                    pVarT = net.time4j.tz.p.t(iA, i12);
                }
                xVar.N(f0.TIMEZONE_OFFSET, pVarT);
                wVar.m(i17);
                return;
            }
            fVar = net.time4j.tz.f.BEHIND_UTC;
        }
        iF++;
        iH = h(charSequence, iF, gVar);
        if (iH != -1000) {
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
        if (obj instanceof j0) {
            j0 j0Var = (j0) obj;
            if (this.f113694a == j0Var.f113694a && this.f113695b == j0Var.f113695b && this.f113696c.equals(j0Var.f113696c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008f A[PHI: r1
      0x008f: PHI (r1v22 int) = (r1v12 int), (r1v12 int), (r1v12 int), (r1v9 int) binds: [B:41:0x00b2, B:43:0x00b6, B:47:0x00be, B:32:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        net.time4j.tz.p pVarI;
        int i10;
        int length;
        int length2 = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        net.time4j.tz.k kVarX = pVar.f() ? pVar.x() : null;
        if (kVarX == null) {
            pVarI = g(pVar, dVar);
        } else if (kVarX instanceof net.time4j.tz.p) {
            pVarI = (net.time4j.tz.p) kVarX;
        } else {
            if (!(pVar instanceof net.time4j.base.f)) {
                throw new IllegalArgumentException("Cannot extract timezone offset from: " + pVar);
            }
            pVarI = net.time4j.tz.l.c0(kVarX).I((net.time4j.base.f) pVar);
        }
        int iM = pVarI.m();
        int iL = pVarI.l();
        if ((iM | iL) == 0) {
            String str = this.f113696c.get(0);
            appendable.append(str);
            length = str.length();
        } else {
            appendable.append((iM < 0 || iL < 0) ? org.objectweb.asm.signature.b.f117578c : '+');
            int iAbs = Math.abs(iM);
            int i11 = iAbs / 3600;
            int i12 = (iAbs / 60) % 60;
            int i13 = iAbs % 60;
            if (i11 < 10) {
                appendable.append('0');
                i10 = 2;
            } else {
                i10 = 1;
            }
            String strValueOf = String.valueOf(i11);
            appendable.append(strValueOf);
            int length3 = strValueOf.length() + i10;
            net.time4j.format.e eVar = this.f113694a;
            net.time4j.format.e eVar2 = net.time4j.format.e.SHORT;
            if (eVar != eVar2 || i12 != 0) {
                if (this.f113695b) {
                    appendable.append(':');
                    length3++;
                }
                if (i12 < 10) {
                    appendable.append('0');
                    length3++;
                }
                String strValueOf2 = String.valueOf(i12);
                appendable.append(strValueOf2);
                length3 += strValueOf2.length();
                net.time4j.format.e eVar3 = this.f113694a;
                if (eVar3 == eVar2 || eVar3 == net.time4j.format.e.MEDIUM || (eVar3 != net.time4j.format.e.FULL && (i13 | iL) == 0)) {
                    length = length3;
                } else {
                    if (this.f113695b) {
                        appendable.append(':');
                        length3++;
                    }
                    if (i13 < 10) {
                        appendable.append('0');
                        length3++;
                    }
                    String strValueOf3 = String.valueOf(i13);
                    appendable.append(strValueOf3);
                    int length4 = strValueOf3.length() + length3;
                    if (iL != 0) {
                        appendable.append(org.apache.commons.io.j.f116242a);
                        int i14 = length4 + 1;
                        String strValueOf4 = String.valueOf(Math.abs(iL));
                        int length5 = 9 - strValueOf4.length();
                        for (int i15 = 0; i15 < length5; i15++) {
                            appendable.append('0');
                            i14++;
                        }
                        appendable.append(strValueOf4);
                        length = strValueOf4.length() + i14;
                    } else {
                        length = length4;
                    }
                }
            }
        }
        if (length2 != -1 && length > 0 && set != null) {
            set.add(new h(f0.TIMEZONE_ID, length2, length2 + length));
        }
        return length;
    }

    public int hashCode() {
        return (this.f113696c.hashCode() * 31) + (this.f113694a.hashCode() * 7) + (this.f113695b ? 1 : 0);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(j0.class, sb2, "[precision=");
        sb2.append(this.f113694a);
        sb2.append(", extended=");
        sb2.append(this.f113695b);
        sb2.append(", zero-offsets=");
        sb2.append(this.f113696c);
        sb2.append(']');
        return sb2.toString();
    }

    private j0() {
        this.f113694a = net.time4j.format.e.LONG;
        this.f113695b = true;
        this.f113696c = Collections.EMPTY_LIST;
        this.f113697d = true;
        this.f113698e = net.time4j.format.g.SMART;
    }

    private j0(net.time4j.format.e eVar, boolean z10, List<String> list, boolean z11, net.time4j.format.g gVar) {
        this.f113694a = eVar;
        this.f113695b = z10;
        this.f113696c = list;
        this.f113697d = z11;
        this.f113698e = gVar;
    }
}