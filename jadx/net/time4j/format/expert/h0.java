package net.time4j.format.expert;

import java.io.IOException;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: TimezoneIDProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
enum h0 implements i<net.time4j.tz.k> {
    INSTANCE;

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<net.time4j.tz.k> a() {
        return f0.TIMEZONE_ID;
    }

    @Override // net.time4j.format.expert.i
    public i<net.time4j.tz.k> b(net.time4j.engine.q<net.time4j.tz.k> qVar) {
        return INSTANCE;
    }

    @Override // net.time4j.format.expert.i
    public i<net.time4j.tz.k> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return INSTANCE;
    }

    @Override // net.time4j.format.expert.i
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        char cCharAt;
        char cCharAt2;
        int length = charSequence.length();
        int iF = wVar.f();
        if (iF >= length) {
            wVar.l(iF, "Missing timezone name.");
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        int i10 = iF;
        while (i10 < length && (((cCharAt2 = charSequence.charAt(i10)) >= 'a' && cCharAt2 <= 'z') || ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || cCharAt2 == '-' || cCharAt2 == '_' || cCharAt2 == '/'))) {
            sb2.append(cCharAt2);
            i10++;
        }
        if (!Character.isLetter(sb2.charAt(sb2.length() - 1))) {
            sb2.deleteCharAt(sb2.length() - 1);
            i10--;
        }
        String string = sb2.toString();
        if (string.isEmpty()) {
            wVar.l(iF, "Missing valid timezone id.");
            return;
        }
        if (string.startsWith("Etc/GMT")) {
            wVar.l(iF, "Inverse Etc/GMT-Offsets are not supported, use UTC-Offsets instead.");
            return;
        }
        if (string.equals("Z")) {
            xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.f114398k);
            wVar.m(i10);
            return;
        }
        if (string.equals("UTC") || string.equals("GMT") || string.equals("UT")) {
            if (length <= i10 || !((cCharAt = charSequence.charAt(i10)) == '+' || cCharAt == '-')) {
                xVar.N(f0.TIMEZONE_OFFSET, net.time4j.tz.p.f114398k);
                wVar.m(i10);
                return;
            } else {
                wVar.m(i10);
                j0.f113693f.d(charSequence, wVar, dVar, xVar, z10);
                return;
            }
        }
        List<net.time4j.tz.k> listA = net.time4j.tz.l.A("INCLUDE_ALIAS");
        int size = listA.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            net.time4j.tz.k kVar = listA.get(i12);
            int iCompareTo = kVar.b().compareTo(string);
            if (iCompareTo < 0) {
                i11 = i12 + 1;
            } else {
                if (iCompareTo <= 0) {
                    xVar.N(f0.TIMEZONE_ID, kVar);
                    wVar.m(i10);
                    return;
                }
                size = i12 - 1;
            }
        }
        wVar.l(iF, "Cannot parse to timezone id: ".concat(string));
    }

    @Override // net.time4j.format.expert.i
    public boolean e() {
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        if (!pVar.f()) {
            throw new IllegalArgumentException("Cannot extract timezone id from: " + pVar);
        }
        int length = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        String strB = pVar.x().b();
        appendable.append(strB);
        int length2 = strB.length();
        if (length != -1 && length2 > 0 && set != null) {
            set.add(new h(f0.TIMEZONE_ID, length, length + length2));
        }
        return length2;
    }
}