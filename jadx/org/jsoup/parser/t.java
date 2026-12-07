package org.jsoup.parser;

import java.util.Objects;

/* JADX INFO: compiled from: Tag.java */
/* JADX INFO: loaded from: classes7.dex */
public class t implements Cloneable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static int f117161e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static int f117162f = 2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static int f117163g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f117164h = 8;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f117165i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static int f117166j = 32;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static int f117167k = 64;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static int f117168l = 128;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static int f117169m = 256;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static int f117170n = 512;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f117171a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f117172b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f117173c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f117174d;

    t(String str, String str2, String str3) {
        this.f117174d = 0;
        this.f117172b = str;
        this.f117173c = str2;
        this.f117171a = str3;
    }

    public static t A(String str, q qVar) {
        return y(str, "http://www.w3.org/1999/xhtml", qVar);
    }

    public static boolean k(String str) {
        return i0.f116986d.r(str, "http://www.w3.org/1999/xhtml") != null;
    }

    public static t x(String str) {
        return y(str, "http://www.w3.org/1999/xhtml", q.f117133d);
    }

    public static t y(String str, String str2, q qVar) {
        return i0.o().w(str, org.jsoup.internal.g.b(str), str2, qVar.f());
    }

    public t a(int i10) {
        int i11 = this.f117174d & (~i10);
        this.f117174d = i11;
        int i12 = f117161e;
        if (i10 != i12) {
            this.f117174d = i11 | i12;
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t clone() {
        try {
            return (t) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Deprecated
    public boolean c() {
        return (this.f117174d & f117164h) != 0;
    }

    public String d() {
        return this.f117172b;
    }

    public boolean e(int i10) {
        return (i10 & this.f117174d) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Objects.equals(this.f117172b, tVar.f117172b) && Objects.equals(this.f117171a, tVar.f117171a) && Objects.equals(this.f117173c, tVar.f117173c) && this.f117174d == tVar.f117174d;
    }

    public boolean f() {
        return (this.f117174d & f117163g) != 0;
    }

    public boolean g() {
        return (this.f117174d & f117162f) != 0;
    }

    public boolean h() {
        return (this.f117174d & f117170n) != 0;
    }

    public int hashCode() {
        return Objects.hash(this.f117172b, this.f117171a);
    }

    public boolean i() {
        return (this.f117174d & f117163g) == 0;
    }

    public boolean j() {
        return (this.f117174d & f117161e) != 0;
    }

    public boolean l() {
        int i10 = this.f117174d;
        return ((f117165i & i10) == 0 && (i10 & f117162f) == 0) ? false : true;
    }

    public String m() {
        int iIndexOf = this.f117172b.indexOf(58);
        return iIndexOf == -1 ? this.f117172b : this.f117172b.substring(iIndexOf + 1);
    }

    public String n() {
        return this.f117172b;
    }

    public t o(String str) {
        this.f117172b = str;
        this.f117173c = org.jsoup.internal.g.b(str);
        return this;
    }

    public String p() {
        return this.f117171a;
    }

    public t q(String str) {
        this.f117171a = str;
        return this;
    }

    public String r() {
        return this.f117173c;
    }

    public String s() {
        int iIndexOf = this.f117172b.indexOf(58);
        return iIndexOf == -1 ? "" : this.f117172b.substring(0, iIndexOf);
    }

    public boolean t() {
        return (this.f117174d & f117167k) != 0;
    }

    public String toString() {
        return this.f117172b;
    }

    public t u(int i10) {
        this.f117174d = i10 | this.f117174d | f117161e;
        return this;
    }

    void v() {
        this.f117174d |= f117166j;
    }

    o0 w() {
        if (e(f117168l)) {
            return o0.Rcdata;
        }
        if (e(f117169m)) {
            return o0.Rawtext;
        }
        return null;
    }

    public t(String str) {
        this(str, org.jsoup.internal.g.b(str), "http://www.w3.org/1999/xhtml");
    }

    public t(String str, String str2) {
        this(str, org.jsoup.internal.g.b(str), str2);
    }
}