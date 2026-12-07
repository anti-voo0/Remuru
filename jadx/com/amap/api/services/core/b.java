package com.amap.api.services.core;

import com.amap.api.col.s.d3;
import com.amap.api.col.s.m0;
import com.amap.api.col.s.o;
import com.amap.api.col.s.q0;
import org.apache.log4j.Priority;

/* JADX INFO: compiled from: ServiceSettings.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f71951e = "en";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f71952f = "zh-CN";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f71953g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f71954h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static b f71955i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f71956a = "zh-CN";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f71957b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f71958c = 20000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71959d = 20000;

    private b() {
    }

    public static b c() {
        if (f71955i == null) {
            f71955i = new b();
        }
        return f71955i;
    }

    public void a() {
        try {
            o.c();
        } catch (Throwable th) {
            d3.h(th, "ServiceSettings", "destroyInnerAsynThreadPool");
        }
    }

    public int b() {
        return this.f71958c;
    }

    public String d() {
        return this.f71956a;
    }

    public int e() {
        return this.f71957b;
    }

    public int f() {
        return this.f71959d;
    }

    public void g(String str) {
        m0.a(str);
    }

    public void h(int i10) {
        if (i10 < 5000) {
            this.f71958c = 5000;
        } else if (i10 > 30000) {
            this.f71958c = Priority.WARN_INT;
        } else {
            this.f71958c = i10;
        }
    }

    public void i(String str) {
        this.f71956a = str;
    }

    public void j(int i10) {
        this.f71957b = i10;
        q0.a().e(this.f71957b == 2);
    }

    public void k(int i10) {
        if (i10 < 5000) {
            this.f71959d = 5000;
        } else if (i10 > 30000) {
            this.f71959d = Priority.WARN_INT;
        } else {
            this.f71959d = i10;
        }
    }
}