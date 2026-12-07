package net.time4j;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import net.time4j.engine.ChronoException;

/* JADX INFO: compiled from: DayPeriod.java */
/* JADX INFO: loaded from: classes7.dex */
public final class n {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final SortedMap<m0, String> f114135d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static n f114136e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final net.time4j.engine.c<n> f114137f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient Locale f114138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient String f114139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient SortedMap<m0, String> f114140c;

    /* JADX INFO: compiled from: DayPeriod.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114141a;

        static {
            int[] iArr = new int[net.time4j.format.x.values().length];
            f114141a = iArr;
            try {
                iArr[net.time4j.format.x.WIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114141a[net.time4j.format.x.NARROW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: DayPeriod.java */
    static class b extends net.time4j.engine.e<String> implements net.time4j.format.v<String>, net.time4j.engine.a0<net.time4j.engine.r<?>, String> {
        private static final long serialVersionUID = 5589976208326940032L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final transient boolean f114142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final transient n f114143b;

        b(boolean z10, Locale locale, String str) {
            this(z10, n.u(locale, str));
        }

        private boolean L(char c10, char c11) {
            if (c10 >= 'a' && c10 <= 'z') {
                c10 = (char) (c10 - ' ');
            }
            if (c11 >= 'a' && c11 <= 'z') {
                c11 = (char) (c11 - ' ');
            }
            if (c10 >= 'A' && c10 <= 'Z') {
                return c10 == c11;
            }
            Locale localeZ = Z();
            return String.valueOf(c10).toUpperCase(localeZ).equals(String.valueOf(c11).toUpperCase(localeZ));
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x013b A[PHI: r3
          0x013b: PHI (r3v6 int) = (r3v4 int), (r3v3 int) binds: [B:63:0x014d, B:55:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private String k0(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar, net.time4j.format.m mVar) {
            String str;
            Map map;
            String str2;
            String str3;
            String str4;
            String strL;
            net.time4j.format.m mVar2 = mVar;
            ArrayList arrayList = new ArrayList();
            String str5 = "pm";
            String str6 = "am";
            if (this.f114142a) {
                arrayList.add("am");
                arrayList.add("pm");
                arrayList.add("midnight");
                arrayList.add("noon");
            } else {
                arrayList.addAll(new LinkedHashSet(this.f114143b.f114140c.values()));
                if (this.f114143b.r()) {
                    arrayList.add("midnight");
                    arrayList.add("noon");
                }
            }
            Map mapS = this.f114143b.r() ? n.s(Z(), N()) : null;
            net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            boolean zBooleanValue = ((Boolean) dVar.b(net.time4j.format.a.f113527i, Boolean.TRUE)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) dVar.b(net.time4j.format.a.f113528j, Boolean.FALSE)).booleanValue();
            int index = parsePosition.getIndex();
            int length = charSequence.length();
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            String strA = null;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                int i12 = i11 + 1;
                ArrayList arrayList2 = arrayList;
                String str7 = (String) obj;
                if (this.f114143b.r()) {
                    if (this.f114142a) {
                        strL = n.l(mapS, xVar, mVar2, str7);
                        if (!mapS.containsKey(strL)) {
                            if (str7.equals("midnight")) {
                                strL = n.l(mapS, xVar, mVar2, str6);
                            } else if (str7.equals("noon")) {
                                strL = n.l(mapS, xVar, mVar2, str5);
                            }
                        }
                    } else {
                        strL = n.l(mapS, xVar, mVar2, str7);
                    }
                    str = mapS.containsKey(strL) ? (String) mapS.get(strL) : null;
                } else {
                    str = str7;
                }
                if (str != null) {
                    int length2 = str.length();
                    map = mapS;
                    int i13 = index;
                    int i14 = 0;
                    boolean z10 = true;
                    while (z10 && i14 < length2) {
                        String str8 = str5;
                        int i15 = index + i14;
                        if (i15 >= length) {
                            str4 = str6;
                            z10 = false;
                        } else {
                            str4 = str6;
                            char cCharAt = charSequence.charAt(i15);
                            char cCharAt2 = str.charAt(i14);
                            boolean zL = zBooleanValue ? L(cCharAt, cCharAt2) : cCharAt == cCharAt2;
                            if (zL) {
                                i13++;
                            }
                            z10 = zL;
                        }
                        i14++;
                        str5 = str8;
                        str6 = str4;
                    }
                    str2 = str5;
                    str3 = str6;
                    if (zBooleanValue2 || length2 == 1) {
                        length2 = i13 - index;
                        if (i10 < length2) {
                            i10 = length2;
                            strA = str7;
                        } else if (strA != null && i10 == length2) {
                            strA = this.f114142a ? null : androidx.camera.core.impl.utils.i.a(strA, "|", str7);
                        }
                    } else if (z10) {
                        if (strA != null) {
                            if (this.f114142a) {
                                i10 = length2;
                            } else {
                                strA = androidx.camera.core.impl.utils.i.a(strA, "|", str7);
                                i10 = length2;
                            }
                        }
                    }
                } else {
                    map = mapS;
                    str2 = str5;
                    str3 = str6;
                }
                mVar2 = mVar;
                i11 = i12;
                arrayList = arrayList2;
                mapS = map;
                str5 = str2;
                str6 = str3;
            }
            if (strA == null) {
                parsePosition.setErrorIndex(index);
                return strA;
            }
            parsePosition.setIndex(index + i10);
            return strA;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("Serialization proxy required.");
        }

        private Object writeReplace() {
            return new SPX(this, 7);
        }

        @Override // net.time4j.engine.e
        protected boolean A(net.time4j.engine.e<?> eVar) {
            return this.f114143b.equals(((b) eVar).f114143b);
        }

        @Override // net.time4j.format.v
        public void J0(net.time4j.engine.p pVar, Appendable appendable, net.time4j.engine.d dVar) throws IOException, ChronoException {
            net.time4j.format.x xVar = (net.time4j.format.x) dVar.b(net.time4j.format.a.f113525g, net.time4j.format.x.WIDE);
            net.time4j.format.m mVar = (net.time4j.format.m) dVar.b(net.time4j.format.a.f113526h, net.time4j.format.m.FORMAT);
            appendable.append(this.f114142a ? ((d) this.f114143b.n(xVar, mVar)).apply(pVar) : ((d) this.f114143b.k(xVar, mVar)).apply(pVar));
        }

        String N() {
            return this.f114143b.f114139b;
        }

        public net.time4j.engine.q<?> P(net.time4j.engine.r<?> rVar) {
            return null;
        }

        public net.time4j.engine.q<?> Q(net.time4j.engine.r<?> rVar) {
            return null;
        }

        Object R() {
            return this.f114143b.f114140c;
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
        public String y0() {
            if (this.f114142a) {
                return "pm";
            }
            return (String) this.f114143b.f114140c.get((m0) this.f114143b.f114140c.lastKey());
        }

        @Override // net.time4j.engine.q
        /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
        public String Y0() {
            if (this.f114142a) {
                return "am";
            }
            return (String) this.f114143b.f114140c.get((m0) this.f114143b.f114140c.firstKey());
        }

        Locale Z() {
            return this.f114143b.f114138a;
        }

        @Override // net.time4j.engine.q
        public boolean Z0() {
            return true;
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q a(net.time4j.engine.r<?> rVar) {
            return null;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
        public String u(net.time4j.engine.r<?> rVar) {
            return y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
        public String v(net.time4j.engine.r<?> rVar) {
            return Y0();
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
        public String p(net.time4j.engine.r<?> rVar) {
            m0 m0Var = (m0) rVar.v(m0.f114112s);
            if (this.f114142a) {
                return n.p(m0Var);
            }
            if (this.f114143b.r()) {
                Map mapS = n.s(Z(), N());
                String str = m0Var.Z0() ? "midnight" : m0Var.r(m0.f1(12)) ? "noon" : null;
                if (str != null && mapS.containsKey(n.l(mapS, net.time4j.format.x.ABBREVIATED, net.time4j.format.m.FORMAT, str))) {
                    return str;
                }
            }
            return (String) this.f114143b.f114140c.get(this.f114143b.q(m0Var));
        }

        boolean d0() {
            return this.f114142a;
        }

        public boolean e0(net.time4j.engine.r<?> rVar, String str) {
            return false;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: g */
        public /* bridge */ /* synthetic */ boolean l(net.time4j.engine.r<?> rVar, String str) {
            return false;
        }

        @Override // net.time4j.format.v
        /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
        public String z(CharSequence charSequence, ParsePosition parsePosition, net.time4j.engine.d dVar) {
            int index = parsePosition.getIndex();
            net.time4j.engine.c<net.time4j.format.m> cVar = net.time4j.format.a.f113526h;
            net.time4j.format.m mVar = net.time4j.format.m.FORMAT;
            net.time4j.format.m mVar2 = (net.time4j.format.m) dVar.b(cVar, mVar);
            String strK0 = k0(charSequence, parsePosition, dVar, mVar2);
            if (strK0 != null || !((Boolean) dVar.b(net.time4j.format.a.f113529k, Boolean.TRUE)).booleanValue()) {
                return strK0;
            }
            parsePosition.setErrorIndex(-1);
            parsePosition.setIndex(index);
            if (mVar2 == mVar) {
                mVar = net.time4j.format.m.STANDALONE;
            }
            return k0(charSequence, parsePosition, dVar, mVar);
        }

        @Override // net.time4j.engine.q
        public Class<String> getType() {
            return String.class;
        }

        @Override // net.time4j.engine.a0
        /* JADX INFO: renamed from: h */
        public /* bridge */ /* synthetic */ net.time4j.engine.r<?> o(net.time4j.engine.r<?> rVar, String str, boolean z10) {
            l0(rVar, str, z10);
            throw null;
        }

        @Override // net.time4j.engine.e, net.time4j.engine.q
        public char l() {
            return this.f114142a ? 'b' : 'B';
        }

        public net.time4j.engine.r<?> l0(net.time4j.engine.r<?> rVar, String str, boolean z10) {
            throw new IllegalArgumentException("Day period element cannot be set.");
        }

        @Override // net.time4j.engine.a0
        public /* bridge */ /* synthetic */ net.time4j.engine.q r(net.time4j.engine.r<?> rVar) {
            return null;
        }

        @Override // net.time4j.engine.q
        public boolean s0() {
            return false;
        }

        @Override // net.time4j.engine.e
        public String toString() {
            StringBuilder sb2 = new StringBuilder(32);
            sb2.append(name());
            sb2.append('@');
            sb2.append(this.f114143b);
            return sb2.toString();
        }

        @Override // net.time4j.engine.e
        protected <T extends net.time4j.engine.r<T>> net.time4j.engine.a0<T, String> y(net.time4j.engine.x<T> xVar) {
            if (xVar.R(m0.f114112s)) {
                return this;
            }
            return null;
        }

        b(boolean z10, n nVar) {
            super(z10 ? "FIXED_DAY_PERIOD" : "APPROXIMATE_DAY_PERIOD");
            this.f114142a = z10;
            this.f114143b = nVar;
        }
    }

    /* JADX INFO: compiled from: DayPeriod.java */
    static class c implements net.time4j.engine.s {
        c() {
        }

        private static n e(Locale locale, net.time4j.engine.d dVar) {
            return dVar.c(n.f114137f) ? (n) dVar.a(n.f114137f) : n.u(locale, (String) dVar.b(net.time4j.format.a.f113520b, "iso8601"));
        }

        private static int f(net.time4j.engine.r<?> rVar) {
            net.time4j.c<Integer, m0> cVar = m0.f114114u;
            if (rVar.o(cVar)) {
                int iIntValue = ((Integer) rVar.v(cVar)).intValue();
                if (iIntValue == 12) {
                    return 0;
                }
                return iIntValue;
            }
            q0<Integer, m0> q0Var = m0.f114116w;
            if (rVar.o(q0Var)) {
                return ((Integer) rVar.v(q0Var)).intValue();
            }
            return -1;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x00e7  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00ea  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0114 A[SYNTHETIC] */
        @Override // net.time4j.engine.s
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public net.time4j.engine.r<?> a(net.time4j.engine.r<?> rVar, Locale locale, net.time4j.engine.d dVar) {
            c0 c0Var;
            c0 c0Var2;
            if (rVar.o(m0.f114112s) || rVar.o(m0.f114118y) || rVar.o(m0.f114117x) || rVar.o(m0.f114115v)) {
                return rVar;
            }
            n nVarE = e(locale, dVar);
            int i10 = 0;
            b bVar = new b(false, nVarE);
            int i11 = 1;
            if (!rVar.o(bVar)) {
                b bVar2 = new b(true, nVarE);
                if (!rVar.o(bVar2)) {
                    return rVar;
                }
                String str = (String) rVar.v(bVar2);
                return ((str.equals("am") || str.equals("midnight")) ? rVar.J(m0.f114113t, c0.AM) : rVar.J(m0.f114113t, c0.PM)).J(bVar2, null);
            }
            String str2 = (String) rVar.v(bVar);
            int i12 = 0;
            c0 c0Var3 = null;
            while (true) {
                int iIndexOf = str2.indexOf(org.objectweb.asm.w.f117690k2, i10);
                String strSubstring = iIndexOf == -1 ? str2.substring(i10) : str2.substring(i10, iIndexOf);
                int i13 = iIndexOf + 1;
                i12 += i11;
                if (nVarE.r() && c0Var3 == null) {
                    if (strSubstring.equals("midnight")) {
                        c0Var2 = c0.AM;
                    } else {
                        if (strSubstring.equals("noon")) {
                            c0Var2 = c0.PM;
                        }
                        while (r12.hasNext()) {
                        }
                    }
                    c0Var3 = c0Var2;
                } else {
                    for (m0 m0Var : nVarE.f114140c.keySet()) {
                        if (((String) nVarE.f114140c.get(m0Var)).equals(strSubstring)) {
                            int iF = f(rVar);
                            m0 m0VarO = nVarE.o(m0Var);
                            if (m0Var.b() >= 12) {
                                c0Var = (m0VarO.compareTo(m0Var) <= 0 && !m0VarO.r(m0.f114107p)) ? iF != -1 ? iF + 12 >= m0Var.b() ? c0.PM : c0.AM : null : c0.PM;
                                if (c0Var != null) {
                                    if (c0Var3 == null || c0Var3 == c0Var) {
                                        c0Var3 = c0Var;
                                    } else {
                                        if (iF != -1) {
                                            if (strSubstring.startsWith("night")) {
                                                c0Var = iF < 6 ? c0.AM : c0.PM;
                                            } else if (strSubstring.startsWith("afternoon")) {
                                                c0Var = iF < 6 ? c0.PM : c0.AM;
                                            }
                                            c0Var3 = c0Var;
                                        }
                                        c0Var3 = null;
                                    }
                                }
                            } else {
                                if (!m0VarO.n(m0.f1(12))) {
                                    c0Var = c0.AM;
                                } else if (iF != -1) {
                                    c0Var = iF >= m0Var.b() ? c0.AM : c0.PM;
                                }
                                if (c0Var != null) {
                                }
                            }
                        }
                    }
                }
                if (i13 <= 0) {
                    break;
                }
                i10 = i13;
                i11 = 1;
            }
            if (c0Var3 == null) {
                return rVar;
            }
            net.time4j.engine.r<?> rVarJ = rVar.J(m0.f114113t, c0Var3);
            return i12 > 1 ? rVarJ.J(bVar, null) : rVarJ;
        }

        @Override // net.time4j.engine.s
        public Set<net.time4j.engine.q<?>> b(Locale locale, net.time4j.engine.d dVar) {
            n nVarE = e(locale, dVar);
            HashSet hashSet = new HashSet();
            hashSet.add(new b(false, nVarE));
            if (!dVar.c(n.f114137f)) {
                hashSet.add(new b(true, nVarE));
            }
            return Collections.unmodifiableSet(hashSet);
        }

        @Override // net.time4j.engine.s
        public boolean c(Class<?> cls) {
            return m0.class.isAssignableFrom(cls);
        }

        @Override // net.time4j.engine.s
        public boolean d(net.time4j.engine.q<?> qVar) {
            return qVar instanceof b;
        }
    }

    /* JADX INFO: compiled from: DayPeriod.java */
    private class d implements net.time4j.engine.t<net.time4j.engine.p, String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f114144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final net.time4j.format.x f114145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final net.time4j.format.m f114146c;

        d(boolean z10, net.time4j.format.x xVar, net.time4j.format.m mVar) {
            if (xVar == null) {
                throw new NullPointerException("Missing text width.");
            }
            if (mVar == null) {
                throw new NullPointerException("Missing output context.");
            }
            this.f114144a = z10;
            this.f114145b = xVar;
            this.f114146c = mVar;
        }

        @Override // net.time4j.engine.t
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String apply(net.time4j.engine.p pVar) {
            m0 m0Var = (m0) pVar.v(m0.f114112s);
            n nVar = n.this;
            Locale locale = nVar.f114138a;
            if (this.f114144a) {
                String strP = n.p(m0Var);
                if (!nVar.r()) {
                    return strP;
                }
                Map mapS = n.s(locale, nVar.f114139b);
                String strL = n.l(mapS, this.f114145b, this.f114146c, strP);
                if (!mapS.containsKey(strL)) {
                    if (strP.equals("midnight")) {
                        strL = n.l(mapS, this.f114145b, this.f114146c, "am");
                    } else if (strP.equals("noon")) {
                        strL = n.l(mapS, this.f114145b, this.f114146c, "pm");
                    }
                }
                if (mapS.containsKey(strL)) {
                    return (String) mapS.get(strL);
                }
            } else {
                if (!nVar.r()) {
                    return (String) nVar.f114140c.get(nVar.q(m0Var));
                }
                Map mapS2 = n.s(locale, nVar.f114139b);
                if (m0Var.Z0()) {
                    String strL2 = n.l(mapS2, this.f114145b, this.f114146c, "midnight");
                    if (mapS2.containsKey(strL2)) {
                        return (String) mapS2.get(strL2);
                    }
                } else if (m0Var.r(m0.f1(12))) {
                    String strL3 = n.l(mapS2, this.f114145b, this.f114146c, "noon");
                    if (mapS2.containsKey(strL3)) {
                        return (String) mapS2.get(strL3);
                    }
                }
                String strL4 = n.l(mapS2, this.f114145b, this.f114146c, (String) nVar.f114140c.get(nVar.q(m0Var)));
                if (mapS2.containsKey(strL4)) {
                    return (String) mapS2.get(strL4);
                }
            }
            c0 c0Var = (c0) m0Var.v(m0.f114113t);
            if (locale == null) {
                locale = Locale.ROOT;
            }
            return c0Var.a(locale);
        }
    }

    static {
        TreeMap treeMap = new TreeMap();
        treeMap.put(m0.d1(), "am");
        treeMap.put(m0.f1(12), "pm");
        SortedMap<m0, String> sortedMapUnmodifiableSortedMap = Collections.unmodifiableSortedMap(treeMap);
        f114135d = sortedMapUnmodifiableSortedMap;
        f114136e = new n(Locale.ROOT, "iso8601", sortedMapUnmodifiableSortedMap);
        f114137f = net.time4j.format.a.e("CUSTOM_DAY_PERIOD", n.class);
    }

    private n(Locale locale, String str, SortedMap<m0, String> sortedMap) {
        this.f114138a = locale;
        this.f114139b = str;
        this.f114140c = Collections.unmodifiableSortedMap(sortedMap);
    }

    private static boolean a(String str) {
        return str.charAt(0) == 'T' && str.length() == 5 && Character.isDigit(str.charAt(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String l(Map<String, String> map, net.time4j.format.x xVar, net.time4j.format.m mVar, String str) {
        if (xVar == net.time4j.format.x.SHORT) {
            xVar = net.time4j.format.x.ABBREVIATED;
        }
        String strA = android.support.v4.media.c.a(new StringBuilder(), w(xVar, mVar), str);
        if (!map.containsKey(strA)) {
            if (mVar == net.time4j.format.m.STANDALONE) {
                net.time4j.format.x xVar2 = net.time4j.format.x.ABBREVIATED;
                return xVar == xVar2 ? l(map, xVar, net.time4j.format.m.FORMAT, str) : l(map, xVar2, mVar, str);
            }
            net.time4j.format.x xVar3 = net.time4j.format.x.ABBREVIATED;
            if (xVar != xVar3) {
                return l(map, xVar3, mVar, str);
            }
        }
        return strA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String p(m0 m0Var) {
        int iIntValue = ((Integer) m0Var.v(m0.A)).intValue();
        return (iIntValue == 0 || iIntValue == 1440) ? "midnight" : iIntValue < 720 ? "am" : iIntValue == 720 ? "noon" : "pm";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r() {
        return this.f114138a != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<String, String> s(Locale locale, String str) {
        Map<String, String> mapO = net.time4j.format.b.d(str, locale).o();
        return (str.equals("iso8601") || "true".equals(mapO.get("hasDayPeriods"))) ? mapO : net.time4j.format.b.d("iso8601", locale).o();
    }

    public static n t(Locale locale) {
        return u(locale, "iso8601");
    }

    static n u(Locale locale, String str) {
        String language = locale.getLanguage();
        if (language.equals("nn")) {
            locale = new Locale("nb");
        }
        Map<String, String> mapS = s(locale, str);
        TreeMap treeMap = new TreeMap();
        for (String str2 : mapS.keySet()) {
            if (a(str2)) {
                int i10 = Integer.parseInt(str2.substring(1, 3));
                int i11 = Integer.parseInt(str2.substring(3, 5));
                m0 m0VarS = m0.f114107p;
                if (i10 != 24) {
                    if (i10 < 0 || i10 >= 24 || i11 < 0 || i11 >= 60) {
                        throw new IllegalStateException("Invalid time key: ".concat(str2));
                    }
                    m0VarS = m0VarS.S((i10 * 60) + i11, j.MINUTES);
                } else if (i11 != 0) {
                    throw new IllegalStateException("Invalid time key: ".concat(str2));
                }
                treeMap.put(m0VarS, mapS.get(str2));
            }
        }
        if (treeMap.isEmpty() || language.isEmpty()) {
            return f114136e;
        }
        Iterator it = treeMap.keySet().iterator();
        String str3 = "";
        while (it.hasNext()) {
            String str4 = (String) treeMap.get((m0) it.next());
            if (str4.equals(str3)) {
                it.remove();
            } else {
                str3 = str4;
            }
        }
        return new n(locale, str, treeMap);
    }

    public static n v(Map<m0, String> map) {
        if (map.isEmpty()) {
            throw new IllegalArgumentException("Label map is empty.");
        }
        TreeMap treeMap = new TreeMap(map);
        for (m0 m0Var : map.keySet()) {
            if (m0Var.b() == 24) {
                treeMap.put(m0.f114107p, map.get(m0Var));
                treeMap.remove(m0Var);
            } else if (map.get(m0Var).isEmpty()) {
                throw new IllegalArgumentException("Map has empty label: " + map);
            }
        }
        return new n(null, "", treeMap);
    }

    private static String w(net.time4j.format.x xVar, net.time4j.format.m mVar) {
        int i10 = a.f114141a[xVar.ordinal()];
        char upperCase = i10 != 1 ? i10 != 2 ? 'a' : 'n' : 'w';
        if (mVar == net.time4j.format.m.STANDALONE) {
            upperCase = Character.toUpperCase(upperCase);
        }
        return "P(" + upperCase + ")_";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            Locale locale = this.f114138a;
            if (locale == null) {
                if (nVar.f114138a != null) {
                    return false;
                }
            } else if (!locale.equals(nVar.f114138a)) {
                return false;
            }
            if (this.f114140c.equals(nVar.f114140c) && this.f114139b.equals(nVar.f114139b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f114140c.hashCode();
    }

    public net.time4j.engine.t<net.time4j.engine.p, String> j() {
        return k(net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public net.time4j.engine.t<net.time4j.engine.p, String> k(net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return new d(false, xVar, mVar);
    }

    public net.time4j.engine.t<net.time4j.engine.p, String> m() {
        return n(net.time4j.format.x.WIDE, net.time4j.format.m.FORMAT);
    }

    public net.time4j.engine.t<net.time4j.engine.p, String> n(net.time4j.format.x xVar, net.time4j.format.m mVar) {
        return new d(true, xVar, mVar);
    }

    public m0 o(m0 m0Var) {
        if (m0Var.b() == 24) {
            m0Var = m0.f114107p;
        }
        for (m0 m0Var2 : this.f114140c.keySet()) {
            if (m0Var.h(m0Var2)) {
                return m0Var2;
            }
        }
        return this.f114140c.firstKey();
    }

    public m0 q(m0 m0Var) {
        if (m0Var.b() == 24) {
            m0Var = m0.f114107p;
        }
        m0 m0VarLastKey = this.f114140c.lastKey();
        for (m0 m0Var2 : this.f114140c.keySet()) {
            if (m0Var.r(m0Var2)) {
                return m0Var2;
            }
            if (m0Var.compareTo(m0Var2) < 0) {
                return m0VarLastKey;
            }
            m0VarLastKey = m0Var2;
        }
        return m0VarLastKey;
    }

    public String toString() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "DayPeriod[");
        if (r()) {
            sbA.append("locale=");
            sbA.append(this.f114138a);
            sbA.append(',');
            if (!this.f114139b.equals("iso8601")) {
                sbA.append(",calendar-type=");
                sbA.append(this.f114139b);
                sbA.append(',');
            }
        }
        sbA.append(this.f114140c);
        sbA.append(']');
        return sbA.toString();
    }
}