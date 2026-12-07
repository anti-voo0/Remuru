package com.google.zxing.client.result;

/* JADX INFO: compiled from: ProductParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class s extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f90594b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f90595c;

    s(String str) {
        this(str, str);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        return this.f90594b;
    }

    public String e() {
        return this.f90595c;
    }

    public String f() {
        return this.f90594b;
    }

    s(String str, String str2) {
        super(r.PRODUCT);
        this.f90594b = str;
        this.f90595c = str2;
    }
}