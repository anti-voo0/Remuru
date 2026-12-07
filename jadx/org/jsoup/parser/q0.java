package org.jsoup.parser;

import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jsoup.nodes.f;
import org.jsoup.nodes.q;
import org.jsoup.parser.j0;

/* JADX INFO: compiled from: XmlTreeBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public class q0 extends p0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f117138q = 256;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque<HashMap<String, String>> f117139n = new ArrayDeque<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final String f117137p = "xmlns:";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final String f117136o = "xmlns";

    /* JADX INFO: compiled from: XmlTreeBuilder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f117140a;

        static {
            int[] iArr = new int[j0.j.values().length];
            f117140a = iArr;
            try {
                iArr[j0.j.StartTag.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f117140a[j0.j.EndTag.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f117140a[j0.j.Comment.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f117140a[j0.j.Character.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f117140a[j0.j.Doctype.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f117140a[j0.j.XmlDecl.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f117140a[j0.j.EOF.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static void D(org.jsoup.nodes.b bVar, HashMap<String, String> map) {
        String str;
        HashMap map2 = new HashMap();
        Iterator it = bVar.iterator();
        while (it.hasNext()) {
            String strT = ((org.jsoup.nodes.a) it.next()).t();
            if (!strT.isEmpty() && !strT.equals("xmlns") && (str = map.get(strT)) != null) {
                map2.put("jsoup.xmlns-".concat(strT), str);
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            bVar.q0((String) entry.getKey(), entry.getValue());
        }
    }

    private static void O(org.jsoup.nodes.b bVar, HashMap<String, String> map) {
        Iterator it = bVar.iterator();
        while (it.hasNext()) {
            org.jsoup.nodes.a aVar = (org.jsoup.nodes.a) it.next();
            String key = aVar.getKey();
            String value = aVar.getValue();
            if (key.equals("xmlns")) {
                map.put("", value);
            } else if (key.startsWith("xmlns:")) {
                map.put(key.substring(6), value);
            }
        }
    }

    private static String P(String str, HashMap<String, String> map) {
        String str2 = map.get("");
        int iIndexOf = str.indexOf(58);
        if (iIndexOf > 0) {
            String strSubstring = str.substring(0, iIndexOf);
            if (map.containsKey(strSubstring)) {
                return map.get(strSubstring);
            }
        }
        return str2;
    }

    void E(j0.c cVar) {
        String strV = cVar.v();
        I(cVar instanceof j0.b ? new org.jsoup.nodes.c(strV) : c().W3().e(t.f117169m) ? new org.jsoup.nodes.e(strV) : new org.jsoup.nodes.b0(strV));
    }

    void F(j0.d dVar) {
        I(new org.jsoup.nodes.d(dVar.v()));
    }

    void G(j0.e eVar) {
        org.jsoup.nodes.g gVar = new org.jsoup.nodes.g(this.f117126h.d(eVar.f116997e.h()), eVar.f116999g.h(), eVar.f117000h.h());
        gVar.o1(eVar.f116998f);
        I(gVar);
    }

    void H(j0.h hVar) {
        HashMap<String, String> map = new HashMap<>(this.f117139n.peek());
        this.f117139n.push(map);
        org.jsoup.nodes.b bVar = hVar.f117007h;
        if (bVar != null) {
            bVar.w(this.f117126h);
            O(bVar, map);
            D(bVar, map);
        }
        String strH = hVar.f117004e.h();
        t tVarA = A(strH, hVar.f117005f, P(strH, map), this.f117126h);
        org.jsoup.nodes.o oVar = new org.jsoup.nodes.o(tVarA, null, this.f117126h.c(bVar));
        c().o1(oVar);
        x(oVar);
        if (hVar.f117006g) {
            tVarA.v();
            s();
        } else {
            if (tVarA.g()) {
                s();
                return;
            }
            o0 o0VarW = tVarA.w();
            if (o0VarW != null) {
                this.f117121c.y(o0VarW);
            }
        }
    }

    void I(org.jsoup.nodes.u uVar) {
        c().o1(uVar);
        p(uVar);
    }

    void J(j0.k kVar) {
        org.jsoup.nodes.c0 c0Var = new org.jsoup.nodes.c0(kVar.f117004e.h(), kVar.f117017t);
        if (kVar.f117007h != null) {
            c0Var.n().i(kVar.f117007h);
        }
        I(c0Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // org.jsoup.parser.p0
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public q0 m() {
        return new q0();
    }

    org.jsoup.nodes.f L(Reader reader, String str) {
        return q(reader, str, new r(this));
    }

    org.jsoup.nodes.f M(String str, String str2) {
        return q(new StringReader(str), str2, new r(this));
    }

    protected void N(j0.g gVar) {
        org.jsoup.nodes.o oVar;
        String strD = this.f117126h.d(gVar.f117004e.h());
        int size = this.f117123e.size();
        int i10 = size + (-1) >= 256 ? size - 257 : 0;
        int size2 = this.f117123e.size() - 1;
        while (true) {
            if (size2 < i10) {
                oVar = null;
                break;
            }
            oVar = this.f117123e.get(size2);
            if (oVar.r0().equals(strD)) {
                break;
            } else {
                size2--;
            }
        }
        if (oVar == null) {
            return;
        }
        for (int size3 = this.f117123e.size() - 1; size3 >= 0 && s() != oVar; size3--) {
        }
    }

    @Override // org.jsoup.parser.p0
    List<org.jsoup.nodes.v> b() {
        return this.f117122d.B();
    }

    @Override // org.jsoup.parser.p0
    public String f() {
        return "http://www.w3.org/XML/1998/namespace";
    }

    @Override // org.jsoup.parser.p0
    q g() {
        return q.f117133d;
    }

    @Override // org.jsoup.parser.p0
    i0 h() {
        return new i0();
    }

    @Override // org.jsoup.parser.p0
    protected void k(Reader reader, String str, r rVar) {
        super.k(reader, str, rVar);
        this.f117122d.E4().p(f.a.EnumC1285a.xml).e(q.c.xhtml).m(false);
        this.f117139n.clear();
        HashMap<String, String> map = new HashMap<>();
        map.put("xml", "http://www.w3.org/XML/1998/namespace");
        map.put("", "http://www.w3.org/XML/1998/namespace");
        this.f117139n.push(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // org.jsoup.parser.p0
    void l(org.jsoup.nodes.o oVar) {
        if (oVar == null) {
            return;
        }
        o0 o0VarW = oVar.W3().w();
        if (o0VarW != null) {
            this.f117121c.y(o0VarW);
        }
        org.jsoup.select.h hVarI3 = oVar.i3();
        hVarI3.add(0, oVar);
        for (int size = hVarI3.size() - 1; size >= 0; size--) {
            org.jsoup.nodes.o oVar2 = (org.jsoup.nodes.o) hVarI3.get(size);
            HashMap<String, String> map = new HashMap<>(this.f117139n.peek());
            this.f117139n.push(map);
            if (oVar2.o() > 0) {
                O(oVar2.n(), map);
            }
        }
    }

    @Override // org.jsoup.parser.p0
    org.jsoup.nodes.o s() {
        this.f117139n.pop();
        return super.s();
    }

    @Override // org.jsoup.parser.p0
    protected boolean t(j0 j0Var) {
        this.f117125g = j0Var;
        switch (a.f117140a[j0Var.f116991a.ordinal()]) {
            case 1:
                H((j0.h) j0Var);
                return true;
            case 2:
                N((j0.g) j0Var);
                return true;
            case 3:
                F((j0.d) j0Var);
                return true;
            case 4:
                E((j0.c) j0Var);
                return true;
            case 5:
                G((j0.e) j0Var);
                return true;
            case 6:
                J((j0.k) j0Var);
                return true;
            case 7:
                return true;
            default:
                org.jsoup.helper.k.f("Unexpected token type: " + j0Var.f116991a);
                throw null;
        }
    }
}