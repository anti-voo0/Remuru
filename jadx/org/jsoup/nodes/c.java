package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: CDataNode.java */
/* JADX INFO: loaded from: classes7.dex */
public class c extends b0 {
    public c(String str) {
        super(str);
    }

    @Override // org.jsoup.nodes.b0, org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        hVar.b("<![CDATA[").b(n1()).b("]]>");
    }

    @Override // org.jsoup.nodes.b0, org.jsoup.nodes.v
    public String r0() {
        return "#cdata";
    }

    @Override // org.jsoup.nodes.b0
    public String t1() {
        return n1();
    }

    @Override // org.jsoup.nodes.b0
    /* JADX INFO: renamed from: v1, reason: merged with bridge method [inline-methods] */
    public c clone() {
        return (c) super.clone();
    }
}