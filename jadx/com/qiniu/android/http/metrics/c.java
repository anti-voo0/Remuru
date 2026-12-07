package com.qiniu.android.http.metrics;

import com.qiniu.android.http.e;
import com.qiniu.android.http.request.f;
import com.qiniu.android.utils.z;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: compiled from: UploadSingleRequestMetrics.java */
/* JADX INFO: loaded from: classes5.dex */
public class c extends a {
    public static final String E = "forsure";
    public static final String F = "maybe";
    private Integer A;
    private String B;
    private Integer C;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f93776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f93777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f93778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private c f93779f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f f93780g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f93781h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f93782i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Date f93785l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Date f93786m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Date f93787n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Date f93788o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Date f93789p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Date f93790q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Date f93791r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Date f93792s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Date f93793t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Date f93794u;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f93799z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f93783j = "customized";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f93784k = "unknown";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f93795v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f93796w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f93797x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f93798y = 0;
    private long D = 0;

    private long l0(Date date, Date date2) {
        return z.d(date, date2);
    }

    public e A() {
        return this.f93781h;
    }

    public Date B() {
        return this.f93794u;
    }

    public Date C() {
        return this.f93793t;
    }

    public Date D() {
        return this.f93790q;
    }

    public Date E() {
        return this.f93789p;
    }

    public String F() {
        return this.f93778e;
    }

    public String G() {
        return this.f93777d;
    }

    public boolean H() {
        String str = this.f93776c;
        return str != null && str.contains("forsure");
    }

    public boolean I() {
        String str = this.f93776c;
        return str != null && str.contains("maybe");
    }

    public Long J() {
        return z.a(Long.valueOf(e().longValue() + f().longValue()), Long.valueOf(d()));
    }

    public void K(String str) {
        this.f93783j = str;
    }

    public void L(String str) {
        this.f93784k = str;
    }

    public void M(c cVar) {
        this.f93779f = cVar;
    }

    public void N(Date date) {
        this.f93788o = date;
    }

    public void O(Date date) {
        this.f93787n = date;
    }

    public void P(long j10) {
        this.f93796w = j10;
    }

    public void Q(long j10) {
        this.f93795v = j10;
    }

    public void R(long j10) {
        this.f93798y = j10;
    }

    public void S(long j10) {
        this.f93797x = j10;
    }

    public void T(Date date) {
        this.f93786m = date;
    }

    public void U(Date date) {
        this.f93785l = date;
    }

    public void V(String str) {
        this.f93776c = str;
    }

    public void W(String str) {
        this.f93782i = str;
    }

    public void X(String str) {
        this.f93799z = str;
    }

    public void Y(Integer num) {
        this.A = num;
    }

    public void Z(String str) {
        this.B = str;
    }

    public void a0(Integer num) {
        this.C = num;
    }

    public void b0(f fVar) {
        if (fVar != null) {
            this.f93780g = fVar.a();
            this.D = (fVar.f93860c != null ? new JSONObject(fVar.f93860c).toString().length() : 0L) + (fVar.f93865h != null ? r6.length : 0L);
        }
    }

    public void c0(Date date) {
        this.f93792s = date;
    }

    public void d0(Date date) {
        this.f93791r = date;
    }

    public Long e() {
        long j10 = this.f93797x + this.f93798y;
        if (j10 < 0) {
            j10 = 0;
        }
        return Long.valueOf(j10);
    }

    public void e0(e eVar) {
        this.f93781h = eVar;
    }

    public Long f() {
        long jM0 = m0();
        long j10 = this.f93795v + this.f93796w;
        if (j10 <= jM0) {
            jM0 = j10;
        }
        return Long.valueOf(jM0);
    }

    public void f0(Date date) {
        this.f93794u = date;
    }

    public String g() {
        return this.f93783j;
    }

    public void g0(Date date) {
        this.f93793t = date;
    }

    public String h() {
        return this.f93784k;
    }

    public void h0(Date date) {
        this.f93790q = date;
    }

    public c i() {
        return this.f93779f;
    }

    public void i0(Date date) {
        this.f93789p = date;
    }

    public Date j() {
        return this.f93788o;
    }

    public void j0(String str) {
        this.f93778e = str;
    }

    public Date k() {
        return this.f93787n;
    }

    public void k0(String str) {
        this.f93777d = str;
    }

    public long l() {
        return this.f93796w;
    }

    public long m() {
        return this.f93795v;
    }

    public long m0() {
        return this.D;
    }

    public long n() {
        return this.f93798y;
    }

    public long n0() {
        return l0(this.f93787n, this.f93788o);
    }

    public long o() {
        return this.f93797x;
    }

    public long o0() {
        return l0(this.f93785l, this.f93786m);
    }

    public Date p() {
        return this.f93786m;
    }

    public long p0() {
        return l0(this.f93791r, this.f93792s);
    }

    public Date q() {
        return this.f93785l;
    }

    public long q0() {
        return l0(this.f93793t, this.f93794u);
    }

    public String r() {
        return this.f93776c;
    }

    public long r0() {
        return l0(this.f93789p, this.f93790q);
    }

    public String s() {
        return this.f93782i;
    }

    public long s0() {
        return l0(this.f93792s, this.f93793t);
    }

    public String t() {
        return this.f93799z;
    }

    public Integer u() {
        return this.A;
    }

    public String v() {
        return this.B;
    }

    public Integer w() {
        return this.C;
    }

    public f x() {
        return this.f93780g;
    }

    public Date y() {
        return this.f93792s;
    }

    public Date z() {
        return this.f93791r;
    }
}