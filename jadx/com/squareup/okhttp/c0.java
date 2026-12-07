package com.squareup.okhttp;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: Route.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f94686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f94687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InetSocketAddress f94688c;

    public c0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f94686a = aVar;
        this.f94687b = proxy;
        this.f94688c = inetSocketAddress;
    }

    public a a() {
        return this.f94686a;
    }

    public Proxy b() {
        return this.f94687b;
    }

    public InetSocketAddress c() {
        return this.f94688c;
    }

    public boolean d() {
        return this.f94686a.f94620i != null && this.f94687b.type() == Proxy.Type.HTTP;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c0) {
            c0 c0Var = (c0) obj;
            if (this.f94686a.equals(c0Var.f94686a) && this.f94687b.equals(c0Var.f94687b) && this.f94688c.equals(c0Var.f94688c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f94688c.hashCode() + ((this.f94687b.hashCode() + ((this.f94686a.hashCode() + 527) * 31)) * 31);
    }
}