package com.squareup.okhttp;

import androidx.collection.n3;
import com.squareup.okhttp.r;
import java.net.CookieHandler;
import java.net.MalformedURLException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.UnknownHostException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: OkHttpClient.java */
/* JADX INFO: loaded from: classes7.dex */
public class w implements Cloneable {
    private static SSLSocketFactory A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<x> f95276y = com.squareup.okhttp.internal.j.l(x.HTTP_2, x.SPDY_3, x.HTTP_1_1);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List<l> f95277z = com.squareup.okhttp.internal.j.l(l.f95197f, l.f95198g, l.f95199h);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.squareup.okhttp.internal.i f95278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n f95279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Proxy f95280c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<x> f95281d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<l> f95282e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<t> f95283f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<t> f95284g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ProxySelector f95285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CookieHandler f95286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.squareup.okhttp.internal.e f95287j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f95288k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SocketFactory f95289l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private SSLSocketFactory f95290m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private HostnameVerifier f95291n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private g f95292o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f95293p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private k f95294q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private o f95295r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f95296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f95297t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f95298u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f95299v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f95300w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f95301x;

    /* JADX INFO: compiled from: OkHttpClient.java */
    static class a extends com.squareup.okhttp.internal.d {
        a() {
        }

        @Override // com.squareup.okhttp.internal.d
        public void a(r.b bVar, String str) {
            bVar.d(str);
        }

        @Override // com.squareup.okhttp.internal.d
        public void b(r.b bVar, String str, String str2) {
            bVar.e(str, str2);
        }

        @Override // com.squareup.okhttp.internal.d
        public void c(l lVar, SSLSocket sSLSocket, boolean z10) {
            lVar.e(sSLSocket, z10);
        }

        @Override // com.squareup.okhttp.internal.d
        public com.squareup.okhttp.internal.http.q d(e eVar) {
            return eVar.f94714e.f95097b;
        }

        @Override // com.squareup.okhttp.internal.d
        public void e(e eVar, f fVar, boolean z10) {
            eVar.f(fVar, z10);
        }

        @Override // com.squareup.okhttp.internal.d
        public boolean f(k kVar, com.squareup.okhttp.internal.io.b bVar) {
            return kVar.b(bVar);
        }

        @Override // com.squareup.okhttp.internal.d
        public com.squareup.okhttp.internal.io.b g(k kVar, com.squareup.okhttp.a aVar, com.squareup.okhttp.internal.http.q qVar) {
            return kVar.d(aVar, qVar);
        }

        @Override // com.squareup.okhttp.internal.d
        public s h(String str) throws MalformedURLException, UnknownHostException {
            return s.t(str);
        }

        @Override // com.squareup.okhttp.internal.d
        public com.squareup.okhttp.internal.e j(w wVar) {
            return wVar.A();
        }

        @Override // com.squareup.okhttp.internal.d
        public void k(k kVar, com.squareup.okhttp.internal.io.b bVar) {
            kVar.l(bVar);
        }

        @Override // com.squareup.okhttp.internal.d
        public com.squareup.okhttp.internal.i l(k kVar) {
            return kVar.f95194f;
        }

        @Override // com.squareup.okhttp.internal.d
        public void m(w wVar, com.squareup.okhttp.internal.e eVar) {
            wVar.S(eVar);
        }
    }

    static {
        com.squareup.okhttp.internal.d.f94785b = new a();
    }

    public w() {
        this.f95283f = new ArrayList();
        this.f95284g = new ArrayList();
        this.f95296s = true;
        this.f95297t = true;
        this.f95298u = true;
        this.f95299v = 10000;
        this.f95300w = 10000;
        this.f95301x = 10000;
        this.f95278a = new com.squareup.okhttp.internal.i();
        this.f95279b = new n();
    }

