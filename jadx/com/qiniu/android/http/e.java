package com.qiniu.android.http;

import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ResponseInfo.java */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final int A = 10000;
    public static final int B = -1001;
    public static final int C = -1003;
    public static final int D = -1004;
    public static final int E = -1005;
    public static final int F = -1200;
    public static final int G = 100;
    public static final int H = -1009;
    public static final int I = -1015;

    @Deprecated
    public static final int J = -1015;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    public static final int f93743m = 200;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f93744n = 200;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f93745o = -10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Deprecated
    public static final int f93746p = -9;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f93747q = -9;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f93748r = -8;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f93749s = -7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f93750t = -6;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f93751u = -5;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f93752v = -4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f93753w = -3;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f93754x = -2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f93755y = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Deprecated
    public static final int f93756z = -406;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f93757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f93758b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f93759c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f93760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f93761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f93762f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f93763g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f93764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f93765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f93766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Map<String, String> f93767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final JSONObject f93768l;

    private e(JSONObject jSONObject, Map<String, String> map, String str, int i10, String str2, String str3, String str4, String str5, String str6) {
        String string;
        this.f93768l = jSONObject;
        this.f93767k = map;
        this.f93758b = str;
        this.f93757a = i10;
        this.f93760d = str2 == null ? "" : str2;
        this.f93761e = str3;
        this.f93762f = str4;
        this.f93764h = str5;
        this.f93765i = g.d().f93770a;
        this.f93766j = System.currentTimeMillis() / 1000;
        if (str6 != null || s()) {
            this.f93763g = str6;
            return;
        }
        if (jSONObject != null) {
            try {
                string = jSONObject.getString("error");
            } catch (JSONException unused) {
                string = null;
            }
        } else {
            string = null;
        }
        this.f93763g = string;
    }

    public static e C(String str) {
        return i(-1, str);
    }

    @Deprecated
    public static e D(String str) {
        return i(-9, str);
    }

    public static e E(String str) {
        return i(-1015, str);
    }

    public static e F(String str) {
        return i(-9, str);
    }

    public static e G() {
        return new e(null, null, null, 200, "inter:reqid", "inter:xlog", "inter:xvia", null, null);
    }

    public static e H(String str) {
        return i(-10, str);
    }

    public static e I(String str) {
        if (str == null) {
            str = "data size is 0";
        }
        return i(-6, str);
    }

    public static e b() {
        return i(-2, "cancelled by user");
    }

    public static e g(com.qiniu.android.http.request.f fVar, int i10, Map<String, String> map, JSONObject jSONObject, String str) {
        return h(fVar, null, i10, map, jSONObject, str);
    }

    public static e h(com.qiniu.android.http.request.f fVar, String str, int i10, Map<String, String> map, JSONObject jSONObject, String str2) {
        String str3;
        String str4;
        String str5;
        String str6 = null;
        String strB = fVar != null ? fVar.b() : null;
        if (map != null) {
            String str7 = map.get("x-reqid");
            String str8 = map.get("x-log");
            if (map.get("x-via") != null) {
                str6 = map.get("x-via");
            } else if (map.get("x-px") != null) {
                str6 = map.get("x-px");
            } else if (map.get("fw-via") != null) {
                str6 = map.get("fw-via");
            }
            str5 = str6;
            str3 = str7;
            str4 = str8;
        } else {
            str3 = null;
            str4 = null;
            str5 = null;
        }
        return new e(jSONObject, map, str, i10, str3, str4, str5, strB, str2);
    }

    public static e i(int i10, String str) {
        return new e(null, null, "", i10, null, null, null, null, str);
    }

    public static e j(Exception exc) {
        return i(-3, exc != null ? exc.getMessage() : null);
    }

    public static e l(String str) {
        return i(-4, str);
    }

    public static e m(String str) {
        return i(-5, str);
    }

    private boolean t() {
        return !r();
    }

    public static boolean v(int i10) {
        return i10 == -1 || i10 == -1003 || i10 == -1004 || i10 == -1001 || i10 == -1005;
    }

    public static e y(String str) {
        return i(-7, str);
    }

    public static e z(String str) {
        return i(-8, str);
    }

    public boolean A() {
        int i10;
        if (n()) {
            return false;
        }
        if (B() || (i10 = this.f93757a) == 406) {
            return true;
        }
        return (i10 == 200 && this.f93763g != null) || r();
    }

    public boolean B() {
        return q() || u();
    }

    public boolean a() {
        return this.f93757a > 99 || n();
    }

    public e c() {
        String str;
        String str2;
        return (this.f93757a == 200 && (str = this.f93760d) == null && (str2 = this.f93761e) == null) ? new e(null, this.f93767k, this.f93758b, -8, str, str2, this.f93762f, this.f93764h, "this is a malicious response") : this;
    }

    public boolean d() {
        int i10;
        if (r()) {
            return true;
        }
        return (x() || n() || (i10 = this.f93757a) == 100 || (i10 > 300 && i10 < 500 && i10 != 406) || i10 == 501 || i10 == 502 || i10 == 503 || i10 == 571 || i10 == 573 || i10 == 579 || i10 == 599 || i10 == 608 || i10 == 612 || i10 == 614 || i10 == 616 || i10 == 619 || i10 == 630 || i10 == 631 || i10 == 640 || i10 == 701 || (i10 < -1 && i10 > -1000)) ? false : true;
    }

    public boolean e() {
        int i10;
        if (r() || x()) {
            return true;
        }
        if (n() || (i10 = this.f93757a) == 100) {
            return false;
        }
        if ((i10 > 300 && i10 < 500 && i10 != 406) || i10 == 501 || i10 == 573 || i10 == 579 || i10 == 608 || i10 == 612 || i10 == 614 || i10 == 616 || i10 == 619 || i10 == 630 || i10 == 631 || i10 == 640 || i10 == 701) {
            return false;
        }
        return i10 >= -1 || i10 <= -1000;
    }

    public boolean f() {
        int i10;
        if (r() || o() || x()) {
            return true;
        }
        if (n() || (i10 = this.f93757a) == 100) {
            return false;
        }
        if (i10 > 300 && i10 < 400) {
            return false;
        }
        if ((i10 > 400 && i10 < 500 && i10 != 406) || i10 == 501 || i10 == 573 || i10 == 608 || i10 == 612 || i10 == 614 || i10 == 616 || i10 == 619 || i10 == 630 || i10 == 631 || i10 == 640) {
            return false;
        }
        return i10 >= -1 || i10 <= -1000;
    }

    public boolean k() {
        String str = this.f93760d;
        return str != null && str.length() > 0;
    }

    public boolean n() {
        return this.f93757a == -2;
    }

    public boolean o() {
        String str;
        int i10 = this.f93757a;
        if (i10 != 701) {
            return i10 == 612 && (str = this.f93763g) != null && str.contains("no such uploadId");
        }
        return true;
    }

    public boolean p() {
        int i10;
        return x() || (i10 = this.f93757a) == 502 || i10 == 503 || i10 == 504 || i10 == 599;
    }

    public boolean q() {
        int i10 = this.f93757a;
        return i10 == -1 || i10 == -1009;
    }

    public boolean r() {
        int i10 = this.f93757a;
        if (i10 != -8) {
            return i10 > 0 && !k() && this.f93761e == null;
        }
        return true;
    }

    public boolean s() {
        if (this.f93757a == 200 && this.f93763g == null) {
            return k() || this.f93761e != null;
        }
        return false;
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "{ver:%s,ResponseInfo:%s,status:%d, reqId:%s, xlog:%s, xvia:%s, host:%s, time:%d,error:%s}", "8.8.0", this.f93765i, Integer.valueOf(this.f93757a), this.f93760d, this.f93761e, this.f93762f, this.f93764h, Long.valueOf(this.f93766j), this.f93763g);
    }

    public boolean u() {
        int i10 = this.f93757a;
        return (i10 >= 500 && i10 < 600 && i10 != 579) || i10 == 996;
    }

    public boolean w() {
        return this.f93757a == -1200;
    }

    public boolean x() {
        String str = this.f93763g;
        if (str == null) {
            return false;
        }
        return str.contains("transfer acceleration is not configured on this bucket");
    }
}