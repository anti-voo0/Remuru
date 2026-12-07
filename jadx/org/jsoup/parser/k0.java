package org.jsoup.parser;

/* JADX INFO: compiled from: TokenData.java */
/* JADX INFO: loaded from: classes7.dex */
class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f117018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private StringBuilder f117019b;

    k0() {
    }

    private void d() {
        StringBuilder sbE = org.jsoup.internal.w.e();
        this.f117019b = sbE;
        sbE.append(this.f117018a);
        this.f117018a = null;
    }

    void a(char c10) {
        StringBuilder sb2 = this.f117019b;
        if (sb2 != null) {
            sb2.append(c10);
        } else if (this.f117018a == null) {
            this.f117018a = String.valueOf(c10);
        } else {
            d();
            this.f117019b.append(c10);
        }
    }

    void b(String str) {
        StringBuilder sb2 = this.f117019b;
        if (sb2 != null) {
            sb2.append(str);
        } else if (this.f117018a == null) {
            this.f117018a = str;
        } else {
            d();
            this.f117019b.append(str);
        }
    }

    void c(int i10) {
        StringBuilder sb2 = this.f117019b;
        if (sb2 != null) {
            sb2.appendCodePoint(i10);
        } else if (this.f117018a == null) {
            this.f117018a = String.valueOf(Character.toChars(i10));
        } else {
            d();
            this.f117019b.appendCodePoint(i10);
        }
    }

    boolean e() {
        return (this.f117019b == null && this.f117018a == null) ? false : true;
    }

    void f() {
        StringBuilder sb2 = this.f117019b;
        if (sb2 != null) {
            org.jsoup.internal.w.y(sb2);
            this.f117019b = null;
        }
        this.f117018a = null;
    }

    void g(String str) {
        f();
        this.f117018a = str;
    }

    String h() {
        StringBuilder sb2 = this.f117019b;
        if (sb2 == null) {
            String str = this.f117018a;
            return str != null ? str : "";
        }
        this.f117018a = sb2.toString();
        org.jsoup.internal.w.x(this.f117019b);
        this.f117019b = null;
        return this.f117018a;
    }

    public String toString() {
        StringBuilder sb2 = this.f117019b;
        if (sb2 != null) {
            return sb2.toString();
        }
        String str = this.f117018a;
        return str != null ? str : "";
    }
}