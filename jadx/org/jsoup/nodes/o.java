package org.jsoup.nodes;

import androidx.camera.camera2.internal.q2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jsoup.nodes.f;
import org.jsoup.parser.m0;
import org.jsoup.select.Selector;
import org.jsoup.select.k;
import org.jsoup.select.m;

/* JADX INFO: compiled from: Element.java */
/* JADX INFO: loaded from: classes7.dex */
public class o extends v implements Iterable<o> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    org.jsoup.parser.t f116942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    a f116943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    org.jsoup.nodes.b f116944h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f116940m = "jsoup.childEls";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f116941n = "jsoup.childElsMod";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final List<o> f116936i = Collections.EMPTY_LIST;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final a f116937j = new a(0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Pattern f116938k = Pattern.compile("\\s+");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f116939l = org.jsoup.nodes.b.X("baseUri");

    /* JADX INFO: compiled from: Element.java */
    static final class a extends ArrayList<v> {
        public a(int i10) {
            super(i10);
        }

        int b() {
            return ((ArrayList) this).modCount;
        }
    }

    /* JADX INFO: compiled from: Element.java */
    private static class b implements org.jsoup.select.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final StringBuilder f116945a;

        public b(StringBuilder sb2) {
            this.f116945a = sb2;
        }

        @Override // org.jsoup.select.o
        public void a(v vVar, int i10) {
            if (vVar instanceof o) {
                o oVar = (o) vVar;
                v vVarQ0 = vVar.q0();
                if (oVar.f116942f.i()) {
                    return;
                }
                if (((vVarQ0 instanceof b0) || ((vVarQ0 instanceof o) && ((o) vVarQ0).f116942f.i())) && !b0.p1(this.f116945a)) {
                    this.f116945a.append(' ');
                }
            }
        }

        @Override // org.jsoup.select.o
        public void c(v vVar, int i10) {
            if (vVar instanceof b0) {
                o.s1(this.f116945a, (b0) vVar);
            } else if (vVar instanceof o) {
                o oVar = (o) vVar;
                if (this.f116945a.length() > 0) {
                    if ((oVar.a3() || oVar.o0("br")) && !b0.p1(this.f116945a)) {
                        this.f116945a.append(' ');
                    }
                }
            }
        }
    }

    public o(String str, String str2) {
        this(org.jsoup.parser.t.y(str, str2, org.jsoup.parser.q.f117133d), null, null);
    }

    private List<o> B1() {
        List<o> list;
        Integer num;
        Map<String, Object> mapP0 = n().p0();
        WeakReference weakReference = (WeakReference) mapP0.get("jsoup.childEls");
        if (weakReference == null || (list = (List) weakReference.get()) == null || (num = (Integer) mapP0.get("jsoup.childElsMod")) == null || num.intValue() != this.f116943g.b()) {
            return null;
        }
        return list;
    }

    private String R1() {
        String strReplace = m0.v(X3()).replace("\\:", "|");
        StringBuilder sbE = org.jsoup.internal.w.e();
        sbE.append(strReplace);
        String str = (String) I1().stream().map(new n()).collect(org.jsoup.internal.w.t("."));
        if (!str.isEmpty()) {
            sbE.append('.');
            sbE.append(str);
        }
        o oVar = this.f116970a;
        if (oVar == null || (oVar instanceof f)) {
            return org.jsoup.internal.w.x(sbE);
        }
        sbE.insert(0, " > ");
        if (this.f116970a.z3(sbE.toString()).size() > 1) {
            sbE.append(String.format(":nth-child(%d)", Integer.valueOf(b2() + 1)));
        }
        return org.jsoup.internal.w.x(sbE);
    }

    private static <E extends o> int S2(o oVar, List<E> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) == oVar) {
                return i10;
            }
        }
        return 0;
    }

    private void U3(List<o> list) {
        Map<String, Object> mapP0 = n().p0();
        mapP0.put("jsoup.childEls", new WeakReference(list));
        mapP0.put("jsoup.childElsMod", Integer.valueOf(this.f116943g.b()));
    }

    public static /* synthetic */ m.a e1(AtomicBoolean atomicBoolean, v vVar, int i10) {
        if (!(vVar instanceof b0) || ((b0) vVar).o1()) {
            return m.a.CONTINUE;
        }
        atomicBoolean.set(true);
        return m.a.STOP;
    }

    private org.jsoup.select.h e3(boolean z10) {
        org.jsoup.select.h hVar = new org.jsoup.select.h();
        if (this.f116970a == null) {
            return hVar;
        }
        hVar.add(this);
        return z10 ? hVar.u0() : hVar.C0();
    }

    public static /* synthetic */ String f1(v vVar) {
        return vVar instanceof b0 ? ((b0) vVar).n1() : vVar.o0("br") ? "\n" : "";
    }

    private String f4(f fVar) {
        String strQ2 = Q2();
        if (strQ2.isEmpty()) {
            return "";
        }
        String str = "#" + m0.v(strQ2);
        if (fVar != null) {
            org.jsoup.select.h hVarZ3 = fVar.z3(str);
            if (hVarZ3.size() != 1 || hVarZ3.get(0) != this) {
                return "";
            }
        }
        return str;
    }

    private void g3(StringBuilder sb2) {
        for (int i10 = 0; i10 < x(); i10++) {
            v vVar = this.f116943g.get(i10);
            if (vVar instanceof b0) {
                s1(sb2, (b0) vVar);
            } else if (vVar.o0("br") && !b0.p1(sb2)) {
                sb2.append(" ");
            }
        }
    }

    private <T> List<T> h2(final Class<T> cls) {
        Stream<v> stream = this.f116943g.stream();
        Objects.requireNonNull(cls);
        return (List) stream.filter(new Predicate() { // from class: org.jsoup.nodes.h
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return cls.isInstance((v) obj);
            }
        }).map(new Function() { // from class: org.jsoup.nodes.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return cls.cast((v) obj);
            }
        }).collect(Collectors.collectingAndThen(Collectors.toList(), new j()));
    }

    public static /* synthetic */ void i1(StringBuilder sb2, v vVar, int i10) {
        if (vVar instanceof e) {
            sb2.append(((e) vVar).m1());
        } else if (vVar instanceof d) {
            sb2.append(((d) vVar).n1());
        } else if (vVar instanceof c) {
            sb2.append(((c) vVar).n1());
        }
    }

    private static String k4(Stream<v> stream) {
        return (String) stream.map(new l()).collect(org.jsoup.internal.w.t(""));
    }

    static boolean r3(v vVar) {
        if (vVar instanceof o) {
            o oVar = (o) vVar;
            int i10 = 0;
            while (!oVar.f116942f.t()) {
                oVar = oVar.f116970a;
                i10++;
                if (i10 >= 6 || oVar == null) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s1(StringBuilder sb2, b0 b0Var) {
        String strN1 = b0Var.n1();
        if (r3(b0Var.f116970a) || (b0Var instanceof c)) {
            sb2.append(strN1);
        } else {
            org.jsoup.internal.w.d(sb2, strN1, b0.p1(sb2));
        }
    }

    private String x3(f.a.EnumC1285a enumC1285a) {
        f.a.EnumC1285a enumC1285a2 = f.a.EnumC1285a.xml;
        return enumC1285a == enumC1285a2 ? org.jsoup.nodes.a.d(X3(), enumC1285a2) : X3();
    }

    private static String y3(o oVar, String str) {
        while (oVar != null) {
            org.jsoup.nodes.b bVar = oVar.f116944h;
            if (bVar != null && bVar.M(str)) {
                return oVar.f116944h.x(str);
            }
            oVar = oVar.f116970a;
        }
        return "";
    }

    @Override // org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        String strX3 = x3(aVar.o());
        hVar.a('<').b(strX3);
        org.jsoup.nodes.b bVar = this.f116944h;
        if (bVar != null) {
            bVar.S(hVar, aVar);
        }
        if (!this.f116943g.isEmpty()) {
            hVar.a('>');
            return;
        }
        boolean z10 = aVar.o() == f.a.EnumC1285a.xml || !this.f116942f.p().equals("http://www.w3.org/1999/xhtml");
        if (z10 && (this.f116942f.e(org.jsoup.parser.t.f117166j) || (this.f116942f.j() && (this.f116942f.g() || this.f116942f.l())))) {
            hVar.b(" />");
        } else if (z10 || !this.f116942f.g()) {
            hVar.b("></").b(strX3).a('>');
        } else {
            hVar.a('>');
        }
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public o t(v vVar) {
        super.t(vVar);
        return this;
    }

    public org.jsoup.select.h A2(int i10) {
        return org.jsoup.select.c.a(new k.s(i10), this);
    }

    public org.jsoup.select.h A3(org.jsoup.select.k kVar) {
        return Selector.f(kVar, this);
    }

    @Override // org.jsoup.nodes.v
    void B0(org.jsoup.internal.h hVar, f.a aVar) {
        if (this.f116943g.isEmpty()) {
            return;
        }
        hVar.b("</").b(x3(aVar.o())).a('>');
    }

    public org.jsoup.select.h B2(int i10) {
        return org.jsoup.select.c.a(new k.u(i10), this);
    }

    public o B3(String str) {
        return Selector.h(str, this);
    }

    public o C1(int i10) {
        return D1().get(i10);
    }

    public org.jsoup.select.h C2(int i10) {
        return org.jsoup.select.c.a(new k.v(i10), this);
    }

    public o C3(org.jsoup.select.k kVar) {
        return org.jsoup.select.c.c(kVar, this);
    }

    @Override // org.jsoup.nodes.v
    public v D0() {
        return this.f116970a;
    }

    List<o> D1() {
        if (x() == 0) {
            return f116936i;
        }
        List<o> listB1 = B1();
        if (listB1 != null) {
            return listB1;
        }
        List<o> listH2 = h2(o.class);
        U3(listH2);
        return listH2;
    }

    public org.jsoup.select.h D2(String str) {
        org.jsoup.helper.k.n(str);
        return org.jsoup.select.c.a(new k.n0(org.jsoup.internal.g.b(str)), this);
    }

    public org.jsoup.select.h E1() {
        return new org.jsoup.select.h((Collection) D1());
    }

    public org.jsoup.select.h E2(String str) {
        return org.jsoup.select.c.a(new k.m(str), this);
    }

    public <T extends v> T E3(String str, Class<T> cls) {
        return (T) F3(org.jsoup.select.t.C(str), cls);
    }

    public org.jsoup.select.h F2(String str) {
        return org.jsoup.select.c.a(new k.n(str), this);
    }

    public <T extends v> T F3(org.jsoup.select.k kVar, Class<T> cls) {
        return (T) org.jsoup.select.c.d(kVar, this, cls);
    }

    public int G1() {
        return D1().size();
    }

    public org.jsoup.select.h G2(String str) {
        try {
            return H2(Pattern.compile(str));
        } catch (PatternSyntaxException e10) {
            throw new IllegalArgumentException(q2.a("Pattern syntax error: ", str), e10);
        }
    }

    public org.jsoup.select.q<v> G3(String str) {
        return H3(str, v.class);
    }

    public String H1() {
        return l("class").trim();
    }

    public org.jsoup.select.h H2(Pattern pattern) {
        return org.jsoup.select.c.a(new k.k0(pattern), this);
    }

    public <T extends v> org.jsoup.select.q<T> H3(String str, Class<T> cls) {
        org.jsoup.helper.k.n(str);
        return J3(org.jsoup.select.t.C(str), cls);
    }

    public Set<String> I1() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(f116938k.split(H1())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    public org.jsoup.select.h I2(String str) {
        try {
            return J2(Pattern.compile(str));
        } catch (PatternSyntaxException e10) {
            throw new IllegalArgumentException(q2.a("Pattern syntax error: ", str), e10);
        }
    }

    public org.jsoup.select.q<v> I3(org.jsoup.select.k kVar) {
        return J3(kVar, v.class);
    }

    public org.jsoup.select.h J2(Pattern pattern) {
        return org.jsoup.select.c.a(new k.j0(pattern), this);
    }

    public <T extends v> org.jsoup.select.q<T> J3(org.jsoup.select.k kVar, Class<T> cls) {
        org.jsoup.helper.k.q(kVar);
        return org.jsoup.select.c.b(kVar, this, cls);
    }

    protected boolean K2() {
        return this.f116943g != f116937j;
    }

    public o L1(Set<String> set) {
        org.jsoup.helper.k.q(set);
        if (set.isEmpty()) {
            n().j0("class");
            return this;
        }
        n().c0("class", org.jsoup.internal.w.q(set, " "));
        return this;
    }

    public boolean L2(String str) {
        String str2;
        org.jsoup.nodes.b bVar = this.f116944h;
        if (bVar != null) {
            String strB = bVar.B("class");
            int length = strB.length();
            int length2 = str.length();
            if (length != 0 && length >= length2) {
                if (length == length2) {
                    return str.equalsIgnoreCase(strB);
                }
                int i10 = 0;
                boolean z10 = false;
                int i11 = 0;
                while (i10 < length) {
                    if (!Character.isWhitespace(strB.charAt(i10))) {
                        str2 = str;
                        if (!z10) {
                            i11 = i10;
                            z10 = true;
                        }
                    } else if (z10) {
                        if (i10 - i11 == length2) {
                            str2 = str;
                            if (strB.regionMatches(true, i11, str2, 0, length2)) {
                                return true;
                            }
                        } else {
                            str2 = str;
                        }
                        z10 = false;
                    } else {
                        str2 = str;
                    }
                    i10++;
                    str = str2;
                }
                String str3 = str;
                if (z10 && length - i11 == length2) {
                    return strB.regionMatches(true, i11, str3, 0, length2);
                }
            }
        }
        return false;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: M1, reason: merged with bridge method [inline-methods] */
    public o J() {
        if (this.f116944h != null) {
            super.J();
            if (this.f116944h.size() == 0) {
                this.f116944h = null;
            }
        }
        return this;
    }

    public boolean M2() {
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        U(new org.jsoup.select.m() { // from class: org.jsoup.nodes.m
            @Override // org.jsoup.select.m
            public final m.a c(v vVar, int i10) {
                return o.e1(atomicBoolean, vVar, i10);
            }
        });
        return atomicBoolean.get();
    }

    public Stream<o> M3(String str) {
        return Selector.i(str, this);
    }

    @Override // org.jsoup.nodes.v
    public o clone() {
        return (o) super.N1();
    }

    public String N2() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        j0(sbE);
        String strX = org.jsoup.internal.w.x(sbE);
        return x.a(this).n() ? strX.trim() : strX;
    }

    public o O1(String str) {
        return P1(org.jsoup.select.t.C(str));
    }

    public o O2(String str) {
        S();
        n1(str);
        return this;
    }

    public Stream<o> O3(org.jsoup.select.k kVar) {
        return Selector.j(kVar, this);
    }

    public o P1(org.jsoup.select.k kVar) {
        org.jsoup.helper.k.q(kVar);
        o oVarS0 = S0();
        o oVar = this;
        while (!kVar.f(oVarS0, oVar)) {
            oVar = oVar.f116970a;
            if (oVar == null) {
                return null;
            }
        }
        return oVar;
    }

    @Override // org.jsoup.nodes.v
    protected void Q(String str) {
        n().c0(f116939l, str);
    }

    public String Q1() {
        f fVarC0 = C0();
        String strF4 = f4(fVarC0);
        if (!strF4.isEmpty()) {
            return strF4;
        }
        StringBuilder sbE = org.jsoup.internal.w.e();
        o oVar = this;
        while (true) {
            if (oVar == null || (oVar instanceof f)) {
                break;
            }
            String strF42 = oVar.f4(fVarC0);
            if (!strF42.isEmpty()) {
                sbE.insert(0, strF42);
                break;
            }
            sbE.insert(0, oVar.R1());
            oVar = oVar.f116970a;
        }
        return org.jsoup.internal.w.x(sbE);
    }

    public String Q2() {
        org.jsoup.nodes.b bVar = this.f116944h;
        return bVar != null ? bVar.B("id") : "";
    }

    public <T extends v> List<T> Q3(String str, Class<T> cls) {
        return x.c(str, this, cls);
    }

    public o R2(String str) {
        org.jsoup.helper.k.q(str);
        m("id", str);
        return this;
    }

    public org.jsoup.select.h R3(String str) {
        return new org.jsoup.select.h((Collection) x.c(str, this, o.class));
    }

    public String S1() {
        final StringBuilder sbE = org.jsoup.internal.w.e();
        b1(new org.jsoup.select.o() { // from class: org.jsoup.nodes.k
            @Override // org.jsoup.select.o
            public final void c(v vVar, int i10) {
                o.i1(sbE, vVar, i10);
            }
        });
        return org.jsoup.internal.w.x(sbE);
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: S3 */
    public o X0() {
        String strQ = q();
        if (strQ.isEmpty()) {
            strQ = null;
        }
        org.jsoup.parser.t tVar = this.f116942f;
        org.jsoup.nodes.b bVar = this.f116944h;
        return new o(tVar, strQ, bVar != null ? bVar.clone() : null);
    }

    @Override // org.jsoup.nodes.v
    protected List<v> T() {
        if (this.f116943g == f116937j) {
            this.f116943g = new a(4);
        }
        return this.f116943g;
    }

    public o T2(int i10, Collection<? extends v> collection) {
        org.jsoup.helper.k.r(collection, "Children collection to be inserted must not be null.");
        int iX = x();
        if (i10 < 0) {
            i10 += iX + 1;
        }
        org.jsoup.helper.k.k(i10 >= 0 && i10 <= iX, "Insert position out of bounds.");
        c(i10, (v[]) new ArrayList(collection).toArray(new v[0]));
        return this;
    }

    public org.jsoup.select.h T3() {
        o oVar = this.f116970a;
        if (oVar == null) {
            return new org.jsoup.select.h(0);
        }
        List<o> listD1 = oVar.D1();
        org.jsoup.select.h hVar = new org.jsoup.select.h(listD1.size() - 1);
        for (o oVar2 : listD1) {
            if (oVar2 != this) {
                hVar.add(oVar2);
            }
        }
        return hVar;
    }

    public o U2(int i10, v... vVarArr) {
        org.jsoup.helper.k.r(vVarArr, "Children collection to be inserted must not be null.");
        int iX = x();
        if (i10 < 0) {
            i10 += iX + 1;
        }
        org.jsoup.helper.k.k(i10 >= 0 && i10 <= iX, "Insert position out of bounds.");
        c(i10, vVarArr);
        return this;
    }

    public List<e> V1() {
        return h2(e.class);
    }

    public o V3(org.jsoup.parser.t tVar) {
        org.jsoup.helper.k.q(tVar);
        this.f116942f = tVar;
        return this;
    }

    public Map<String, String> W1() {
        return n().t();
    }

    public boolean W2(String str) {
        return X2(org.jsoup.select.t.C(str));
    }

    public org.jsoup.parser.t W3() {
        return this.f116942f;
    }

    public boolean X2(org.jsoup.select.k kVar) {
        return kVar.f(S0(), this);
    }

    public String X3() {
        return this.f116942f.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: Y1, reason: merged with bridge method [inline-methods] */
    public o O(v vVar) {
        o oVar = (o) super.O(vVar);
        a aVar = new a(this.f116943g.size());
        oVar.f116943g = aVar;
        aVar.addAll(this.f116943g);
        org.jsoup.nodes.b bVar = this.f116944h;
        if (bVar != null) {
            org.jsoup.nodes.b bVarQ = bVar.clone();
            oVar.f116944h = bVarQ;
            bVarQ.q0("jsoup.childEls", null);
        }
        return oVar;
    }

    public o Y3(String str) {
        return Z3(str, this.f116942f.p());
    }

    public boolean Z1(String str, String str2) {
        return this.f116942f.r().equals(str) && this.f116942f.p().equals(str2);
    }

    public o Z3(String str, String str2) {
        org.jsoup.helper.k.p(str, "tagName");
        org.jsoup.helper.k.p(str2, "namespace");
        org.jsoup.parser.r rVarB = x.b(this);
        this.f116942f = rVarB.w().x(str, str2, rVarB.t());
        return this;
    }

    public boolean a3() {
        return this.f116942f.f();
    }

    public String a4() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        org.jsoup.select.n.c(new b(sbE), this);
        return org.jsoup.internal.w.x(sbE).trim();
    }

    public int b2() {
        o oVar = this.f116970a;
        if (oVar == null) {
            return 0;
        }
        return S2(this, oVar.D1());
    }

    public o b3() {
        for (v vVarM0 = m0(); vVarM0 != null; vVarM0 = vVarM0.K0()) {
            if (vVarM0 instanceof o) {
                return (o) vVarM0;
            }
        }
        return null;
    }

    public o b4(String str) {
        org.jsoup.helper.k.q(str);
        S();
        if (W3().e(org.jsoup.parser.t.f117169m)) {
            o1(new e(str));
            return this;
        }
        o1(new b0(str));
        return this;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: c2, reason: merged with bridge method [inline-methods] */
    public o S() {
        a aVar = this.f116943g;
        int size = aVar.size();
        int i10 = 0;
        while (i10 < size) {
            v vVar = aVar.get(i10);
            i10++;
            vVar.f116970a = null;
        }
        this.f116943g.clear();
        return this;
    }

    public o c3() {
        o oVar = this.f116970a;
        return oVar != null ? oVar.b3() : this;
    }

    public List<b0> c4() {
        return h2(b0.class);
    }

    public a0 d2() {
        return a0.f(this, false);
    }

    public org.jsoup.select.h d3() {
        return e3(true);
    }

    public o d4(String str) {
        org.jsoup.helper.k.q(str);
        Set<String> setI1 = I1();
        if (setI1.contains(str)) {
            setI1.remove(str);
        } else {
            setI1.add(str);
        }
        L1(setI1);
        return this;
    }

    public o e2(String str) {
        o oVarH = Selector.h(str, this);
        org.jsoup.helper.k.e(oVarH, this.f116970a != null ? "No elements matched the query '%s' on element '%s'." : "No elements matched the query '%s' in the document.", str, X3());
        return oVarH;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: e4, reason: merged with bridge method [inline-methods] */
    public o b1(org.jsoup.select.o oVar) {
        super.b1(oVar);
        return this;
    }

    @Override // org.jsoup.nodes.v
    protected boolean f0() {
        return this.f116944h != null;
    }

    public <T extends v> T f2(String str, Class<T> cls) {
        T t10 = (T) E3(str, cls);
        org.jsoup.helper.k.e(t10, this.f116970a != null ? "No nodes matched the query '%s' on element '%s'." : "No nodes matched the query '%s' in the document.", str, X3());
        return t10;
    }

    public String f3() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        g3(sbE);
        return org.jsoup.internal.w.x(sbE).trim();
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer<? super o> consumer) {
        stream().forEach(consumer);
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: g2, reason: merged with bridge method [inline-methods] */
    public o U(org.jsoup.select.m mVar) {
        super.U(mVar);
        return this;
    }

    public String g4() {
        return Z1("textarea", "http://www.w3.org/1999/xhtml") ? a4() : l("value");
    }

    public final o h3() {
        return this.f116970a;
    }

    public o h4(String str) {
        if (Z1("textarea", "http://www.w3.org/1999/xhtml")) {
            b4(str);
            return this;
        }
        m("value", str);
        return this;
    }

    public o i2() {
        for (v vVarX = X(); vVarX != null; vVarX = vVarX.q0()) {
            if (vVarX instanceof o) {
                return (o) vVarX;
            }
        }
        return null;
    }

    public org.jsoup.select.h i3() {
        org.jsoup.select.h hVar = new org.jsoup.select.h();
        for (o oVar = this.f116970a; oVar != null && !oVar.o0("#root"); oVar = oVar.f116970a) {
            hVar.add(oVar);
        }
        return hVar;
    }

    public String i4() {
        return k4(this.f116943g.stream());
    }

    @Override // java.lang.Iterable
    public Iterator<o> iterator() {
        return new w(this, o.class);
    }

    @Override // org.jsoup.nodes.v
    public <T extends Appendable> T j0(T t10) {
        v vVarX = X();
        if (vVarX != null) {
            y yVarI = y.i(vVarX, org.jsoup.internal.h.d(t10));
            while (vVarX != null) {
                yVarI.b(vVarX);
                vVarX = vVarX.q0();
            }
        }
        return t10;
    }

    public o j2() {
        o oVar = this.f116970a;
        return oVar != null ? oVar.i2() : this;
    }

    public o j3(String str) {
        org.jsoup.helper.k.q(str);
        c(0, (v[]) x.b(this).n(str, this, q()).toArray(new v[0]));
        return this;
    }

    public String j4() {
        return k4(s0());
    }

    public o k1(String str) {
        org.jsoup.helper.k.q(str);
        Set<String> setI1 = I1();
        setI1.add(str);
        L1(setI1);
        return this;
    }

    public o k3(v vVar) {
        org.jsoup.helper.k.q(vVar);
        c(0, vVar);
        return this;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public o i(String str) {
        super.i(str);
        return this;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: l2, reason: merged with bridge method [inline-methods] */
    public o a0(Consumer<? super v> consumer) {
        super.a0(consumer);
        return this;
    }

    public o l3(Collection<? extends v> collection) {
        T2(0, collection);
        return this;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: l4, reason: merged with bridge method [inline-methods] */
    public o d1(String str) {
        super.d1(str);
        return this;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public o j(v vVar) {
        super.j(vVar);
        return this;
    }

    public org.jsoup.select.h m2() {
        return org.jsoup.select.c.a(new k.a(), this);
    }

    public o m3(String str) {
        return n3(str, this.f116942f.p());
    }

    @Override // org.jsoup.nodes.v
    public org.jsoup.nodes.b n() {
        if (this.f116944h == null) {
            this.f116944h = new org.jsoup.nodes.b();
        }
        return this.f116944h;
    }

    public o n1(String str) {
        org.jsoup.helper.k.q(str);
        e((v[]) x.b(this).n(str, this, q()).toArray(new v[0]));
        return this;
    }

    public o n2(String str) {
        org.jsoup.helper.k.n(str);
        return org.jsoup.select.c.c(new k.r(str), this);
    }

    public o n3(String str, String str2) {
        org.jsoup.parser.r rVarB = x.b(this);
        o oVar = new o(rVarB.w().x(str, str2, rVarB.t()), q(), null);
        k3(oVar);
        return oVar;
    }

    public o o1(v vVar) {
        org.jsoup.helper.k.q(vVar);
        P0(vVar);
        T();
        this.f116943g.add(vVar);
        vVar.V0(this.f116943g.size() - 1);
        return this;
    }

    public org.jsoup.select.h o2(String str) {
        org.jsoup.helper.k.n(str);
        return org.jsoup.select.c.a(new k.b(str.trim()), this);
    }

    public o o3(String str) {
        org.jsoup.helper.k.q(str);
        k3(new b0(str));
        return this;
    }

    public o p1(Collection<? extends v> collection) {
        T2(-1, collection);
        return this;
    }

    @Override // org.jsoup.nodes.v
    public String q() {
        return y3(this, f116939l);
    }

    public o q1(String str) {
        return r1(str, this.f116942f.p());
    }

    public org.jsoup.select.h q2(String str) {
        org.jsoup.helper.k.n(str);
        return org.jsoup.select.c.a(new k.d(str.trim()), this);
    }

    @Override // org.jsoup.nodes.v
    public String r0() {
        return this.f116942f.d();
    }

    public o r1(String str, String str2) {
        org.jsoup.parser.r rVarB = x.b(this);
        o oVar = new o(rVarB.w().x(str, str2, rVarB.t()), q(), null);
        o1(oVar);
        return oVar;
    }

    public org.jsoup.select.h r2(String str, String str2) {
        return org.jsoup.select.c.a(new k.e(str, str2, true), this);
    }

    public org.jsoup.select.h s2(String str, String str2) {
        return org.jsoup.select.c.a(new k.f(str, str2, true), this);
    }

    public Stream<o> stream() {
        return x.e(this, o.class);
    }

    public o t1(String str) {
        org.jsoup.helper.k.q(str);
        o1(new b0(str));
        return this;
    }

    public org.jsoup.select.h t2(String str, String str2) {
        return org.jsoup.select.c.a(new k.g(str, str2, false), this);
    }

    public org.jsoup.select.h t3() {
        return e3(false);
    }

    public o u1(o oVar) {
        org.jsoup.helper.k.q(oVar);
        oVar.o1(this);
        return this;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: u3, reason: merged with bridge method [inline-methods] */
    public o N0(String str) {
        super.N0(str);
        return this;
    }

    @Override // org.jsoup.nodes.v
    public String v0() {
        return i4();
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public o m(String str, String str2) {
        super.m(str, str2);
        return this;
    }

    public org.jsoup.select.h v2(String str, String str2) {
        try {
            return w2(str, Pattern.compile(str2));
        } catch (PatternSyntaxException e10) {
            throw new IllegalArgumentException(q2.a("Pattern syntax error: ", str2), e10);
        }
    }

    public o v3(String str) {
        org.jsoup.helper.k.q(str);
        Set<String> setI1 = I1();
        setI1.remove(str);
        L1(setI1);
        return this;
    }

    @Override // org.jsoup.nodes.v
    public String w0() {
        return this.f116942f.r();
    }

    public o w1(String str, boolean z10) {
        n().e0(str, z10);
        return this;
    }

    public org.jsoup.select.h w2(String str, Pattern pattern) {
        return org.jsoup.select.c.a(new k.h(str, pattern), this);
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: w3, reason: merged with bridge method [inline-methods] */
    public o S0() {
        o oVar = this;
        while (true) {
            o oVar2 = oVar.f116970a;
            if (oVar2 == null) {
                return oVar;
            }
            oVar = oVar2;
        }
    }

    @Override // org.jsoup.nodes.v
    public int x() {
        return this.f116943g.size();
    }

    public org.jsoup.nodes.a x1(String str) {
        if (f0()) {
            return n().m(str);
        }
        return null;
    }

    public org.jsoup.select.h x2(String str, String str2) {
        return org.jsoup.select.c.a(new k.i(str, str2, true), this);
    }

    public org.jsoup.select.h y2(String str, String str2) {
        return org.jsoup.select.c.a(new k.j(str, str2, false), this);
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: z1, reason: merged with bridge method [inline-methods] */
    public o s(String str) {
        super.s(str);
        return this;
    }

    public org.jsoup.select.h z2(String str) {
        org.jsoup.helper.k.n(str);
        return org.jsoup.select.c.a(new k.C1290k(str), this);
    }

    public org.jsoup.select.h z3(String str) {
        return Selector.e(str, this);
    }

    public o(String str) {
        this(str, "http://www.w3.org/1999/xhtml");
    }

    public o(org.jsoup.parser.t tVar, String str, org.jsoup.nodes.b bVar) {
        org.jsoup.helper.k.q(tVar);
        this.f116943g = f116937j;
        this.f116944h = bVar;
        this.f116942f = tVar;
        if (str != null) {
            T0(str);
        }
    }

    public o(org.jsoup.parser.t tVar, String str) {
        this(tVar, str, null);
    }
}