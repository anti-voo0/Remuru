package org.jsoup.parser;

/* JADX INFO: compiled from: ParseError.java */
/* JADX INFO: loaded from: classes7.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f117113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f117114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f117115c;

    o(l lVar, String str) {
        this.f117113a = lVar.H0();
        this.f117114b = lVar.K0();
        this.f117115c = str;
    }

    public String a() {
        return this.f117114b;
    }

    public String b() {
        return this.f117115c;
    }

    public int c() {
        return this.f117113a;
    }

    public String toString() {
        return "<" + this.f117114b + ">: " + this.f117115c;
    }

    o(l lVar, String str, Object... objArr) {
        this.f117113a = lVar.H0();
        this.f117114b = lVar.K0();
        this.f117115c = String.format(str, objArr);
    }

    o(int i10, String str) {
        this.f117113a = i10;
        this.f117114b = String.valueOf(i10);
        this.f117115c = str;
    }

    o(int i10, String str, Object... objArr) {
        this.f117113a = i10;
        this.f117114b = String.valueOf(i10);
        this.f117115c = String.format(str, objArr);
    }
}