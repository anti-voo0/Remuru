package com.google.zxing.client.result;

/* JADX INFO: compiled from: EmailAddressParsedResult.java */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f90544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f90545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f90546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f90547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f90548f;

    h(String str) {
        this(new String[]{str}, null, null, null, null);
    }

    @Override // com.google.zxing.client.result.q
    public String a() {
        StringBuilder sb2 = new StringBuilder(30);
        q.d(this.f90544b, sb2);
        q.d(this.f90545c, sb2);
        q.d(this.f90546d, sb2);
        q.c(this.f90547e, sb2);
        q.c(this.f90548f, sb2);
        return sb2.toString();
    }

    public String[] e() {
        return this.f90546d;
    }

    public String f() {
        return this.f90548f;
    }

    public String[] g() {
        return this.f90545c;
    }

    @Deprecated
    public String h() {
        String[] strArr = this.f90544b;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        return strArr[0];
    }

    @Deprecated
    public String i() {
        return "mailto:";
    }

    public String j() {
        return this.f90547e;
    }

    public String[] k() {
        return this.f90544b;
    }

    h(String[] strArr, String[] strArr2, String[] strArr3, String str, String str2) {
        super(r.EMAIL_ADDRESS);
        this.f90544b = strArr;
        this.f90545c = strArr2;
        this.f90546d = strArr3;
        this.f90547e = str;
        this.f90548f = str2;
    }
}