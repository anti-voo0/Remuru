package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: DataNode.java */
/* JADX INFO: loaded from: classes7.dex */
public class e extends u {
    public e(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        String strM1 = m1();
        if (aVar.o() != f.a.EnumC1285a.xml || strM1.contains("<![CDATA[")) {
            hVar.b(strM1);
            return;
        }
        if (H0("script")) {
            hVar.b("//<![CDATA[\n").b(strM1).b("\n//]]>");
        } else if (H0("style")) {
            hVar.b("/*<![CDATA[*/\n").b(strM1).b("\n/*]]>*/");
        } else {
            hVar.b("<![CDATA[").b(strM1).b("]]>");
        }
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return (e) super.clone();
    }

    public String m1() {
        return e1();
    }

    public e n1(String str) {
        f1(str);
        return this;
    }

    @Override // org.jsoup.nodes.v
    public String r0() {
        return "#data";
    }
}