package com.qiniu.android.http.serverRegion;

/* JADX INFO: compiled from: UploadServer.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends com.qiniu.android.http.request.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f94006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f94007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f94008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f94009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Long f94010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f94011i;

    public c(String str, String str2, String str3, String str4, Long l10) {
        this.f94006d = str;
        this.f94007e = str2;
        this.f94008f = str3;
        this.f94009g = str4;
        this.f94010h = l10;
    }

    @Override // com.qiniu.android.http.request.e
    public String a() {
        return this.f94007e;
    }

    @Override // com.qiniu.android.http.request.e
    public String b() {
        return this.f94011i;
    }

    @Override // com.qiniu.android.http.request.e
    public String d() {
        return this.f94008f;
    }

    @Override // com.qiniu.android.http.request.e
    public Long e() {
        return this.f94010h;
    }

    @Override // com.qiniu.android.http.request.e
    public String f() {
        return this.f94006d;
    }

    @Override // com.qiniu.android.http.request.e
    public String g() {
        return this.f94009g;
    }

    public void j(String str) {
        this.f94011i = str;
    }
}