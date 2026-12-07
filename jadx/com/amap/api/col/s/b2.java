package com.amap.api.col.s;

import android.text.TextUtils;
import com.amap.api.col.s.v1;
import java.net.Proxy;
import java.util.Map;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    v1.a f70919d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f70923h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f70924i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f70925j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f70916a = 20000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f70917b = 20000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Proxy f70918c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f70920e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f70921f = 20000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f70922g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private a f70926k = a.NORMAL;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f70927l = b.FIRST_NONDEGRADE;

    /* JADX INFO: compiled from: Request.java */
    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f70934f;

        a(int i10) {
            this.f70934f = i10;
        }
    }

    /* JADX INFO: compiled from: Request.java */
    public enum b {
        FIRST_NONDEGRADE(0),
        NEVER_GRADE(1),
        DEGRADE_BYERROR(2),
        DEGRADE_ONLY(3),
        FIX_NONDEGRADE(4),
        FIX_DEGRADE_BYERROR(5),
        FIX_DEGRADE_ONLY(6);


        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f70943h;

        b(int i10) {
            this.f70943h = i10;
        }

        public final int a() {
            return this.f70943h;
        }

        public final boolean b() {
            int i10 = this.f70943h;
            return i10 == FIRST_NONDEGRADE.f70943h || i10 == NEVER_GRADE.f70943h || i10 == FIX_NONDEGRADE.f70943h;
        }

        public final boolean c() {
            int i10 = this.f70943h;
            return i10 == DEGRADE_BYERROR.f70943h || i10 == DEGRADE_ONLY.f70943h || i10 == FIX_DEGRADE_BYERROR.f70943h || i10 == FIX_DEGRADE_ONLY.f70943h;
        }

        public final boolean d() {
            int i10 = this.f70943h;
            return i10 == DEGRADE_BYERROR.f70943h || i10 == FIX_DEGRADE_BYERROR.f70943h;
        }

        public final boolean e() {
            return this.f70943h == NEVER_GRADE.f70943h;
        }
    }

    /* JADX INFO: compiled from: Request.java */
    public enum c {
        HTTP(0),
        HTTPS(1);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f70947c;

        c(int i10) {
            this.f70947c = i10;
        }
    }

    private String b(String str) {
        Map<String, String> mapN;
        byte[] bArrP = p();
        if (bArrP == null || bArrP.length == 0 || (mapN = n()) == null) {
            return str;
        }
        String strF = y1.f(mapN);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("?");
        stringBuffer.append(strF);
        return stringBuffer.toString();
    }

    private static String c(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return h(map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            f1.e(th, "ht", "pnfh");
            return null;
        }
    }

    private static String h(String str) {
        String str2;
        String strTrim = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("&");
                if (strArrSplit.length > 1) {
                    int length = strArrSplit.length;
                    int i10 = 0;
                    String str3 = "";
                    while (true) {
                        if (i10 >= length) {
                            str2 = "";
                            break;
                        }
                        str2 = strArrSplit[i10];
                        if (str2.contains("sdkversion")) {
                            str3 = str2;
                        }
                        if (str2.contains("product")) {
                            break;
                        }
                        i10++;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit2 = str2.split("=");
                        if (strArrSplit2.length > 1) {
                            strTrim = strArrSplit2[1].trim();
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(e1.a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    e1.b(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
            return strTrim;
        } catch (Throwable th) {
            f1.e(th, "ht", "pnfp");
            return strTrim;
        }
    }

    public final void A() {
        this.f70922g = false;
    }

    protected final String B() {
        return this.f70923h;
    }

    protected final boolean C() {
        return this.f70924i;
    }

    protected final String D() {
        String strK;
        try {
            strK = k();
        } catch (Throwable th) {
            th = th;
            strK = "";
        }
        try {
            return TextUtils.isEmpty(strK) ? this.f70920e ? h(((w1) this).G()) : c(o()) : strK;
        } catch (Throwable th2) {
            th = th2;
            f1.e(th, "ht", "pnfr");
            return strK;
        }
    }

    public String a() {
        return q();
    }

    public final void d(int i10) {
        this.f70916a = i10;
    }

    public final void e(a aVar) {
        this.f70926k = aVar;
    }

    public final void f(b bVar) {
        this.f70927l = bVar;
    }

    public final void g(c cVar) {
        this.f70925j = cVar == c.HTTPS;
    }

    public final void i(int i10) {
        this.f70917b = i10;
    }

    protected boolean j() {
        return this.f70922g;
    }

    public String k() {
        return "";
    }

    public final void l(int i10) {
        this.f70921f = i10;
    }

    public final void m(String str) {
        this.f70923h = str;
    }

    public abstract Map<String, String> n();

    public abstract Map<String, String> o();

    public byte[] p() {
        return null;
    }

    public abstract String q();

    protected String r() {
        return "";
    }

    final String s() {
        return b(q());
    }

    final String t() {
        return b(a());
    }

    protected final a u() {
        return this.f70926k;
    }

    protected final boolean v() {
        return this.f70920e;
    }

    public final void w() {
        this.f70920e = true;
    }

    protected final boolean x() {
        return this.f70925j;
    }

    protected final b y() {
        return this.f70927l;
    }

    protected final int z() {
        return this.f70921f;
    }
}