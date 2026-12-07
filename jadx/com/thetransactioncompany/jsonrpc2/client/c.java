package com.thetransactioncompany.jsonrpc2.client;

import java.net.Proxy;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: JSONRPC2SessionOptions.java */
/* JADX INFO: loaded from: classes7.dex */
public class c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f95393m = "application/json";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f95394n = {"application/json", "text/plain"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f95395o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final boolean f95396p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final boolean f95397q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final boolean f95398r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final boolean f95399s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f95400t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f95401u = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final boolean f95402v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final boolean f95403w = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f95404a = "application/json";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f95405b = f95394n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f95406c = f95395o;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f95407d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f95408e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f95409f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f95410g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f95411h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f95412i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Proxy f95413j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f95414k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f95415l = false;

    public void a(boolean z10) {
        this.f95407d = z10;
    }

    public boolean b() {
        return this.f95407d;
    }

    public void c(boolean z10) {
        this.f95414k = z10;
    }

    public boolean d() {
        return this.f95414k;
    }

    public String[] e() {
        return this.f95405b;
    }

    public int f() {
        return this.f95411h;
    }

    public String g() {
        return this.f95406c;
    }

    public Proxy h() {
        return this.f95413j;
    }

    public int i() {
        return this.f95412i;
    }

    public String j() {
        return this.f95404a;
    }

    public void k(boolean z10) {
        this.f95409f = z10;
    }

    public boolean l() {
        return this.f95409f;
    }

    public boolean m(String str) {
        String[] strArr = this.f95405b;
        if (strArr == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        for (String str2 : strArr) {
            if (str.matches("^" + Pattern.quote(str2) + "(\\s|;|$)?.*")) {
                return true;
            }
        }
        return false;
    }

    public void n(boolean z10) {
        this.f95410g = z10;
    }

    public boolean o() {
        return this.f95410g;
    }

    public void p(boolean z10) {
        this.f95408e = z10;
    }

    public boolean q() {
        return this.f95408e;
    }

    public void r(String[] strArr) {
        this.f95405b = strArr;
    }

    public void s(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("The HTTP connect timeout must be zero or positive");
        }
        this.f95411h = i10;
    }

    public void t(String str) {
        this.f95406c = str;
    }

    public void u(Proxy proxy) {
        this.f95413j = proxy;
    }

    public void v(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("The HTTP read timeout must be zero or positive");
        }
        this.f95412i = i10;
    }

    public void w(String str) {
        this.f95404a = str;
    }

    public void x(boolean z10) {
        this.f95415l = z10;
    }

    public boolean y() {
        return this.f95415l;
    }
}