    private synchronized SSLSocketFactory k() {
        if (A == null) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, null);
                A = sSLContext.getSocketFactory();
            } catch (GeneralSecurityException unused) {
                throw new AssertionError();
            }
        }
        return A;
    }

    com.squareup.okhttp.internal.e A() {
        return this.f95287j;
    }

    public List<t> B() {
        return this.f95284g;
    }

    public e C(y yVar) {
        return new e(this, yVar);
    }

    com.squareup.okhttp.internal.i D() {
        return this.f95278a;
    }

    public w E(b bVar) {
        this.f95293p = bVar;
        return this;
    }

    public w G(c cVar) {
        this.f95288k = cVar;
        this.f95287j = null;
        return this;
    }

    public w H(g gVar) {
        this.f95292o = gVar;
        return this;
    }

    public void J(long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > n3.f6103c) {
            throw new IllegalArgumentException("Timeout too large.");
        }
        if (millis == 0 && j10 > 0) {
            throw new IllegalArgumentException("Timeout too small.");
        }
        this.f95299v = (int) millis;
    }

    public w K(k kVar) {
        this.f95294q = kVar;
        return this;
    }

    public w L(List<l> list) {
        this.f95282e = com.squareup.okhttp.internal.j.k(list);
        return this;
    }

    public w M(CookieHandler cookieHandler) {
        this.f95286i = cookieHandler;
        return this;
    }

    public w N(n nVar) {
        if (nVar == null) {
            throw new IllegalArgumentException("dispatcher == null");
        }
        this.f95279b = nVar;
        return this;
    }

    public w O(o oVar) {
        this.f95295r = oVar;
        return this;
    }

    public void P(boolean z10) {
        this.f95297t = z10;
    }

    public w Q(boolean z10) {
        this.f95296s = z10;
        return this;
    }

    public w R(HostnameVerifier hostnameVerifier) {
        this.f95291n = hostnameVerifier;
        return this;
    }

    void S(com.squareup.okhttp.internal.e eVar) {
        this.f95287j = eVar;
        this.f95288k = null;
    }

    public w T(List<x> list) {
        List listK = com.squareup.okhttp.internal.j.k(list);
        if (!listK.contains(x.HTTP_1_1)) {
            throw new IllegalArgumentException("protocols doesn't contain http/1.1: " + listK);
        }
        if (listK.contains(x.HTTP_1_0)) {
            throw new IllegalArgumentException("protocols must not contain http/1.0: " + listK);
        }
        if (listK.contains(null)) {
            throw new IllegalArgumentException("protocols must not contain null");
        }
        this.f95281d = com.squareup.okhttp.internal.j.k(listK);
        return this;
    }

    public w U(Proxy proxy) {
        this.f95280c = proxy;
        return this;
    }

    public w V(ProxySelector proxySelector) {
        this.f95285h = proxySelector;
        return this;
    }

    public void W(long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > n3.f6103c) {
            throw new IllegalArgumentException("Timeout too large.");
        }
        if (millis == 0 && j10 > 0) {
            throw new IllegalArgumentException("Timeout too small.");
        }
        this.f95300w = (int) millis;
    }

    public void X(boolean z10) {
        this.f95298u = z10;
    }

    public w Y(SocketFactory socketFactory) {
        this.f95289l = socketFactory;
        return this;
    }

    public w Z(SSLSocketFactory sSLSocketFactory) {
        this.f95290m = sSLSocketFactory;
        return this;
    }

    public w a(Object obj) {
        l().a(obj);
        return this;
    }

    public void a0(long j10, TimeUnit timeUnit) {
        if (j10 < 0) {
            throw new IllegalArgumentException("timeout < 0");
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        long millis = timeUnit.toMillis(j10);
        if (millis > n3.f6103c) {
            throw new IllegalArgumentException("Timeout too large.");
        }
        if (millis == 0 && j10 > 0) {
            throw new IllegalArgumentException("Timeout too small.");
        }
        this.f95301x = (int) millis;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public w clone() {
        return new w(this);
    }

    w c() {
        w wVar = new w(this);
        if (wVar.f95285h == null) {
            wVar.f95285h = ProxySelector.getDefault();
        }
        if (wVar.f95286i == null) {
            wVar.f95286i = CookieHandler.getDefault();
        }
        if (wVar.f95289l == null) {
            wVar.f95289l = SocketFactory.getDefault();
        }
        if (wVar.f95290m == null) {
            wVar.f95290m = k();
        }
        if (wVar.f95291n == null) {
            wVar.f95291n = com.squareup.okhttp.internal.tls.b.f95182a;
        }
        if (wVar.f95292o == null) {
            wVar.f95292o = g.f94722b;
        }
        if (wVar.f95293p == null) {
            wVar.f95293p = com.squareup.okhttp.internal.http.a.f95027a;
        }
        if (wVar.f95294q == null) {
            wVar.f95294q = k.f();
        }
        if (wVar.f95281d == null) {
            wVar.f95281d = f95276y;
        }
        if (wVar.f95282e == null) {
            wVar.f95282e = f95277z;
        }
        if (wVar.f95295r == null) {
            wVar.f95295r = o.f95214a;
        }
        return wVar;
    }

    public b d() {
        return this.f95293p;
    }

    public c e() {
        return this.f95288k;
    }

    public g f() {
        return this.f95292o;
    }

    public int g() {
        return this.f95299v;
    }

    public k h() {
        return this.f95294q;
    }

    public List<l> i() {
        return this.f95282e;
    }

    public CookieHandler j() {
        return this.f95286i;
    }

    public n l() {
        return this.f95279b;
    }

    public o m() {
        return this.f95295r;
    }

    public boolean n() {
        return this.f95297t;
    }

    public boolean o() {
        return this.f95296s;
    }

    public HostnameVerifier p() {
        return this.f95291n;
    }

    public List<x> q() {
        return this.f95281d;
    }

    public Proxy r() {
        return this.f95280c;
    }

    public ProxySelector s() {
        return this.f95285h;
    }

    public int t() {
        return this.f95300w;
    }

    public boolean u() {
        return this.f95298u;
    }

    public SocketFactory v() {
        return this.f95289l;
    }

    public SSLSocketFactory w() {
        return this.f95290m;
    }

    public int x() {
        return this.f95301x;
    }

    public List<t> y() {
        return this.f95283f;
    }

    private w(w wVar) {
        ArrayList arrayList = new ArrayList();
        this.f95283f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f95284g = arrayList2;
        this.f95296s = true;
        this.f95297t = true;
        this.f95298u = true;
        this.f95299v = 10000;
        this.f95300w = 10000;
        this.f95301x = 10000;
        this.f95278a = wVar.f95278a;
        this.f95279b = wVar.f95279b;
        this.f95280c = wVar.f95280c;
        this.f95281d = wVar.f95281d;
        this.f95282e = wVar.f95282e;
        arrayList.addAll(wVar.f95283f);
        arrayList2.addAll(wVar.f95284g);
        this.f95285h = wVar.f95285h;
        this.f95286i = wVar.f95286i;
        c cVar = wVar.f95288k;
        this.f95288k = cVar;
        this.f95287j = cVar != null ? cVar.f94652a : wVar.f95287j;
        this.f95289l = wVar.f95289l;
        this.f95290m = wVar.f95290m;
        this.f95291n = wVar.f95291n;
        this.f95292o = wVar.f95292o;
        this.f95293p = wVar.f95293p;
        this.f95294q = wVar.f95294q;
        this.f95295r = wVar.f95295r;
        this.f95296s = wVar.f95296s;
        this.f95297t = wVar.f95297t;
        this.f95298u = wVar.f95298u;
        this.f95299v = wVar.f95299v;
        this.f95300w = wVar.f95300w;
        this.f95301x = wVar.f95301x;
    }
}