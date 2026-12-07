package com.qiniu.android.http;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.h0;
import okhttp3.o;

/* JADX INFO: compiled from: ProxyConfiguration.java */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f93693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f93694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f93695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f93696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Proxy.Type f93697e;

    /* JADX INFO: compiled from: ProxyConfiguration.java */
    class a implements okhttp3.b {
        a() {
        }

        @Override // okhttp3.b
        public d0 a(h0 h0Var, f0 f0Var) throws IOException {
            d dVar = d.this;
            String strA = o.a(dVar.f93695c, dVar.f93696d);
            d0 d0VarA0 = f0Var.a0();
            d0VarA0.getClass();
            d0.a aVar = new d0.a(d0VarA0);
            aVar.n("Proxy-Authorization", strA);
            aVar.n("Proxy-Connection", "Keep-Alive");
            return aVar.b();
        }
    }

    public d(String str, int i10, String str2, String str3, Proxy.Type type) {
        this.f93693a = str;
        this.f93694b = i10;
        this.f93695c = str2;
        this.f93696d = str3;
        this.f93697e = type;
    }

    public okhttp3.b a() {
        return new a();
    }

    public Proxy b() {
        return new Proxy(this.f93697e, new InetSocketAddress(this.f93693a, this.f93694b));
    }

    public d(String str, int i10) {
        this(str, i10, null, null, Proxy.Type.HTTP);
    }
}