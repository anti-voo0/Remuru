package com.qiniu.android.http.request;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f93854j = "HEAD";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f93855k = "GET";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f93856l = "POST";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f93857m = "PUT";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f93858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f93859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f93860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f93861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f93862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f93863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f93864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f93865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f93866i;

    /* JADX WARN: Illegal instructions before constructor call */
    public f(String str, String str2, Map<String, String> map, byte[] bArr, int i10) {
        int i11 = (i10 - 10) >> 1;
        this(str, str2, map, bArr, 10, i11, i11);
    }

    public f a() {
        f fVar = new f(this.f93858a, this.f93859b, this.f93860c, null, this.f93862e, this.f93863f, this.f93864g);
        fVar.f93866i = this.f93866i;
        return fVar;
    }

    public String b() {
        return this.f93866i;
    }

    protected boolean c() {
        return this.f93858a == null || this.f93859b == null;
    }

    void d(String str) {
        this.f93866i = str;
    }

    public f(String str, String str2, Map<String, String> map, byte[] bArr, int i10, int i11, int i12) {
        i10 = i10 < 0 ? 10 : i10;
        i11 = i11 < 0 ? 10 : i11;
        i12 = i12 < 0 ? 30 : i12;
        this.f93858a = str;
        this.f93859b = str2 == null ? "GET" : str2;
        this.f93860c = map == null ? new HashMap<>() : map;
        this.f93865h = bArr == null ? new byte[0] : bArr;
        this.f93862e = i10;
        this.f93863f = i11;
        this.f93864g = i12;
        this.f93861d = i10 + i12 + i11;
    }
}