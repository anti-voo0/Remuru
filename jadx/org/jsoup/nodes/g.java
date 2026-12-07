package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: DocumentType.java */
/* JADX INFO: loaded from: classes7.dex */
public class g extends u {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f116926g = "PUBLIC";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f116927h = "SYSTEM";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f116928i = "name";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f116929j = "pubSysKey";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f116930k = "publicId";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f116931l = "systemId";

    public g(String str, String str2, String str3) {
        super(str);
        org.jsoup.helper.k.q(str2);
        org.jsoup.helper.k.q(str3);
        n().f("name", str).f("publicId", str2).f("systemId", str3);
        q1();
    }

    private boolean l1(String str) {
        return !org.jsoup.internal.w.k(l(str));
    }

    private void q1() {
        if (l1("publicId")) {
            n().f("pubSysKey", "PUBLIC");
        } else if (l1("systemId")) {
            n().f("pubSysKey", "SYSTEM");
        }
    }

    @Override // org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        if (aVar.o() != f.a.EnumC1285a.html || l1("publicId") || l1("systemId")) {
            hVar.b("<!DOCTYPE");
        } else {
            hVar.b("<!doctype");
        }
        if (l1("name")) {
            hVar.b(" ").b(l("name"));
        }
        if (l1("pubSysKey")) {
            hVar.b(" ").b(l("pubSysKey"));
        }
        if (l1("publicId")) {
            hVar.b(" \"").b(l("publicId")).a('\"');
        }
        if (l1("systemId")) {
            hVar.b(" \"").b(l("systemId")).a('\"');
        }
        hVar.a('>');
    }

    public String m1() {
        return l("name");
    }

    public String n1() {
        return l("publicId");
    }

    public void o1(String str) {
        if (str != null) {
            m("pubSysKey", str);
        }
    }

    public String p1() {
        return l("systemId");
    }

    @Override // org.jsoup.nodes.v
    public String r0() {
        return "#doctype";
    }
}