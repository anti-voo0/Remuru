package com.squareup.okhttp;

import com.squareup.okhttp.s;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: Address.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final s f94612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f94613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final SocketFactory f94614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f94615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<x> f94616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<l> f94617f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final ProxySelector f94618g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Proxy f94619h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final SSLSocketFactory f94620i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final HostnameVerifier f94621j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final g f94622k;

    public a(String str, int i10, o oVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, g gVar, b bVar, Proxy proxy, List<x> list, List<l> list2, ProxySelector proxySelector) {
        s.b bVar2 = new s.b();
        bVar2.J(sSLSocketFactory != null ? "https" : "http");
        bVar2.r(str);
        bVar2.z(i10);
        this.f94612a = bVar2.e();
        if (oVar == null) {
            throw new IllegalArgumentException("dns == null");
        }
        this.f94613b = oVar;
        if (socketFactory == null) {
            throw new IllegalArgumentException("socketFactory == null");
        }
        this.f94614c = socketFactory;
        if (bVar == null) {
            throw new IllegalArgumentException("authenticator == null");
        }
        this.f94615d = bVar;
        if (list == null) {
            throw new IllegalArgumentException("protocols == null");
        }
        this.f94616e = com.squareup.okhttp.internal.j.k(list);
        if (list2 == null) {
            throw new IllegalArgumentException("connectionSpecs == null");
        }
        this.f94617f = com.squareup.okhttp.internal.j.k(list2);
        if (proxySelector == null) {
            throw new IllegalArgumentException("proxySelector == null");
        }
        this.f94618g = proxySelector;
        this.f94619h = proxy;
        this.f94620i = sSLSocketFactory;
        this.f94621j = hostnameVerifier;
        this.f94622k = gVar;
    }

    public b a() {
        return this.f94615d;
    }

    public g b() {
        return this.f94622k;
    }

    public List<l> c() {
        return this.f94617f;
    }

    public o d() {
        return this.f94613b;
    }

    public HostnameVerifier e() {
        return this.f94621j;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f94612a.equals(aVar.f94612a) && this.f94613b.equals(aVar.f94613b) && this.f94615d.equals(aVar.f94615d) && this.f94616e.equals(aVar.f94616e) && this.f94617f.equals(aVar.f94617f) && this.f94618g.equals(aVar.f94618g) && com.squareup.okhttp.internal.j.i(this.f94619h, aVar.f94619h) && com.squareup.okhttp.internal.j.i(this.f94620i, aVar.f94620i) && com.squareup.okhttp.internal.j.i(this.f94621j, aVar.f94621j) && com.squareup.okhttp.internal.j.i(this.f94622k, aVar.f94622k)) {
                return true;
            }
        }
        return false;
    }

    public List<x> f() {
        return this.f94616e;
    }

    public Proxy g() {
        return this.f94619h;
    }

    public ProxySelector h() {
        return this.f94618g;
    }

    public int hashCode() {
        int iHashCode = (this.f94618g.hashCode() + ((this.f94617f.hashCode() + ((this.f94616e.hashCode() + ((this.f94615d.hashCode() + ((this.f94613b.hashCode() + ((this.f94612a.hashCode() + 527) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Proxy proxy = this.f94619h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f94620i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f94621j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        g gVar = this.f94622k;
        return iHashCode4 + (gVar != null ? gVar.hashCode() : 0);
    }

    public SocketFactory i() {
        return this.f94614c;
    }

    public SSLSocketFactory j() {
        return this.f94620i;
    }

    @Deprecated
    public String k() {
        return this.f94612a.u();
    }

    @Deprecated
    public int l() {
        return this.f94612a.H();
    }

    public s m() {
        return this.f94612a;
    }
}