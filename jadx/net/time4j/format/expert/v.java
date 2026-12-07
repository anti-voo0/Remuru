package net.time4j.format.expert;

import androidx.datastore.preferences.protobuf.m2;
import java.io.IOException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: OrdinalProcessor.java */
/* JADX INFO: loaded from: classes7.dex */
final class v implements i<Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map<net.time4j.format.n, String> f113792h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.engine.q<Integer> f113793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<net.time4j.format.n, String> f113794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f113795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f113796d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final char f113797e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final net.time4j.format.g f113798f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Locale f113799g;

    static {
        EnumMap enumMap = new EnumMap(net.time4j.format.n.class);
        enumMap.put(net.time4j.format.n.ONE, "st");
        enumMap.put(net.time4j.format.n.TWO, "nd");
        enumMap.put(net.time4j.format.n.FEW, "rd");
        enumMap.put(net.time4j.format.n.OTHER, "th");
        f113792h = Collections.unmodifiableMap(enumMap);
    }

    v(net.time4j.engine.q<Integer> qVar, Map<net.time4j.format.n, String> map) {
        if (qVar == null) {
            throw new NullPointerException("Missing element.");
        }
        this.f113793a = qVar;
        if (map == null) {
            this.f113794b = null;
        } else {
            Map<net.time4j.format.n, String> mapUnmodifiableMap = Collections.unmodifiableMap(new EnumMap(map));
            this.f113794b = mapUnmodifiableMap;
            if (!mapUnmodifiableMap.containsKey(net.time4j.format.n.OTHER)) {
                throw new IllegalArgumentException("Missing plural category OTHER: " + map);
            }
        }
        this.f113795c = 0;
        this.f113796d = 0;
        this.f113797e = '0';
        this.f113798f = net.time4j.format.g.SMART;
        this.f113799g = Locale.ROOT;
    }

    private String g(net.time4j.engine.d dVar, boolean z10, int i10) {
        net.time4j.format.n nVarE = net.time4j.format.p.h(i() ? Locale.ENGLISH : z10 ? this.f113799g : (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT), net.time4j.format.k.ORDINALS).e(i10);
        if (!h().containsKey(nVarE)) {
            nVarE = net.time4j.format.n.OTHER;
        }
        return h().get(nVarE);
    }

    private Map<net.time4j.format.n, String> h() {
        return i() ? f113792h : this.f113794b;
    }

    private boolean i() {
        return this.f113794b == null;
    }

    @Override // net.time4j.format.expert.i
    public net.time4j.engine.q<Integer> a() {
        return this.f113793a;
    }

    @Override // net.time4j.format.expert.i
    public i<Integer> b(net.time4j.engine.q<Integer> qVar) {
        return this.f113793a == qVar ? this : new v(qVar, this.f113794b);
    }

    @Override // net.time4j.format.expert.i
    public i<Integer> c(c<?> cVar, net.time4j.engine.d dVar, int i10) {
        return new v(this.f113793a, this.f113794b, i10, ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue(), ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue(), (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART), (Locale) dVar.b(net.time4j.format.a.f113521c, Locale.ROOT));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dc  */
    @Override // net.time4j.format.expert.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void d(CharSequence charSequence, w wVar, net.time4j.engine.d dVar, x<?> xVar, boolean z10) {
        int iMin;
        net.time4j.format.g gVar;
        int length = charSequence.length();
        int iF = wVar.f();
        net.time4j.format.g gVar2 = z10 ? this.f113798f : (net.time4j.format.g) dVar.b(net.time4j.format.a.f113524f, net.time4j.format.g.SMART);
        int iIntValue = z10 ? this.f113796d : ((Integer) dVar.b(net.time4j.format.a.f113537s, 0)).intValue();
        if (iIntValue > 0) {
            length -= iIntValue;
        }
        if (iF >= length) {
            wVar.l(iF, "Missing digits for: " + this.f113793a.name());
            wVar.o();
            return;
        }
        char cCharValue = z10 ? this.f113797e : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        int i10 = 9;
        if (this.f113795c <= 0 || iIntValue > 0) {
            iMin = 9;
        } else {
            int i11 = 0;
            for (int i12 = iF; i12 < length; i12++) {
                int iCharAt = charSequence.charAt(i12) - cCharValue;
                if (iCharAt < 0 || iCharAt > 9) {
                    break;
                }
                i11++;
            }
            iMin = Math.min(9, i11 - this.f113795c);
        }
        int i13 = iF + 1;
        int iMin2 = Math.min(length, iMin + iF);
        boolean z11 = true;
        long j10 = 0;
        int i14 = iF;
        while (i14 < iMin2) {
            gVar = gVar2;
            int iCharAt2 = charSequence.charAt(i14) - cCharValue;
            if (iCharAt2 < 0 || iCharAt2 > i10) {
                if (z11) {
                    wVar.l(iF, "Digit expected.");
                    return;
                }
                if (i14 >= i13) {
                    wVar.l(iF, "Not enough digits found for: " + this.f113793a.name());
                    return;
                }
                int i15 = (int) j10;
                String strG = g(dVar, z10, i15);
                int length2 = strG.length() + i14;
                if (length2 >= length) {
                    wVar.l(i14, "Missing or wrong ordinal indicator for: " + this.f113793a.name());
                    return;
                }
                String string = charSequence.subSequence(i14, length2).toString();
                if (string.equals(strG)) {
                    i14 = length2;
                } else if (!gVar.a()) {
                    wVar.l(i14, "Wrong ordinal indicator for: " + this.f113793a.name() + " (expected=" + strG + ", found=" + string + ")");
                    return;
                }
                xVar.M(this.f113793a, i15);
                wVar.m(i14);
                return;
            }
            j10 = (j10 * 10) + ((long) iCharAt2);
            i14++;
            gVar2 = gVar;
            i10 = 9;
            z11 = false;
        }
        gVar = gVar2;
        if (i14 >= i13) {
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
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.f113793a.equals(vVar.f113793a) && h().equals(vVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // net.time4j.format.expert.i
    public int f(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar, Set<h> set, boolean z10) throws IOException {
        int iS = pVar.s(this.f113793a);
        if (iS < 0) {
            if (iS == Integer.MIN_VALUE) {
                return -1;
            }
            throw new IllegalArgumentException("Cannot format negative ordinal numbers: " + pVar);
        }
        String string = Integer.toString(iS);
        char cCharValue = z10 ? this.f113797e : ((Character) dVar.b(net.time4j.format.a.f113531m, '0')).charValue();
        if (cCharValue != '0') {
            int i10 = cCharValue - '0';
            char[] charArray = string.toCharArray();
            for (int i11 = 0; i11 < charArray.length; i11++) {
                charArray[i11] = (char) (charArray[i11] + i10);
            }
            string = new String(charArray);
        }
        int length = appendable instanceof CharSequence ? ((CharSequence) appendable).length() : -1;
        appendable.append(string);
        int length2 = string.length();
        String strG = g(dVar, z10, iS);
        appendable.append(strG);
        int length3 = strG.length() + length2;
        if (length != -1 && length3 > 0 && set != null) {
            set.add(new h(this.f113793a, length, length + length3));
        }
        return length3;
    }

    public int hashCode() {
        return (h().hashCode() * 31) + (this.f113793a.hashCode() * 7);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        m2.a(v.class, sb2, "[element=");
        sb2.append(this.f113793a.name());
        sb2.append(", indicators=");
        sb2.append(h());
        sb2.append(']');
        return sb2.toString();
    }

    private v(net.time4j.engine.q<Integer> qVar, Map<net.time4j.format.n, String> map, int i10, int i11, char c10, net.time4j.format.g gVar, Locale locale) {
        this.f113793a = qVar;
        this.f113794b = map;
        this.f113795c = i10;
        this.f113796d = i11;
        this.f113797e = c10;
        this.f113798f = gVar;
        this.f113799g = locale;
    }
}