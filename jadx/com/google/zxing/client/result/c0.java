package com.google.zxing.client.result;

/* JADX INFO: compiled from: URIParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90499c;

    public c0(String str, String str2) {
        super(r.URI);
        this.f90498b = i(str);
        this.f90499c = str2;
    }

    private static boolean g(String str, int i10) {
        int i11 = i10 + 1;
        int iIndexOf = str.indexOf(47, i11);
        if (iIndexOf < 0) {
            iIndexOf = str.length();
        }
        return u.e(str, i11, iIndexOf - i11);
    }

    private static String i(String str) {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(58);
        return (iIndexOf < 0 || g(strTrim, iIndexOf)) ? "http://".concat(strTrim) : strTrim;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(30);
        q.c(this.f90499c, sb2);
        q.c(this.f90498b, sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f90499c;
    }

    public String f() {
        return this.f90498b;
    }

    @Deprecated
    public boolean h() {
        return d0.r(this.f90498b);
    }
}