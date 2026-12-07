package com.google.zxing.client.result;

/* JADX INFO: compiled from: TextParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class b0 extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90497c;

    public b0(String str, String str2) {
        super(r.TEXT);
        this.f90496b = str;
        this.f90497c = str2;
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f90496b;
    }

    public String e() {
        return this.f90497c;
    }

    public String f() {
        return this.f90496b;
    }
}