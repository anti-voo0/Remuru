package com.google.zxing.client.result;

/* JADX INFO: compiled from: AddressBookParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f90500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f90501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90502d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f90503e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f90504f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String[] f90505g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String[] f90506h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f90507i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f90508j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String[] f90509k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String[] f90510l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f90511m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f90512n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f90513o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String[] f90514p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String[] f90515q;

    public d(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String[] strArr7) {
        this(strArr, null, null, strArr2, strArr3, strArr4, strArr5, null, null, strArr6, strArr7, null, null, null, null, null);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(100);
        q.d(this.f90500b, sb2);
        q.d(this.f90501c, sb2);
        q.c(this.f90502d, sb2);
        q.c(this.f90513o, sb2);
        q.c(this.f90511m, sb2);
        q.d(this.f90509k, sb2);
        q.d(this.f90503e, sb2);
        q.d(this.f90505g, sb2);
        q.c(this.f90507i, sb2);
        q.d(this.f90514p, sb2);
        q.c(this.f90512n, sb2);
        q.d(this.f90515q, sb2);
        q.c(this.f90508j, sb2);
        return sb2.toString();
    }

    public String[] e() {
        return this.f90510l;
    }

    public String[] f() {
        return this.f90509k;
    }

    public String g() {
        return this.f90512n;
    }

    public String[] h() {
        return this.f90506h;
    }

    public String[] i() {
        return this.f90505g;
    }

    public String[] j() {
        return this.f90515q;
    }

    public String k() {
        return this.f90507i;
    }

    public String[] l() {
        return this.f90500b;
    }

    public String[] m() {
        return this.f90501c;
    }

    public String n() {
        return this.f90508j;
    }

    public String o() {
        return this.f90511m;
    }

    public String[] p() {
        return this.f90503e;
    }

    public String[] q() {
        return this.f90504f;
    }

    public String r() {
        return this.f90502d;
    }

    public String s() {
        return this.f90513o;
    }

    public String[] t() {
        return this.f90514p;
    }

    public d(String[] strArr, String[] strArr2, String str, String[] strArr3, String[] strArr4, String[] strArr5, String[] strArr6, String str2, String str3, String[] strArr7, String[] strArr8, String str4, String str5, String str6, String[] strArr9, String[] strArr10) {
        super(r.ADDRESSBOOK);
        if (strArr3 != null && strArr4 != null && strArr3.length != strArr4.length) {
            throw new IllegalArgumentException("Phone numbers and types lengths differ");
        }
        if (strArr5 != null && strArr6 != null && strArr5.length != strArr6.length) {
            throw new IllegalArgumentException("Emails and types lengths differ");
        }
        if (strArr7 != null && strArr8 != null && strArr7.length != strArr8.length) {
            throw new IllegalArgumentException("Addresses and types lengths differ");
        }
        this.f90500b = strArr;
        this.f90501c = strArr2;
        this.f90502d = str;
        this.f90503e = strArr3;
        this.f90504f = strArr4;
        this.f90505g = strArr5;
        this.f90506h = strArr6;
        this.f90507i = str2;
        this.f90508j = str3;
        this.f90509k = strArr7;
        this.f90510l = strArr8;
        this.f90511m = str4;
        this.f90512n = str5;
        this.f90513o = str6;
        this.f90514p = strArr9;
        this.f90515q = strArr10;
    }
}