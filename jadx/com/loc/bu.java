package com.loc;

import android.text.TextUtils;
import com.loc.bp;
import java.net.Proxy;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: Request.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class bu {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f91779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f91780e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f91781f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    bp.a f91787o;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f91784l = 20000;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f91785m = 20000;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    Proxy f91786n = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f91776a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f91777b = 20000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f91778c = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f91782g = a.NORMAL;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private b f91783h = b.FIRST_NONDEGRADE;

    /* JADX INFO: compiled from: Request.java */
    public enum a {
        NORMAL(0),
        INTERRUPT_IO(1),
        NEVER(2),
        FIX(3),
        SINGLE(4);


        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f91794f;

        a(int i10) {
            this.f91794f = i10;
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
        private int f91803h;

        b(int i10) {
            this.f91803h = i10;
        }

        public final int a() {
            return this.f91803h;
        }

        public final boolean b() {
            int i10 = this.f91803h;
            return i10 == FIRST_NONDEGRADE.f91803h || i10 == NEVER_GRADE.f91803h || i10 == FIX_NONDEGRADE.f91803h;
        }

        public final boolean c() {
            int i10 = this.f91803h;
            return i10 == DEGRADE_BYERROR.f91803h || i10 == DEGRADE_ONLY.f91803h || i10 == FIX_DEGRADE_BYERROR.f91803h || i10 == FIX_DEGRADE_ONLY.f91803h;
        }

        public final boolean d() {
            int i10 = this.f91803h;
            return i10 == DEGRADE_BYERROR.f91803h || i10 == FIX_DEGRADE_BYERROR.f91803h;
        }

        public final boolean e() {
            return this.f91803h == NEVER_GRADE.f91803h;
        }
    }

    /* JADX INFO: compiled from: Request.java */
    public enum c {
        HTTP(0),
        HTTPS(1);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f91807c;

        c(int i10) {
            this.f91807c = i10;
        }
    }

    private static String a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        try {
            if (map.containsKey("platinfo")) {
                return c(map.get("platinfo"));
            }
            return null;
        } catch (Throwable th) {
            at.a(th, "ht", "pnfh");
            return null;
        }
    }

    private String b(String str) {
        byte[] bArrD = d();
        if (bArrD == null || bArrD.length == 0) {
            return str;
        }
        Map<String, String> mapE = e();
        HashMap<String, String> map = bp.f91696e;
        if (map != null) {
            if (mapE != null) {
                mapE.putAll(map);
            } else {
                mapE = map;
            }
        }
        if (mapE == null) {
            return str;
        }
        String strA = bs.a(mapE);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append("?");
        stringBuffer.append(strA);
        return stringBuffer.toString();
    }

    public abstract Map<String, String> a();

    public abstract String b();

    public String c() {
        return b();
    }

    public String c_() {
        return "";
    }

    public byte[] d() {
        return null;
    }

    public abstract Map<String, String> e();

    protected String g() {
        return "";
    }

    protected boolean h() {
        return this.f91778c;
    }

    final String l() {
        return b(b());
    }

    final String m() {
        return b(c());
    }

    public final int n() {
        return this.f91784l;
    }

    public final Proxy o() {
        return this.f91786n;
    }

    protected final a p() {
        return this.f91782g;
    }

    protected final boolean q() {
        return this.f91776a;
    }

    public final void r() {
        this.f91776a = true;
    }

    protected final boolean s() {
        return this.f91781f;
    }

    public final bp.a t() {
        return this.f91787o;
    }

    protected final b u() {
        return this.f91783h;
    }

    protected final int v() {
        return this.f91777b;
    }

    public final void w() {
        this.f91778c = false;
    }

    protected final String x() {
        return this.f91779d;
    }

    protected final boolean y() {
        return this.f91780e;
    }

    protected final String z() {
        String strC_;
        try {
            strC_ = c_();
        } catch (Throwable th) {
            th = th;
            strC_ = "";
        }
        try {
            return TextUtils.isEmpty(strC_) ? this.f91776a ? c(((bq) this).j()) : a(a()) : strC_;
        } catch (Throwable th2) {
            th = th2;
            at.a(th, "ht", "pnfr");
            return strC_;
        }
    }

    private static String c(String str) {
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
                            if (!TextUtils.isEmpty(str3) && TextUtils.isEmpty(ah.a(strTrim))) {
                                String[] strArrSplit3 = str3.split("=");
                                if (strArrSplit3.length > 1) {
                                    ah.a(strTrim, strArrSplit3[1].trim());
                                }
                            }
                        }
                    }
                }
            }
            return strTrim;
        } catch (Throwable th) {
            at.a(th, "ht", "pnfp");
            return strTrim;
        }
    }

    public final void a(int i10) {
        this.f91784l = i10;
    }

    public final void b(int i10) {
        this.f91785m = i10;
    }

    public final void a(a aVar) {
        this.f91782g = aVar;
    }

    public final void c(int i10) {
        this.f91777b = i10;
    }

    public final void a(b bVar) {
        this.f91783h = bVar;
    }

    public final void a(c cVar) {
        this.f91781f = cVar == c.HTTPS;
    }

    public final void a(String str) {
        this.f91779d = str;
    }

    public final void a(Proxy proxy) {
        this.f91786n = proxy;
    }

    public final void a(boolean z10) {
        this.f91780e = z10;
    }
}