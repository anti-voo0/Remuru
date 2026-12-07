package net.time4j;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;
import net.time4j.engine.n0;
import net.time4j.p;

/* JADX INFO: compiled from: PrettyTime.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final net.time4j.format.i f114208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f114209l = 1000000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ConcurrentMap<Locale, p0> f114210m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final z[] f114211n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final z[] f114212o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Set<z> f114213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f114214q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final /* synthetic */ boolean f114215r = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final net.time4j.format.p f114216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Locale f114217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final net.time4j.base.e<?> f114218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final char f114219d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f114220e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z f114221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f114222g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f114223h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f114224i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f114225j;

    /* JADX INFO: compiled from: PrettyTime.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f114226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f114227b;

        static {
            int[] iArr = new int[j.values().length];
            f114227b = iArr;
            try {
                iArr[j.HOURS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f114227b[j.MINUTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f114227b[j.SECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f114227b[j.MILLIS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f114227b[j.MICROS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f114227b[j.NANOS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[h.values().length];
            f114226a = iArr2;
            try {
                iArr2[h.MILLENNIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f114226a[h.CENTURIES.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f114226a[h.DECADES.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f114226a[h.YEARS.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f114226a[h.QUARTERS.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f114226a[h.MONTHS.ordinal()] = 6;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f114226a[h.WEEKS.ordinal()] = 7;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f114226a[h.DAYS.ordinal()] = 8;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    static {
        net.time4j.format.i iVar = null;
        int i10 = 0;
        for (net.time4j.format.i iVar2 : net.time4j.base.d.c().g(net.time4j.format.i.class)) {
            int length = iVar2.a().length;
            if (length >= i10) {
                iVar = iVar2;
                i10 = length;
            }
        }
        if (iVar == null) {
            iVar = net.time4j.format.i.f113823a;
        }
        f114208k = iVar;
        f114210m = new ConcurrentHashMap();
        h hVar = h.YEARS;
        h hVar2 = h.MONTHS;
        h hVar3 = h.DAYS;
        j jVar = j.HOURS;
        j jVar2 = j.MINUTES;
        j jVar3 = j.SECONDS;
        z[] zVarArr = {hVar, hVar2, h.WEEKS, hVar3, jVar, jVar2, jVar3};
        f114211n = zVarArr;
        f114212o = new z[]{hVar, hVar2, hVar3, jVar, jVar2, jVar3};
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, zVarArr);
        hashSet.add(j.NANOS);
        f114213p = Collections.unmodifiableSet(hashSet);
        f114214q = 63072000L;
    }

    private p0(Locale locale, net.time4j.base.e<?> eVar, char c10, String str, z zVar, boolean z10, boolean z11, String str2, String str3) {
        if (zVar == null) {
            throw new NullPointerException("Missing zero time unit.");
        }
        if (eVar == null) {
            throw new NullPointerException("Missing reference clock.");
        }
        this.f114216a = net.time4j.format.p.h(locale, net.time4j.format.k.CARDINALS);
        this.f114217b = locale;
        this.f114218c = eVar;
        this.f114219d = c10;
        this.f114221f = zVar;
        this.f114220e = str;
        this.f114222g = z10;
        this.f114223h = z11;
        this.f114224i = str2;
        this.f114225j = str3;
    }

    private String B(d0 d0Var, d0 d0Var2, long j10) {
        long j11 = d0Var.j();
        long j12 = f114214q;
        if (j11 >= j12 && d0Var2.j() >= j12) {
            j10 = u0.SECONDS.a(d0Var, d0Var2);
        }
        if (j10 == 0) {
            return a1.s(this.f114217b).e();
        }
        long jAbs = Math.abs(j10);
        return c(j10 < 0 ? j(jAbs, j.SECONDS) : g(jAbs, j.SECONDS), jAbs);
    }

    private String C(d0 d0Var, d0 d0Var2, net.time4j.tz.l lVar, TimeUnit timeUnit, h hVar, net.time4j.format.t<d0> tVar) {
        n0 n0VarH0 = n0.h0(d0Var, lVar.I(d0Var));
        n0 n0VarH02 = n0.h0(d0Var2, lVar.I(d0Var2));
        p pVarA = new p.h(lVar, this.f114222g ? f114212o : f114211n, null).a(n0VarH0, n0VarH02);
        if (pVarA.isEmpty()) {
            return e(timeUnit);
        }
        n0.a aVar = (n0.a) pVarA.f().get(0);
        long jA = aVar.a();
        z zVar = (z) aVar.b();
        if (zVar instanceof j) {
            if (5 - ((j) zVar).ordinal() < timeUnit.ordinal()) {
                return e(timeUnit);
            }
        } else {
            if (hVar != null && Double.compare(zVar.getLength(), hVar.getLength()) > 0) {
                return tVar.i(d0Var2);
            }
            if (zVar.equals(h.DAYS)) {
                String strL = l(n0VarH02.K0(), pVarA.d(), jA);
                if (!strL.isEmpty()) {
                    return strL;
                }
            }
        }
        return c(pVarA.d() ? zVar.o() ? i(jA, (h) zVar) : j(jA, (j) zVar) : zVar.o() ? f(jA, (h) zVar) : g(jA, (j) zVar), jA);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private static void G(long[] jArr, h hVar, long j10, boolean z10) {
        char c10 = 1;
        switch (a.f114226a[hVar.ordinal()]) {
            case 1:
                j10 = net.time4j.base.c.i(j10, 1000L);
                c10 = 0;
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            case 2:
                j10 = net.time4j.base.c.i(j10, 100L);
                c10 = 0;
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            case 3:
                j10 = net.time4j.base.c.i(j10, 10L);
                c10 = 0;
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            case 4:
                c10 = 0;
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            case 5:
                j10 = net.time4j.base.c.i(j10, 3L);
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            case 6:
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            case 7:
                if (!z10) {
                    c10 = 2;
                    jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                    return;
                } else {
                    j10 = net.time4j.base.c.i(j10, 7L);
                    c10 = 3;
                    jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                    return;
                }
            case 8:
                c10 = 3;
                jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
                return;
            default:
                throw new UnsupportedOperationException(hVar.name());
        }
    }

    private static void H(long[] jArr, j jVar, long j10) {
        char c10 = 7;
        switch (a.f114227b[jVar.ordinal()]) {
            case 1:
                c10 = 4;
                break;
            case 2:
                c10 = 5;
                break;
            case 3:
                c10 = 6;
                break;
            case 4:
                j10 = net.time4j.base.c.i(j10, 1000000L);
                break;
            case 5:
                j10 = net.time4j.base.c.i(j10, 1000L);
                break;
            case 6:
                break;
            default:
                throw new UnsupportedOperationException(jVar.name());
        }
        jArr[c10] = net.time4j.base.c.f(j10, jArr[c10]);
    }

    private static void I(long[] jArr, p<?> pVar, net.time4j.base.e<?> eVar, boolean z10) {
        int size = pVar.f().size();
        for (int i10 = 0; i10 < size; i10++) {
            n0.a aVar = (n0.a) pVar.f().get(i10);
            z zVar = (z) aVar.b();
            long jA = aVar.a();
            if (zVar instanceof h) {
                G(jArr, (h) h.class.cast(zVar), jA, z10);
            } else if (zVar instanceof j) {
                H(jArr, (j) j.class.cast(zVar), jA);
            } else if (zVar instanceof k0) {
                G(jArr, ((k0) k0.class.cast(zVar)).c(), jA, z10);
            } else if (zVar.equals(f1.f113519a)) {
                jArr[0] = net.time4j.base.c.f(jA, jArr[0]);
            } else {
                n0 n0VarO1 = d0.B0(eVar.a()).o1(net.time4j.tz.p.f114398k);
                I(jArr, (p) ((net.time4j.engine.b) p.O(z10 ? f114212o : f114211n)).a(n0VarO1, (n0) n0VarO1.S(jA, zVar)), eVar, z10);
            }
        }
    }

    private String a(long j10) {
        String strValueOf = String.valueOf(Math.abs(j10));
        char c10 = this.f114219d;
        StringBuilder sb2 = new StringBuilder();
        if (j10 < 0) {
            sb2.append(this.f114220e);
        }
        int length = strValueOf.length();
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = strValueOf.charAt(i10);
            if (c10 != '0') {
                cCharAt = (char) ((cCharAt + c10) - 48);
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    private String b(long j10, z zVar, boolean z10, net.time4j.format.x xVar) {
        long jK = z10 ? net.time4j.base.c.k(j10) : j10;
        if (!f114213p.contains(zVar)) {
            throw new UnsupportedOperationException("Unknown unit: " + zVar);
        }
        if (zVar.o()) {
            return n(jK, (h) h.class.cast(zVar), xVar);
        }
        j jVar = (j) j.class.cast(zVar);
        if (jVar == j.NANOS) {
            if (j10 % 1000000 == 0) {
                jVar = j.MILLIS;
                jK /= 1000000;
            } else if (j10 % 1000 == 0) {
                jVar = j.MICROS;
                jK /= 1000;
            }
        }
        return o(jK, jVar, xVar);
    }

    private String c(String str, long j10) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 < length - 2 && str.charAt(i10) == '{' && str.charAt(i10 + 1) == '0' && str.charAt(i10 + 2) == '}') {
                StringBuilder sb2 = new StringBuilder(str);
                sb2.replace(i10, i10 + 3, a(j10));
                return sb2.toString();
            }
        }
        return j10 < 0 ? android.support.v4.media.c.a(new StringBuilder(), this.f114220e, str) : str;
    }

    private net.time4j.format.n d(long j10) {
        return this.f114216a.e(Math.abs(j10));
    }

    private String e(TimeUnit timeUnit) {
        a1 a1VarS = a1.s(this.f114217b);
        if (timeUnit.equals(TimeUnit.DAYS)) {
            String strI = a1VarS.i();
            if (!strI.isEmpty()) {
                return strI;
            }
        }
        return a1VarS.e();
    }

    private String f(long j10, h hVar) {
        return a1.s(this.f114217b).g(d(j10), this.f114223h, hVar);
    }

    private String g(long j10, j jVar) {
        return a1.s(this.f114217b).g(d(j10), this.f114223h, jVar);
    }

    private String i(long j10, h hVar) {
        return a1.s(this.f114217b).h(d(j10), this.f114223h, hVar);
    }

    private String j(long j10, j jVar) {
        return a1.s(this.f114217b).h(d(j10), this.f114223h, jVar);
    }

    private String l(l0 l0Var, boolean z10, long j10) {
        if (j10 < 1 || j10 > 7) {
            return "";
        }
        a1 a1VarS = a1.s(this.f114217b);
        if (j10 == 1) {
            return z10 ? a1VarS.k() : a1VarS.j();
        }
        g1 g1VarI1 = l0Var.i1();
        return z10 ? a1VarS.l(g1VarI1) : a1VarS.m(g1VarI1);
    }

    public static p0 m(Locale locale) {
        ConcurrentMap<Locale, p0> concurrentMap = f114210m;
        p0 p0Var = concurrentMap.get(locale);
        if (p0Var != null) {
            return p0Var;
        }
        w0 w0Var = w0.f114459g;
        net.time4j.format.i iVar = f114208k;
        p0 p0Var2 = new p0(locale, w0Var, iVar.d(locale), iVar.c(locale), j.SECONDS, false, false, null, null);
        p0 p0VarPutIfAbsent = concurrentMap.putIfAbsent(locale, p0Var2);
        return p0VarPutIfAbsent != null ? p0VarPutIfAbsent : p0Var2;
    }

    public String A(net.time4j.base.f fVar, net.time4j.tz.l lVar, TimeUnit timeUnit, h hVar, net.time4j.format.t<d0> tVar) {
        if (hVar == null) {
            throw new NullPointerException("Missing max relative unit.");
        }
        d0 d0VarB0 = d0.B0(this.f114218c.a());
        d0 d0VarB02 = d0.B0(fVar);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        long jU = d0VarB0.U(d0VarB02, timeUnit2);
        return (timeUnit.compareTo(timeUnit2) > 0 || Math.abs(jU) >= 60) ? C(d0VarB0, d0VarB02, lVar, timeUnit, hVar, tVar) : B(d0VarB0, d0VarB02, jU);
    }

    public String D() {
        return a1.s(this.f114217b).i();
    }

    public String E() {
        return a1.s(this.f114217b).j();
    }

    public String F() {
        return a1.s(this.f114217b).k();
    }

    public p0 J(String str) {
        return str.equals(this.f114224i) ? this : new p0(this.f114217b, this.f114218c, this.f114219d, this.f114220e, this.f114221f, this.f114222g, this.f114223h, str, this.f114225j);
    }

    public p0 K(h hVar) {
        return this.f114221f.equals(hVar) ? this : new p0(this.f114217b, this.f114218c, this.f114219d, this.f114220e, hVar, this.f114222g, this.f114223h, this.f114224i, this.f114225j);
    }

    public p0 L(j jVar) {
        return this.f114221f.equals(jVar) ? this : new p0(this.f114217b, this.f114218c, this.f114219d, this.f114220e, jVar, this.f114222g, this.f114223h, this.f114224i, this.f114225j);
    }

    public p0 M(String str) {
        return str.equals(this.f114225j) ? this : new p0(this.f114217b, this.f114218c, this.f114219d, this.f114220e, this.f114221f, this.f114222g, this.f114223h, this.f114224i, str);
    }

    public p0 N(String str) {
        return str.equals(this.f114220e) ? this : new p0(this.f114217b, this.f114218c, this.f114219d, str, this.f114221f, this.f114222g, this.f114223h, this.f114224i, this.f114225j);
    }

    public p0 O(net.time4j.base.e<?> eVar) {
        return new p0(this.f114217b, eVar, this.f114219d, this.f114220e, this.f114221f, this.f114222g, this.f114223h, this.f114224i, this.f114225j);
    }

    public p0 P() {
        return this.f114223h ? this : new p0(this.f114217b, this.f114218c, this.f114219d, this.f114220e, this.f114221f, this.f114222g, true, this.f114224i, this.f114225j);
    }

    public p0 Q() {
        return this.f114222g ? this : new p0(this.f114217b, this.f114218c, this.f114219d, this.f114220e, this.f114221f, true, this.f114223h, this.f114224i, this.f114225j);
    }

    public p0 R(char c10) {
        return this.f114219d == c10 ? this : new p0(this.f114217b, this.f114218c, c10, this.f114220e, this.f114221f, this.f114222g, this.f114223h, this.f114224i, this.f114225j);
    }

    public p0 S(net.time4j.format.j jVar) {
        if (jVar.l()) {
            return R(jVar.j().charAt(0));
        }
        throw new IllegalArgumentException("Number system is not decimal: " + jVar);
    }

    public Locale h() {
        return this.f114217b;
    }

    public net.time4j.base.e<?> k() {
        return this.f114218c;
    }

    public String n(long j10, h hVar, net.time4j.format.x xVar) {
        h hVar2;
        a1 a1VarS = a1.s(this.f114217b);
        switch (a.f114226a[hVar.ordinal()]) {
            case 1:
                j10 = net.time4j.base.c.i(j10, 1000L);
                hVar2 = h.YEARS;
                break;
            case 2:
                j10 = net.time4j.base.c.i(j10, 100L);
                hVar2 = h.YEARS;
                break;
            case 3:
                j10 = net.time4j.base.c.i(j10, 10L);
                hVar2 = h.YEARS;
                break;
            case 4:
                hVar2 = h.YEARS;
                break;
            case 5:
                j10 = net.time4j.base.c.i(j10, 3L);
                hVar2 = h.MONTHS;
                break;
            case 6:
                hVar2 = h.MONTHS;
                break;
            case 7:
                if (!this.f114222g) {
                    hVar2 = h.WEEKS;
                } else {
                    j10 = net.time4j.base.c.i(j10, 7L);
                    hVar2 = h.DAYS;
                }
                break;
            case 8:
                hVar2 = h.DAYS;
                break;
            default:
                throw new UnsupportedOperationException(hVar.name());
        }
        return c(a1VarS.f(xVar, d(j10), hVar2), j10);
    }

    public String o(long j10, j jVar, net.time4j.format.x xVar) {
        return c(a1.s(this.f114217b).f(xVar, d(j10), jVar), j10);
    }

    public String p(p<?> pVar) {
        return r(pVar, this.f114223h ? net.time4j.format.x.ABBREVIATED : net.time4j.format.x.WIDE, false, Integer.MAX_VALUE);
    }

    public String q(p<?> pVar, net.time4j.format.x xVar) {
        return r(pVar, xVar, false, Integer.MAX_VALUE);
    }

    public String r(p<?> pVar, net.time4j.format.x xVar, boolean z10, int i10) {
        String strD;
        if (i10 < 1) {
            throw new IllegalArgumentException(android.support.v4.media.a.a("Max length is invalid: ", i10));
        }
        if (pVar.isEmpty()) {
            return this.f114221f.o() ? n(0L, (h) h.class.cast(this.f114221f), xVar) : o(0L, (j) j.class.cast(this.f114221f), xVar);
        }
        boolean zD = pVar.d();
        long[] jArr = new long[8];
        I(jArr, pVar, this.f114218c, this.f114222g);
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i11 < 8) {
            if (i12 < i10 && ((!this.f114222g || i11 != 2) && ((z10 && i12 > 0) || jArr[i11] > 0))) {
                arrayList.add(b(jArr[i11], i11 == 7 ? j.NANOS : f114211n[i11], zD, xVar));
                i12++;
            }
            i11++;
        }
        if (i12 == 1) {
            return arrayList.get(0).toString();
        }
        String str = this.f114224i;
        if (str != null) {
            String str2 = this.f114225j;
            if (str2 != null) {
                str = str2;
            }
            StringBuilder sb2 = new StringBuilder("{0}");
            int i13 = i12 - 1;
            for (int i14 = 1; i14 < i13; i14++) {
                sb2.append(this.f114224i);
                sb2.append('{');
                sb2.append(i14);
                sb2.append('}');
            }
            sb2.append(str);
            sb2.append('{');
            sb2.append(i13);
            sb2.append('}');
            strD = sb2.toString();
        } else {
            strD = a1.s(this.f114217b).d(xVar, i12);
        }
        return MessageFormat.format(strD, arrayList.toArray(new Object[i12]));
    }

    public String s(g1 g1Var) {
        return a1.s(this.f114217b).l(g1Var);
    }

    public String t(g1 g1Var) {
        return a1.s(this.f114217b).m(g1Var);
    }

    public String u(net.time4j.base.f fVar, String str) {
        return w(fVar, net.time4j.tz.l.Z(str), TimeUnit.SECONDS);
    }

    public String v(net.time4j.base.f fVar, net.time4j.tz.k kVar) {
        return w(fVar, net.time4j.tz.l.c0(kVar), TimeUnit.SECONDS);
    }

    public String w(net.time4j.base.f fVar, net.time4j.tz.l lVar, TimeUnit timeUnit) {
        d0 d0VarB0 = d0.B0(this.f114218c.a());
        d0 d0VarB02 = d0.B0(fVar);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        if (timeUnit.compareTo(timeUnit2) <= 0) {
            long jU = d0VarB0.U(d0VarB02, timeUnit2);
            if (Math.abs(jU) < 60) {
                return B(d0VarB0, d0VarB02, jU);
            }
        }
        return C(d0VarB0, d0VarB02, lVar, timeUnit, null, null);
    }

    public String x(net.time4j.base.f fVar) {
        return w(fVar, net.time4j.tz.l.e0(), TimeUnit.SECONDS);
    }

    public String y(l0 l0Var, net.time4j.tz.k kVar, h hVar, net.time4j.format.t<l0> tVar) {
        if (hVar == null) {
            throw new NullPointerException("Missing max relative unit.");
        }
        l0 l0VarK0 = d0.B0(this.f114218c.a()).o1(kVar).K0();
        p pVar = this.f114222g ? (p) p.R().a(l0VarK0, l0Var) : (p) new p.g(new h[]{h.YEARS, h.MONTHS, h.WEEKS, h.DAYS}, (p.a) null).a(l0VarK0, l0Var);
        if (pVar.isEmpty()) {
            return e(TimeUnit.DAYS);
        }
        n0.a aVar = (n0.a) pVar.f().get(0);
        long jA = aVar.a();
        h hVar2 = (h) aVar.b();
        if (Double.compare(hVar2.getLength(), hVar.getLength()) > 0) {
            return tVar.i(l0Var);
        }
        if (hVar2.equals(h.DAYS)) {
            String strL = l(l0Var, pVar.d(), jA);
            if (!strL.isEmpty()) {
                return strL;
            }
        }
        return c(pVar.d() ? i(jA, hVar2) : f(jA, hVar2), jA);
    }

    public String z(net.time4j.base.f fVar, net.time4j.tz.l lVar, TimeUnit timeUnit, long j10, net.time4j.format.t<d0> tVar) {
        d0 d0VarB0 = d0.B0(this.f114218c.a());
        d0 d0VarB02 = d0.B0(fVar);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        long jU = d0VarB0.U(d0VarB02, timeUnit2);
        return Math.abs(jU) > j10 ? tVar.i(d0VarB02) : (timeUnit.compareTo(timeUnit2) > 0 || Math.abs(jU) >= 60) ? C(d0VarB0, d0VarB02, lVar, timeUnit, null, null) : B(d0VarB0, d0VarB02, jU);
    }
}