package org.jsoup.nodes;

import org.jsoup.nodes.f;

/* JADX INFO: compiled from: TextNode.java */
/* JADX INFO: loaded from: classes7.dex */
public class b0 extends u {
    public b0(String str) {
        super(str);
    }

    public static b0 m1(String str) {
        return new b0(q.v(str));
    }

    static boolean p1(StringBuilder sb2) {
        return sb2.length() != 0 && sb2.charAt(sb2.length() - 1) == ' ';
    }

    static String q1(String str) {
        return org.jsoup.internal.w.u(str);
    }

    static String s1(String str) {
        return str.replaceFirst("^\\s+", "");
    }

    @Override // org.jsoup.nodes.v
    void A0(org.jsoup.internal.h hVar, f.a aVar) {
        q.n(hVar, e1(), aVar, 1);
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public b0 clone() {
        return (b0) super.clone();
    }

    public String n1() {
        return e1();
    }

    public boolean o1() {
        return org.jsoup.internal.w.k(e1());
    }

    @Override // org.jsoup.nodes.v
    public String r0() {
        return "#text";
    }

    public b0 r1(int i10) {
        String strE1 = e1();
        org.jsoup.helper.k.k(i10 >= 0, "Split offset must be not be negative");
        org.jsoup.helper.k.k(i10 < strE1.length(), "Split offset must not be greater than current text length");
        String strSubstring = strE1.substring(0, i10);
        String strSubstring2 = strE1.substring(i10);
        u1(strSubstring);
        b0 b0Var = new b0(strSubstring2);
        o oVar = this.f116970a;
        if (oVar != null) {
            oVar.c(Y0() + 1, b0Var);
        }
        return b0Var;
    }

    public String t1() {
        return org.jsoup.internal.w.u(n1());
    }

    @Override // org.jsoup.nodes.v
    public String toString() {
        return x0();
    }

    public b0 u1(String str) {
        f1(str);
        return this;
    }
}