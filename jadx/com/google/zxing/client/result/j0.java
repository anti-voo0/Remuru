package com.google.zxing.client.result;

/* JADX INFO: compiled from: WifiParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class j0 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90563c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90564d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f90565e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f90566f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f90567g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f90568h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f90569i;

    public j0(String str, String str2, String str3) {
        this(str, str2, str3, false);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(80);
        q.c(this.f90562b, sb2);
        q.c(this.f90563c, sb2);
        q.c(this.f90564d, sb2);
        q.c(Boolean.toString(this.f90565e), sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f90567g;
    }

    public String f() {
        return this.f90568h;
    }

    public String g() {
        return this.f90566f;
    }

    public String h() {
        return this.f90563c;
    }

    public String i() {
        return this.f90564d;
    }

    public String j() {
        return this.f90569i;
    }

    public String k() {
        return this.f90562b;
    }

    public boolean l() {
        return this.f90565e;
    }

    public j0(String str, String str2, String str3, boolean z10) {
        this(str, str2, str3, z10, null, null, null, null);
    }

    public j0(String str, String str2, String str3, boolean z10, String str4, String str5, String str6, String str7) {
        super(r.WIFI);
        this.f90562b = str2;
        this.f90563c = str;
        this.f90564d = str3;
        this.f90565e = z10;
        this.f90566f = str4;
        this.f90567g = str5;
        this.f90568h = str6;
        this.f90569i = str7;
    }
}