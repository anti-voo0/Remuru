package org.jsoup.nodes;

import java.util.Iterator;
import org.jsoup.nodes.b;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: XmlDeclaration.java */
/* JADX INFO: loaded from: classes7.dex */
public class c0 extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f116912g;

    public c0(String str, boolean z10) {
        super(str);
        this.f116912g = z10;
    }

    private void n1(org.jsoup.internal.h hVar, f.a aVar) {
        Iterator<a> it = n().iterator();
        while (true) {
            b.a aVar2 = (b.a) it;
            if (!aVar2.hasNext()) {
                return;
            }
            a aVarB = aVar2.next();
            String strC = aVarB.getKey();
            String strE = aVarB.getValue();
            if (!strC.equals("#declaration")) {
                hVar.a(' ');
                hVar.b(strC);
                if (!strE.isEmpty()) {
                    hVar.b("=\"");
                    q.n(hVar, strE, aVar, 2);
                    hVar.a('\"');
                }
            }
        }
    }

    @Override // org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        hVar.b("<").b(this.f116912g ? "!" : "?").b(e1());
        n1(hVar, aVar);
        hVar.b(this.f116912g ? "" : "?").b(">");
    }

    @Override // org.jsoup.nodes.u, org.jsoup.nodes.v
    void B0(org.jsoup.internal.h hVar, f.a aVar) {
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public c0 clone() {
        return (c0) super.clone();
    }

    public String m1() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        n1(org.jsoup.internal.h.d(sbE), new f.a());
        return org.jsoup.internal.w.x(sbE).trim();
    }

    public String o1() {
        return e1();
    }

    @Override // org.jsoup.nodes.v
    public String r0() {
        return "#declaration";
    }

    @Override // org.jsoup.nodes.v
    public String toString() {
        return x0();
    }
}