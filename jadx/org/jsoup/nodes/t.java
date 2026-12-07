package org.jsoup.nodes;

import java.util.ArrayList;
import java.util.List;
import org.jsoup.a;
import org.jsoup.helper.d;

/* JADX INFO: compiled from: FormElement.java */
/* JADX INFO: loaded from: classes7.dex */
public class t extends o {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final org.jsoup.select.k f116964p = org.jsoup.select.t.C(org.jsoup.internal.w.s(org.jsoup.internal.l.f116849g, ", "));

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final org.jsoup.select.h f116965o;

    public t(org.jsoup.parser.t tVar, String str, b bVar) {
        super(tVar, str, bVar);
        this.f116965o = new org.jsoup.select.h();
    }

    @Override // org.jsoup.nodes.v
    protected void O0(v vVar) {
        super.O0(vVar);
        this.f116965o.remove(vVar);
    }

    public t m4(o oVar) {
        this.f116965o.add(oVar);
        return this;
    }

    @Override // org.jsoup.nodes.o, org.jsoup.nodes.v
    /* JADX INFO: renamed from: n4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public t clone() {
        return (t) super.clone();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public org.jsoup.select.h p4() {
        org.jsoup.select.h hVarA3 = A3(f116964p);
        org.jsoup.select.h hVar = this.f116965o;
        int size = hVar.size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = hVar.get(i10);
            i10++;
            o oVar = (o) t10;
            if (oVar.C0() != null && !hVarA3.contains(oVar)) {
                hVarA3.add(oVar);
            }
        }
        return hVarA3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<a.b> q4() {
        o oVarB3;
        ArrayList arrayList = new ArrayList();
        org.jsoup.select.h hVarP4 = p4();
        int size = hVarP4.size();
        int i10 = 0;
        while (i10 < size) {
            T t10 = hVarP4.get(i10);
            i10++;
            o oVar = (o) t10;
            if (oVar.W3().h() && !oVar.e0("disabled")) {
                String strL = oVar.l("name");
                if (strL.length() != 0) {
                    String strL2 = oVar.l("type");
                    if (!strL2.equalsIgnoreCase("button") && !strL2.equalsIgnoreCase("image")) {
                        if (oVar.o0("select")) {
                            org.jsoup.select.h hVarZ3 = oVar.z3("option[selected]");
                            int size2 = hVarZ3.size();
                            boolean z10 = false;
                            int i11 = 0;
                            while (i11 < size2) {
                                T t11 = hVarZ3.get(i11);
                                i11++;
                                arrayList.add(d.c.e(strL, ((o) t11).g4()));
                                z10 = true;
                            }
                            if (!z10 && (oVarB3 = oVar.B3("option")) != null) {
                                arrayList.add(d.c.e(strL, oVarB3.g4()));
                            }
                        } else if (!"checkbox".equalsIgnoreCase(strL2) && !"radio".equalsIgnoreCase(strL2)) {
                            arrayList.add(d.c.e(strL, oVar.g4()));
                        } else if (oVar.e0("checked")) {
                            arrayList.add(d.c.e(strL, oVar.g4().length() > 0 ? oVar.g4() : "on"));
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    public org.jsoup.a r4() {
        String strB = e0("action") ? b("action") : q();
        org.jsoup.helper.k.o(strB, "Could not determine a form action URL for submit. Ensure you set a base URI when parsing.");
        a.c cVar = l("method").equalsIgnoreCase("POST") ? a.c.POST : a.c.GET;
        f fVarC0 = C0();
        return (fVarC0 != null ? fVarC0.r4().I() : new org.jsoup.helper.d()).s(strB).H(q4()).r(cVar);
    }
}