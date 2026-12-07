package com.qiniu.android.storage;

import android.content.Context;
import org.json.JSONArray;

/* JADX INFO: compiled from: GlobalConfiguration.java */
/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static Context f94115t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static String[] f94116u = g("WyIyMjMuNS41LjUiLCAiMTE0LjExNC4xMTQuMTE0IiwgIjEuMS4xLjEiLCAiOC44LjguOCJd");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static String[] f94117v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static String[] f94118w = g("WyJodHRwczovLzIyMy42LjYuNi9kbnMtcXVlcnkiLCAiaHR0cHM6Ly84LjguOC44L2Rucy1xdWVyeSJd");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static String[] f94119x = null;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static String[] f94120y = g("WyJodHRwczovL3d3dy5xaW5pdS5jb20iLCAiaHR0cHM6Ly93d3cuYmFpZHUuY29tIiwgImh0dHBzOi8vd3d3Lmdvb2dsZS5jb20iXQ==");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final g f94121z = new g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f94122a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f94123b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f94124c = 3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f94125d = 120;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f94126e = 600;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.qiniu.android.http.dns.b f94127f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f94128g = com.qiniu.android.utils.z.q() + "/dnsCache/";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f94129h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String[] f94130i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String[] f94131j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f94132k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String[] f94133l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String[] f94134m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f94135n = 10;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f94136o = 300;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f94137p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f94138q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f94139r = true;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f94140s = false;

    private g() {
    }

    public static g d() {
        return f94121z;
    }

    public static String[] g(String str) {
        try {
            JSONArray jSONArray = new JSONArray(new String(com.qiniu.android.utils.x.a(str)));
            int length = jSONArray.length();
            String[] strArr = new String[length];
            for (int i10 = 0; i10 < length; i10++) {
                strArr[i10] = jSONArray.getString(i10);
            }
            return strArr;
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String[] a() {
        String[] strArr = this.f94137p;
        return strArr != null ? strArr : f94120y;
    }

    public String[] b() {
        String[] strArr = this.f94133l;
        return strArr != null ? strArr : f94118w;
    }

    public String[] c() {
        String[] strArr = this.f94134m;
        return strArr != null ? strArr : f94119x;
    }

    public String[] e() {
        String[] strArr = this.f94130i;
        return strArr != null ? strArr : f94116u;
    }

    public String[] f() {
        String[] strArr = this.f94131j;
        return strArr != null ? strArr : f94117v;
    }
}