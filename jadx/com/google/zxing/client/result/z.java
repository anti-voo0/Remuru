package com.google.zxing.client.result;

/* JADX INFO: compiled from: TelParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class z extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f90608d;

    public z(String str, String str2, String str3) {
        super(r.TEL);
        this.f90606b = str;
        this.f90607c = str2;
        this.f90608d = str3;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(20);
        q.c(this.f90606b, sb2);
        q.c(this.f90608d, sb2);
        return sb2.toString();
    }

    public String e() {
        return this.f90606b;
    }

    public String f() {
        return this.f90607c;
    }

    public String g() {
        return this.f90608d;
    }
}