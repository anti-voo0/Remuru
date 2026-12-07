package com.squareup.okhttp.internal;

import com.squareup.okhttp.internal.http.q;
import com.squareup.okhttp.l;
import com.squareup.okhttp.r;
import com.squareup.okhttp.s;
import com.squareup.okhttp.w;
import java.net.MalformedURLException;
import java.net.UnknownHostException;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: Internal.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f94784a = Logger.getLogger(w.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static d f94785b;

    public static void i() {
        new w();
    }

    public abstract void a(r.b bVar, String str);

    public abstract void b(r.b bVar, String str, String str2);

    public abstract void c(l lVar, SSLSocket sSLSocket, boolean z10);

    public abstract q d(com.squareup.okhttp.e eVar);

    public abstract void e(com.squareup.okhttp.e eVar, com.squareup.okhttp.f fVar, boolean z10);

    public abstract boolean f(com.squareup.okhttp.k kVar, com.squareup.okhttp.internal.io.b bVar);

    public abstract com.squareup.okhttp.internal.io.b g(com.squareup.okhttp.k kVar, com.squareup.okhttp.a aVar, q qVar);

    public abstract s h(String str) throws MalformedURLException, UnknownHostException;

    public abstract e j(w wVar);

    public abstract void k(com.squareup.okhttp.k kVar, com.squareup.okhttp.internal.io.b bVar);

    public abstract i l(com.squareup.okhttp.k kVar);

    public abstract void m(w wVar, e eVar);
}