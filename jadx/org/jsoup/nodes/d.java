package org.jsoup.nodes;

import java.util.List;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: Comment.java */
/* JADX INFO: loaded from: classes7.dex */
public class d extends u {
    public d(String str) {
        super(str);
    }

    private static boolean p1(String str) {
        if (str.length() > 1) {
            return str.startsWith("!") || str.startsWith("?");
        }
        return false;
    }

    @Override // org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        hVar.b("<!--").b(n1()).b("-->");
    }

    public c0 l1() {
        List<v> listN = org.jsoup.parser.r.y().n("<" + n1() + ">", null, "");
        if (listN.isEmpty() || !(listN.get(0) instanceof c0)) {
            return null;
        }
        return (c0) listN.get(0);
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public d clone() {
        return (d) super.clone();
    }

    public String n1() {
        return e1();
    }

    public boolean o1() {
        return p1(n1());
    }

    public d q1(String str) {
        f1(str);
        return this;
    }

    @Override // org.jsoup.nodes.v
    public String r0() {
        return "#comment";
    }
}