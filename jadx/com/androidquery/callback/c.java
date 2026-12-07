package com.androidquery.callback;

import java.io.Closeable;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HttpContext;

/* JADX INFO: compiled from: AjaxStatus.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f72805s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f72806t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f72807u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f72808v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f72809w = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f72810x = -101;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f72811y = -102;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f72812z = -103;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f72813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f72814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f72815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f72816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private File f72817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Date f72818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f72819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DefaultHttpClient f72820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f72821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f72822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f72823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f72824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f72825m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f72826n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f72827o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private HttpContext f72828p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Header[] f72829q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Closeable f72830r;

    public c() {
        this.f72813a = 200;
        this.f72814b = "OK";
        this.f72818f = new Date();
        this.f72822j = 1;
        this.f72823k = System.currentTimeMillis();
    }

    public Date A() {
        return this.f72818f;
    }

    protected c B(Header[] headerArr) {
        this.f72829q = headerArr;
        return this;
    }

    public c C() {
        this.f72825m = true;
        return this;
    }

    public c D(String str) {
        this.f72814b = str;
        return this;
    }

    protected c E(boolean z10) {
        this.f72826n = z10;
        return this;
    }

    protected c F(String str) {
        this.f72815c = str;
        return this;
    }

    protected c G(boolean z10) {
        this.f72819g = z10;
        return this;
    }

    protected c H() {
        this.f72821i = System.currentTimeMillis() - this.f72823k;
        this.f72824l = false;
        b();
        return this;
    }

    protected c I(int i10) {
        this.f72822j = i10;
        return this;
    }

    protected c J(Date date) {
        this.f72818f = date;
        return this;
    }

    protected c a(DefaultHttpClient defaultHttpClient) {
        this.f72820h = defaultHttpClient;
        return this;
    }

    public void b() {
        com.androidquery.util.a.f(this.f72830r);
        this.f72830r = null;
    }

    protected void c(Closeable closeable) {
        this.f72830r = closeable;
    }

    public c d(int i10) {
        this.f72813a = i10;
        return this;
    }

    protected c e(HttpContext httpContext) {
        this.f72828p = httpContext;
        return this;
    }

    protected c f(byte[] bArr) {
        this.f72816d = bArr;
        return this;
    }

    public c g() {
        this.f72821i = System.currentTimeMillis() - this.f72823k;
        this.f72824l = true;
        this.f72826n = false;
        return this;
    }

    protected c h(String str) {
        this.f72827o = str;
        return this;
    }

    public boolean i(long j10) {
        return System.currentTimeMillis() - this.f72818f.getTime() > j10 && z() != 1;
    }

    protected c j(File file) {
        this.f72817e = file;
        return this;
    }

    public DefaultHttpClient k() {
        return this.f72820h;
    }

    public int l() {
        return this.f72813a;
    }

    public List<Cookie> m() {
        HttpContext httpContext = this.f72828p;
        if (httpContext == null) {
            return Collections.EMPTY_LIST;
        }
        CookieStore cookieStore = (CookieStore) httpContext.getAttribute("http.cookie-store");
        return cookieStore == null ? Collections.EMPTY_LIST : cookieStore.getCookies();
    }

    protected byte[] n() {
        return this.f72816d;
    }

    protected boolean o() {
        return this.f72824l;
    }

    public long p() {
        return this.f72821i;
    }

    public String q() {
        return this.f72827o;
    }

    protected File r() {
        return this.f72817e;
    }

    public String s(String str) {
        if (this.f72829q == null) {
            return null;
        }
        int i10 = 0;
        while (true) {
            Header[] headerArr = this.f72829q;
            if (i10 >= headerArr.length) {
                return null;
            }
            if (str.equalsIgnoreCase(headerArr[i10].getName())) {
                return this.f72829q[i10].getValue();
            }
            i10++;
        }
    }

    public List<Header> t() {
        Header[] headerArr = this.f72829q;
        return headerArr == null ? Collections.EMPTY_LIST : Arrays.asList(headerArr);
    }

    protected boolean u() {
        return this.f72825m;
    }

    public String v() {
        return this.f72814b;
    }

    protected boolean w() {
        return this.f72826n;
    }

    public String x() {
        return this.f72815c;
    }

    public boolean y() {
        return this.f72819g;
    }

    public int z() {
        return this.f72822j;
    }

    public c(int i10, String str) {
        this.f72813a = 200;
        this.f72814b = "OK";
        this.f72818f = new Date();
        this.f72822j = 1;
        this.f72823k = System.currentTimeMillis();
        this.f72813a = i10;
        this.f72814b = str;
    }
}