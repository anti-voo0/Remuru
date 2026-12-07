package org.jsoup.nodes;

import java.util.List;
import org.jsoup.nodes.f;

/* JADX INFO: compiled from: LeafNode.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class u extends v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Object f116966f;

    public u() {
        this.f116966f = "";
    }

    private void j1() {
        Object obj = this.f116966f;
        if (obj instanceof b) {
            return;
        }
        b bVar = new b();
        this.f116966f = bVar;
        bVar.c0(r0(), (String) obj);
    }

    @Override // org.jsoup.nodes.v
    void B0(org.jsoup.internal.h hVar, f.a aVar) {
    }

    @Override // org.jsoup.nodes.v
    public v N0(String str) {
        j1();
        super.N0(str);
        return this;
    }

    @Override // org.jsoup.nodes.v
    protected void Q(String str) {
    }

    @Override // org.jsoup.nodes.v
    public v S() {
        return this;
    }

    @Override // org.jsoup.nodes.v
    protected List<v> T() {
        return v.f116967c;
    }

    @Override // org.jsoup.nodes.v
    public String b(String str) {
        j1();
        return super.b(str);
    }

    @Override // org.jsoup.nodes.v
    public boolean e0(String str) {
        j1();
        return super.e0(str);
    }

    String e1() {
        return l(r0());
    }

    @Override // org.jsoup.nodes.v
    protected final boolean f0() {
        return this.f116966f instanceof b;
    }

    void f1(String str) {
        m(r0(), str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public u O(v vVar) {
        u uVar = (u) super.O(vVar);
        Object obj = this.f116966f;
        if (obj instanceof b) {
            uVar.f116966f = ((b) obj).clone();
        }
        return uVar;
    }

    @Override // org.jsoup.nodes.v
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public o D0() {
        return this.f116970a;
    }

    @Override // org.jsoup.nodes.v
    public String l(String str) {
        return !(this.f116966f instanceof b) ? r0().equals(str) ? (String) this.f116966f : "" : super.l(str);
    }

    @Override // org.jsoup.nodes.v
    public v m(String str, String str2) {
        if (!(this.f116966f instanceof b) && str.equals(r0())) {
            this.f116966f = str2;
            return this;
        }
        j1();
        super.m(str, str2);
        return this;
    }

    @Override // org.jsoup.nodes.v
    public final b n() {
        j1();
        return (b) this.f116966f;
    }

    @Override // org.jsoup.nodes.v
    public String q() {
        o oVar = this.f116970a;
        return oVar != null ? oVar.q() : "";
    }

    @Override // org.jsoup.nodes.v
    public String v0() {
        return e1();
    }

    @Override // org.jsoup.nodes.v
    public int x() {
        return 0;
    }

    protected u(String str) {
        org.jsoup.helper.k.q(str);
        this.f116966f = str;
    }
}