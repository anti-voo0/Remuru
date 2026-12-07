package net.time4j.history;

import androidx.camera.camera2.internal.q2;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.time4j.engine.b0;
import net.time4j.engine.d0;
import net.time4j.engine.q;
import net.time4j.engine.q0;
import net.time4j.format.v;
import net.time4j.l0;

/* JADX INFO: compiled from: ChronoHistory.java */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements q0, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final net.time4j.engine.c<p> f113898p = net.time4j.format.a.e("YEAR_DEFINITION", p.class);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f113899q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f113900r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f113901s;
    private static final long serialVersionUID = 4100690610730913643L;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f113902t = 999984973;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f113903u = 999979465;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f113904v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final d f113905w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final d f113906x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final Map<String, d> f113907y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final transient net.time4j.history.internal.b f113908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final transient List<f> f113909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final transient net.time4j.history.a f113910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient o f113911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final transient g f113912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient q<h> f113913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient q<j> f113914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final transient v<Integer> f113915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final transient q<Integer> f113916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final transient q<Integer> f113917j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final transient v<Integer> f113918k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final transient v<Integer> f113919l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final transient v<Integer> f113920m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final transient q<Integer> f113921n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final transient Set<q<?>> f113922o;

    /* JADX INFO: compiled from: ChronoHistory.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f113923a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f113924b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f113925c;

        static {
            int[] iArr = new int[p.values().length];
            f113925c = iArr;
            try {
                iArr[p.DUAL_DATING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f113925c[p.AFTER_NEW_YEAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f113925c[p.BEFORE_NEW_YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[j.values().length];
            f113924b = iArr2;
            try {
                iArr2[j.HISPANIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f113924b[j.BYZANTINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f113924b[j.AB_URBE_CONDITA.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[net.time4j.history.internal.b.values().length];
            f113923a = iArr3;
            try {
                iArr3[net.time4j.history.internal.b.PROLEPTIC_GREGORIAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f113923a[net.time4j.history.internal.b.PROLEPTIC_JULIAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f113923a[net.time4j.history.internal.b.PROLEPTIC_BYZANTINE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f113923a[net.time4j.history.internal.b.SWEDEN.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f113923a[net.time4j.history.internal.b.INTRODUCTION_ON_1582_10_15.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f113923a[net.time4j.history.internal.b.SINGLE_CUTOVER_DATE.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    static {
        net.time4j.history.internal.b bVar = net.time4j.history.internal.b.PROLEPTIC_GREGORIAN;
        c cVar = c.GREGORIAN;
        f113899q = new d(bVar, Collections.singletonList(new f(Long.MIN_VALUE, cVar, cVar)));
        net.time4j.history.internal.b bVar2 = net.time4j.history.internal.b.PROLEPTIC_JULIAN;
        c cVar2 = c.JULIAN;
        d dVar = new d(bVar2, Collections.singletonList(new f(Long.MIN_VALUE, cVar2, cVar2)));
        f113900r = dVar;
        net.time4j.history.internal.b bVar3 = net.time4j.history.internal.b.PROLEPTIC_BYZANTINE;
        List listSingletonList = Collections.singletonList(new f(Long.MIN_VALUE, cVar2, cVar2));
        n nVar = n.BEGIN_OF_SEPTEMBER;
        f113901s = new d(bVar3, listSingletonList, null, new o(nVar, Integer.MAX_VALUE), g.e((l0) l0.Y0().m0()));
        long jLongValue = ((Long) l0.x1(1582, 10, 15).v(b0.MODIFIED_JULIAN_DATE)).longValue();
        f113904v = jLongValue;
        d dVarF = F(jLongValue);
        f113905w = dVarF;
        ArrayList arrayList = new ArrayList();
        c cVar3 = c.SWEDISH;
        arrayList.add(new f(-57959L, cVar2, cVar3));
        arrayList.add(new f(-53575L, cVar3, cVar2));
        arrayList.add(new f(-38611L, cVar2, cVar));
        d dVar2 = new d(net.time4j.history.internal.b.SWEDEN, Collections.unmodifiableList(arrayList));
        f113906x = dVar2;
        HashMap map = new HashMap();
        j jVar = j.AD;
        l0 l0VarD = dVar.d(h.g(jVar, 988, 3, 1));
        l0 l0VarD2 = dVar.d(h.g(jVar, 1382, 12, 24));
        l0 l0VarD3 = dVar.d(h.g(jVar, 1421, 12, 24));
        l0 l0VarD4 = dVar.d(h.g(jVar, 1699, 12, 31));
        n nVar2 = n.BEGIN_OF_JANUARY;
        o oVarD = nVar2.d(1383);
        n nVar3 = n.CHRISTMAS_STYLE;
        map.put("ES", dVarF.K(oVarD.b(nVar3.d(1556))).J(g.h(l0VarD2)));
        map.put("PT", dVarF.K(nVar2.d(1422).b(nVar3.d(1556))).J(g.h(l0VarD3)));
        map.put("FR", G(l0.x1(1582, 12, 20)).K(n.EASTER_STYLE.d(1567)));
        map.put("DE", dVarF.K(nVar3.d(1544)));
        map.put("DE-BAYERN", G(l0.x1(1583, 10, 16)).K(nVar3.d(1544)));
        map.put("DE-PREUSSEN", G(l0.x1(1610, 9, 2)).K(nVar3.d(1559)));
        map.put("DE-PROTESTANT", G(l0.x1(1700, 3, 1)).K(nVar3.d(1559)));
        map.put("NL", G(l0.x1(1583, 1, 1)));
        map.put("AT", G(l0.x1(1584, 1, 17)));
        map.put("CH", G(l0.x1(1584, 1, 22)));
        map.put("HU", G(l0.x1(1587, 11, 1)));
        d dVarG = G(l0.x1(1700, 3, 1));
        n nVar4 = n.MARIA_ANUNCIATA;
        map.put("DK", dVarG.K(nVar4.d(1623)));
        map.put("NO", G(l0.x1(1700, 3, 1)).K(nVar4.d(1623)));
        map.put("IT", dVarF.K(nVar3.d(1583)));
        map.put("IT-FLORENCE", dVarF.K(nVar4.d(1749)));
        map.put("IT-PISA", dVarF.K(n.CALCULUS_PISANUS.d(1749)));
        n nVar5 = n.BEGIN_OF_MARCH;
        map.put("IT-VENICE", dVarF.K(nVar5.d(1798)));
        map.put("GB", G(l0.x1(1752, 9, 14)).K(nVar3.d(1087).b(nVar2.d(1155)).b(nVar4.d(1752))));
        map.put("GB-SCT", G(l0.x1(1752, 9, 14)).K(nVar3.d(1087).b(nVar2.d(1155)).b(nVar4.d(1600))));
        map.put("RU", G(l0.x1(1918, 2, 14)).K(nVar2.d(988).b(nVar5.d(1493)).b(nVar.d(1700))).J(g.d(l0VarD, l0VarD4)));
        map.put("SE", dVar2);
        f113907y = Collections.unmodifiableMap(map);
    }

    private d(net.time4j.history.internal.b bVar, List<f> list) {
        this(bVar, list, null, null, g.f113930d);
    }

    private boolean A(h hVar) {
        int iA = hVar.c().a(hVar.e());
        return this == f113901s ? iA < -5508 || (iA == -5508 && hVar.d() < 9) || iA > f113903u : this == f113900r ? Math.abs(iA) > f113903u : this == f113899q ? Math.abs(iA) > 999999999 : iA < -44 || iA > 9999;
    }

    public static d D(Locale locale) {
        d dVar;
        String country = locale.getCountry();
        if (locale.getVariant().isEmpty()) {
            dVar = null;
        } else {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(country, "-");
            sbA.append(locale.getVariant());
            country = sbA.toString();
            dVar = f113907y.get(country);
        }
        if (dVar == null) {
            dVar = f113907y.get(country);
        }
        return dVar == null ? f113905w : dVar;
    }

    public static d E() {
        return f113905w;
    }

    private static d F(long j10) {
        return new d(j10 == f113904v ? net.time4j.history.internal.b.INTRODUCTION_ON_1582_10_15 : net.time4j.history.internal.b.SINGLE_CUTOVER_DATE, Collections.singletonList(new f(j10, c.JULIAN, c.GREGORIAN)));
    }

    public static d G(l0 l0Var) {
        if (l0Var.equals(l0.Y0().m0())) {
            return f113900r;
        }
        if (l0Var.equals(l0.Y0().n0())) {
            return f113899q;
        }
        long jLongValue = ((Long) l0Var.v(b0.MODIFIED_JULIAN_DATE)).longValue();
        c(jLongValue);
        return jLongValue == f113904v ? f113905w : F(jLongValue);
    }

    public static d H() {
        return f113906x;
    }

    private static void c(long j10) {
        if (j10 < f113904v) {
            throw new IllegalArgumentException("Gregorian calendar did not exist before 1582-10-15");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d j(String str) {
        d dVarK;
        int i10;
        String[] strArrSplit;
        String[] strArrSplit2;
        String[] strArrSplit3;
        if (!str.startsWith("historic-")) {
            throw new IllegalArgumentException("Variant does not start with \"historic-\": ".concat(str));
        }
        String[] strArrSplit4 = str.substring(9).split(":");
        if (strArrSplit4.length == 0) {
            throw new IllegalArgumentException("Invalid variant description.");
        }
        net.time4j.history.internal.b bVarValueOf = net.time4j.history.internal.b.valueOf(strArrSplit4[0]);
        switch (a.f113923a[bVarValueOf.ordinal()]) {
            case 1:
                return f113899q;
            case 2:
                return f113900r;
            case 3:
                return f113901s;
            case 4:
                dVarK = f113906x;
                i10 = 1;
                strArrSplit = strArrSplit4[i10].split("=");
                if (strArrSplit[0].equals("ancient-julian-leap-years")) {
                    String strA = androidx.core.content.g.a(strArrSplit[1], 1, 1);
                    if (!strA.isEmpty()) {
                        String[] strArrSplit5 = strA.split(",");
                        int[] iArr = new int[strArrSplit5.length];
                        for (int i11 = 0; i11 < strArrSplit5.length; i11++) {
                            iArr[i11] = 1 - Integer.parseInt(strArrSplit5[i11]);
                        }
                        dVarK = dVarK.I(net.time4j.history.a.f(iArr));
                    }
                }
                strArrSplit2 = strArrSplit4[i10 + 1].split("=");
                if (strArrSplit2[0].equals("new-year-strategy")) {
                    String str2 = strArrSplit2[1];
                    o oVarB = null;
                    for (String str3 : str2.substring(1, str2.length() - 1).split(",")) {
                        String[] strArrSplit6 = str3.split("->");
                        n nVarValueOf = n.valueOf(strArrSplit6[0]);
                        int i12 = strArrSplit6.length == 2 ? Integer.parseInt(strArrSplit6[1]) : Integer.MAX_VALUE;
                        if (oVarB != null) {
                            oVarB = oVarB.b(nVarValueOf.d(i12));
                        } else if (nVarValueOf != n.BEGIN_OF_JANUARY || i12 != 567) {
                            oVarB = nVarValueOf.d(i12);
                        }
                    }
                    dVarK = dVarK.K(oVarB);
                }
                strArrSplit3 = strArrSplit4[i10 + 2].split("=");
                if (strArrSplit3[0].equals("era-preference")) {
                    String strA2 = androidx.core.content.g.a(strArrSplit3[1], 1, 1);
                    if (!strA2.equals("default")) {
                        String[] strArrSplit7 = strA2.split(",");
                        try {
                            j jVarValueOf = j.valueOf(strArrSplit7[0].substring(5));
                            l0 l0VarI = net.time4j.format.expert.n.i(strArrSplit7[1].substring(7));
                            l0 l0VarI2 = net.time4j.format.expert.n.i(strArrSplit7[2].substring(5));
                            int i13 = a.f113924b[jVarValueOf.ordinal()];
                            if (i13 == 1) {
                                return dVarK.J(g.g(l0VarI, l0VarI2));
                            }
                            if (i13 == 2) {
                                return dVarK.J(g.d(l0VarI, l0VarI2));
                            }
                            if (i13 == 3) {
                                return dVarK.J(g.b(l0VarI, l0VarI2));
                            }
                            throw new IllegalArgumentException("BC/AD not allowed as era preference: " + str);
                        } catch (ParseException unused) {
                            throw new IllegalArgumentException("Invalid date syntax: ".concat(str));
                        }
                    }
                }
                return dVarK;
            case 5:
                if (!r(strArrSplit4, str).equals(l0.x1(1582, 10, 15))) {
                    throw new IllegalArgumentException("Inconsistent cutover date: ".concat(str));
                }
                dVarK = f113905w;
                i10 = 2;
                strArrSplit = strArrSplit4[i10].split("=");
                if (strArrSplit[0].equals("ancient-julian-leap-years")) {
                }
                strArrSplit2 = strArrSplit4[i10 + 1].split("=");
                if (strArrSplit2[0].equals("new-year-strategy")) {
                }
                strArrSplit3 = strArrSplit4[i10 + 2].split("=");
                if (strArrSplit3[0].equals("era-preference")) {
                }
                return dVarK;
            case 6:
                dVarK = G(r(strArrSplit4, str));
                i10 = 2;
                strArrSplit = strArrSplit4[i10].split("=");
                if (strArrSplit[0].equals("ancient-julian-leap-years")) {
                }
                strArrSplit2 = strArrSplit4[i10 + 1].split("=");
                if (strArrSplit2[0].equals("new-year-strategy")) {
                }
                strArrSplit3 = strArrSplit4[i10 + 2].split("=");
                if (strArrSplit3[0].equals("era-preference")) {
                }
                return dVarK;
            default:
                throw new UnsupportedOperationException(bVarValueOf.name());
        }
    }

    private static l0 r(String[] strArr, String str) {
        String[] strArrSplit = strArr[1].split("=");
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException(q2.a("Invalid syntax in variant description: ", str));
        }
        if (strArrSplit[0].equals("cutover")) {
            try {
                return net.time4j.format.expert.n.f113732m.j(strArrSplit[1]);
            } catch (ParseException unused) {
            }
        }
        throw new IllegalArgumentException(q2.a("Invalid cutover definition: ", str));
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Serialization proxy required.");
    }

    private b u() {
        net.time4j.history.a aVar = this.f113910c;
        return aVar != null ? aVar.d() : c.JULIAN;
    }

    private Object writeReplace() {
        return new SPX(this, 3);
    }

    private static boolean z(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public boolean B(h hVar) {
        b bVarK;
        return (hVar == null || A(hVar) || (bVarK = k(hVar)) == null || !bVarK.b(hVar)) ? false : true;
    }

    @d0(alt = "L", format = "M")
    public v<Integer> C() {
        return this.f113918k;
    }

    public d I(net.time4j.history.a aVar) {
        if (aVar != null) {
            return !y() ? this : new d(this.f113908a, this.f113909b, aVar, this.f113911d, this.f113912e);
        }
        throw new NullPointerException("Missing ancient julian leap years.");
    }

    public d J(g gVar) {
        return (gVar.equals(this.f113912e) || !y()) ? this : new d(this.f113908a, this.f113909b, this.f113910c, this.f113911d, gVar);
    }

    public d K(o oVar) {
        if (oVar.equals(o.f113967d)) {
            if (this.f113911d != null) {
                return new d(this.f113908a, this.f113909b, this.f113910c, null, this.f113912e);
            }
        } else if (y()) {
            return new d(this.f113908a, this.f113909b, this.f113910c, oVar, this.f113912e);
        }
        return this;
    }

    public q<Integer> L(p pVar) {
        int i10 = a.f113925c[pVar.ordinal()];
        if (i10 == 1) {
            return this.f113915h;
        }
        if (i10 == 2) {
            return this.f113916i;
        }
        if (i10 == 3) {
            return this.f113917j;
        }
        throw new UnsupportedOperationException(pVar.name());
    }

    @d0(format = "y")
    public v<Integer> M() {
        return this.f113915h;
    }

    h a(h hVar) {
        int iD;
        b bVarK = k(hVar);
        return (bVarK != null && (iD = bVarK.d(hVar)) < hVar.b()) ? h.g(hVar.c(), hVar.e(), hVar.d(), iD) : hVar;
    }

    public q<Integer> b() {
        return this.f113921n;
    }

    public l0 d(h hVar) {
        if (A(hVar)) {
            throw new IllegalArgumentException("Out of supported range: " + hVar);
        }
        b bVarK = k(hVar);
        if (bVarK != null) {
            return l0.C1(bVarK.c(hVar), b0.MODIFIED_JULIAN_DATE);
        }
        throw new IllegalArgumentException("Invalid historic date: " + hVar);
    }

    public h e(l0 l0Var) {
        h hVarG;
        long jLongValue = ((Long) l0Var.v(b0.MODIFIED_JULIAN_DATE)).longValue();
        int size = this.f113909b.size() - 1;
        while (true) {
            if (size < 0) {
                hVarG = null;
                break;
            }
            f fVar = this.f113909b.get(size);
            if (jLongValue >= fVar.f113926a) {
                hVarG = fVar.f113927b.a(jLongValue);
                break;
            }
            size--;
        }
        if (hVarG == null) {
            hVarG = u().a(jLongValue);
        }
        j jVarF = this.f113912e.f(hVarG, l0Var);
        if (jVarF != hVarG.c()) {
            hVarG = h.g(jVarF, jVarF.d(hVarG.c(), hVarG.e()), hVarG.d(), hVarG.b());
        }
        if (!A(hVarG)) {
            return hVarG;
        }
        throw new IllegalArgumentException("Out of supported range: " + hVarG);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f113908a == dVar.f113908a && z(this.f113910c, dVar.f113910c) && z(this.f113911d, dVar.f113911d) && this.f113912e.equals(dVar.f113912e)) {
                return this.f113908a != net.time4j.history.internal.b.SINGLE_CUTOVER_DATE || this.f113909b.get(0).f113926a == dVar.f113909b.get(0).f113926a;
            }
        }
        return false;
    }

    public q<h> f() {
        return this.f113913f;
    }

    @d0(format = "d")
    public q<Integer> g() {
        return this.f113919l;
    }

    @d0(format = "D")
    public q<Integer> h() {
        return this.f113920m;
    }

    public int hashCode() {
        net.time4j.history.internal.b bVar = this.f113908a;
        if (bVar != net.time4j.history.internal.b.SINGLE_CUTOVER_DATE) {
            return bVar.hashCode();
        }
        long j10 = this.f113909b.get(0).f113926a;
        return (int) (j10 ^ (j10 << 32));
    }

    @d0(format = "G")
    public q<j> i() {
        return this.f113914g;
    }

    b k(h hVar) {
        for (int size = this.f113909b.size() - 1; size >= 0; size--) {
            f fVar = this.f113909b.get(size);
            if (hVar.compareTo(fVar.f113928c) >= 0) {
                return fVar.f113927b;
            }
            if (hVar.compareTo(fVar.f113929d) > 0) {
                return null;
            }
        }
        return u();
    }

    public net.time4j.history.a l() {
        net.time4j.history.a aVar = this.f113910c;
        if (aVar != null) {
            return aVar;
        }
        throw new UnsupportedOperationException("No historic julian leap years were defined.");
    }

    public h m(j jVar, int i10) {
        h hVarD = w().d(jVar, i10);
        if (B(hVarD)) {
            j jVarF = this.f113912e.f(hVarD, d(hVarD));
            return jVarF != jVar ? h.g(jVarF, jVarF.d(hVarD.c(), hVarD.e()), hVarD.d(), hVarD.b()) : hVarD;
        }
        throw new IllegalArgumentException("Cannot determine valid New Year: " + jVar + "-" + i10);
    }

    public Set<q<?>> n() {
        return this.f113922o;
    }

    g o() {
        return this.f113912e;
    }

    List<f> p() {
        return this.f113909b;
    }

    public l0 q() {
        long j10 = ((f) androidx.appcompat.view.menu.d.a(this.f113909b, 1)).f113926a;
        if (j10 != Long.MIN_VALUE) {
            return l0.C1(j10, b0.MODIFIED_JULIAN_DATE);
        }
        throw new UnsupportedOperationException("Proleptic history without any gregorian reform date.");
    }

    net.time4j.history.internal.b s() {
        return this.f113908a;
    }

    @Override // net.time4j.engine.q0
    public String t() {
        StringBuilder sbA = androidx.fragment.app.a.a(64, "historic-");
        sbA.append(this.f113908a.name());
        int i10 = a.f113923a[this.f113908a.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            sbA.append(":no-cutover");
        } else {
            if (i10 == 5 || i10 == 6) {
                sbA.append(":cutover=");
                sbA.append(q());
            }
            sbA.append(":ancient-julian-leap-years=");
            net.time4j.history.a aVar = this.f113910c;
            if (aVar != null) {
                int[] iArrE = aVar.e();
                sbA.append('[');
                sbA.append(iArrE[0]);
                for (int i11 = 1; i11 < iArrE.length; i11++) {
                    sbA.append(',');
                    sbA.append(iArrE[i11]);
                }
                sbA.append(']');
            } else {
                sbA.append("[]");
            }
            sbA.append(":new-year-strategy=");
            sbA.append(w());
            sbA.append(":era-preference=");
            sbA.append(this.f113912e);
        }
        return sbA.toString();
    }

    public String toString() {
        return "ChronoHistory[" + t() + "]";
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int v(j jVar, int i10) {
        h hVarD;
        h hVarD2;
        try {
            o oVar = this.f113911d;
            int i11 = 1;
            if (oVar == null) {
                hVarD = h.g(jVar, i10, 1, 1);
                hVarD2 = h.g(jVar, i10, 12, 31);
            } else {
                hVarD = oVar.d(jVar, i10);
                if (jVar != j.BC) {
                    int i12 = i10 + 1;
                    h hVarB = this.f113911d.f(jVar, i12).b(jVar, i12);
                    if (jVar == j.BYZANTINE) {
                        hVarD2 = this.f113911d.d(j.AD, jVar.a(i10));
                        if (hVarD2.compareTo(hVarD) <= 0) {
                            hVarD2 = hVarB;
                        }
                    }
                } else if (i10 == 1) {
                    hVarD2 = this.f113911d.d(j.AD, 1);
                } else {
                    int i13 = i10 - 1;
                    hVarD2 = this.f113911d.f(jVar, i13).b(jVar, i13);
                }
                i11 = 0;
            }
            return (int) (net.time4j.h.DAYS.b(d(hVarD), d(hVarD2)) + ((long) i11));
        } catch (RuntimeException unused) {
            return -1;
        }
    }

    public o w() {
        o oVar = this.f113911d;
        return oVar == null ? o.f113967d : oVar;
    }

    public boolean x() {
        return this.f113910c != null;
    }

    public boolean y() {
        return ((f) androidx.appcompat.view.menu.d.a(this.f113909b, 1)).f113926a > Long.MIN_VALUE;
    }

    private d(net.time4j.history.internal.b bVar, List<f> list, net.time4j.history.a aVar, o oVar, g gVar) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("At least one cutover event must be present in chronological history.");
        }
        if (bVar == null) {
            throw new NullPointerException("Missing historic variant.");
        }
        if (gVar == null) {
            throw new NullPointerException("Missing era preference.");
        }
        this.f113908a = bVar;
        this.f113909b = list;
        this.f113910c = aVar;
        this.f113911d = oVar;
        this.f113912e = gVar;
        i iVar = new i(this);
        this.f113913f = iVar;
        k kVar = new k(this);
        this.f113914g = kVar;
        l lVar = new l('y', 1, 999999999, this, 2);
        this.f113915h = lVar;
        l lVar2 = new l((char) 0, 1, 999999999, this, 6);
        this.f113916i = lVar2;
        l lVar3 = new l((char) 0, 1, 999999999, this, 7);
        this.f113917j = lVar3;
        l lVar4 = new l('M', 1, 12, this, 3);
        this.f113918k = lVar4;
        l lVar5 = new l('d', 1, 31, this, 4);
        this.f113919l = lVar5;
        l lVar6 = new l('D', 1, 365, this, 5);
        this.f113920m = lVar6;
        l lVar7 = new l((char) 0, 1, 10000000, this, 8);
        this.f113921n = lVar7;
        HashSet hashSet = new HashSet();
        hashSet.add(iVar);
        hashSet.add(kVar);
        hashSet.add(lVar);
        hashSet.add(lVar2);
        hashSet.add(lVar3);
        hashSet.add(lVar4);
        hashSet.add(lVar5);
        hashSet.add(lVar6);
        hashSet.add(lVar7);
        this.f113922o = Collections.unmodifiableSet(hashSet);
    }
}