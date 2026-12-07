package com.google.zxing.client.result;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: ExpandedProductParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends q {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f90570q = "KG";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f90571r = "LB";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90574d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90575e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f90576f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90577g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f90578h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f90579i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90580j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f90581k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f90582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f90583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f90584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f90585o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Map<String, String> f90586p;

    public k(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Map<String, String> map) {
        super(r.PRODUCT);
        this.f90572b = str;
        this.f90573c = str2;
        this.f90574d = str3;
        this.f90575e = str4;
        this.f90576f = str5;
        this.f90577g = str6;
        this.f90578h = str7;
        this.f90579i = str8;
        this.f90580j = str9;
        this.f90581k = str10;
        this.f90582l = str11;
        this.f90583m = str12;
        this.f90584n = str13;
        this.f90585o = str14;
        this.f90586p = map;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return String.valueOf(this.f90572b);
    }

    public String e() {
        return this.f90578h;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Objects.equals(this.f90573c, kVar.f90573c) && Objects.equals(this.f90574d, kVar.f90574d) && Objects.equals(this.f90575e, kVar.f90575e) && Objects.equals(this.f90576f, kVar.f90576f) && Objects.equals(this.f90578h, kVar.f90578h) && Objects.equals(this.f90579i, kVar.f90579i) && Objects.equals(this.f90580j, kVar.f90580j) && Objects.equals(this.f90581k, kVar.f90581k) && Objects.equals(this.f90582l, kVar.f90582l) && Objects.equals(this.f90583m, kVar.f90583m) && Objects.equals(this.f90584n, kVar.f90584n) && Objects.equals(this.f90585o, kVar.f90585o) && Objects.equals(this.f90586p, kVar.f90586p);
    }

    public String f() {
        return this.f90579i;
    }

    public String g() {
        return this.f90575e;
    }

    public String h() {
        return this.f90577g;
    }

    public int hashCode() {
        return (((((((((((Objects.hashCode(this.f90573c) ^ Objects.hashCode(this.f90574d)) ^ Objects.hashCode(this.f90575e)) ^ Objects.hashCode(this.f90576f)) ^ Objects.hashCode(this.f90578h)) ^ Objects.hashCode(this.f90579i)) ^ Objects.hashCode(this.f90580j)) ^ Objects.hashCode(this.f90581k)) ^ Objects.hashCode(this.f90582l)) ^ Objects.hashCode(this.f90583m)) ^ Objects.hashCode(this.f90584n)) ^ Objects.hashCode(this.f90585o)) ^ Objects.hashCode(this.f90586p);
    }

    public String i() {
        return this.f90583m;
    }

    public String j() {
        return this.f90585o;
    }

    public String k() {
        return this.f90584n;
    }

    public String l() {
        return this.f90573c;
    }

    public String m() {
        return this.f90576f;
    }

    public String n() {
        return this.f90572b;
    }

    public String o() {
        return this.f90574d;
    }

    public Map<String, String> p() {
        return this.f90586p;
    }

    public String q() {
        return this.f90580j;
    }

    public String r() {
        return this.f90582l;
    }

    public String s() {
        return this.f90581k;
    }
}