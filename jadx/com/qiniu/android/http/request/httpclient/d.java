package com.qiniu.android.http.request.httpclient;

import com.qiniu.android.http.CancellationHandler;
import com.qiniu.android.http.dns.l;
import com.qiniu.android.http.request.c;
import com.qiniu.android.http.request.f;
import com.qiniu.android.storage.g;
import com.qiniu.android.utils.w;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;
import okhttp3.b0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;
import okhttp3.j;
import okhttp3.k;
import okhttp3.q;
import okhttp3.r;
import okhttp3.t;
import okhttp3.u;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: compiled from: SystemHttpClient.java */
/* JADX INFO: loaded from: classes5.dex */
public class d extends com.qiniu.android.http.request.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static k f93960m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f93962a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.qiniu.android.http.request.e f93963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f f93964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b0 f93965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private okhttp3.e f93966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.qiniu.android.http.metrics.c f93967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c.InterfaceC1012c f93968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c.a f93969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f93956i = "Content-Type";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f93957j = "application/octet-stream";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f93958k = "application/json";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f93959l = "application/x-www-form-urlencoded";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final b0 f93961n = new b0();

    /* JADX INFO: compiled from: SystemHttpClient.java */
    class a implements okhttp3.f {

        /* JADX INFO: renamed from: com.qiniu.android.http.request.httpclient.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SystemHttpClient.java */
        class RunnableC1015a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f0 f93971a;

            RunnableC1015a(f0 f0Var) {
                this.f93971a = f0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                d dVar = d.this;
                dVar.s(dVar.f93964c, this.f93971a, d.this.f93969h);
            }
        }

        a() {
        }

        @Override // okhttp3.f
        public void d(okhttp3.e eVar, IOException iOException) {
            iOException.printStackTrace();
            String message = iOException.getMessage();
            int iQ = d.this.q(iOException);
            if (eVar.g1()) {
                iQ = -2;
                message = "user cancelled";
            }
            d dVar = d.this;
            dVar.r(dVar.f93964c, iQ, message, d.this.f93969h);
        }

        @Override // okhttp3.f
        public void e(okhttp3.e eVar, f0 f0Var) throws IOException {
            com.qiniu.android.utils.b.e(new RunnableC1015a(f0Var));
        }
    }

    /* JADX INFO: compiled from: SystemHttpClient.java */
    class b implements q {
        b() {
        }

        @Override // okhttp3.q
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            if (d.this.f93963b == null || !str.equals(d.this.f93963b.a())) {
                return new l().a(str);
            }
            InetAddress inetAddressC = d.this.f93963b.c();
            if (inetAddressC == null) {
                return new l().a(str);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(inetAddressC);
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: SystemHttpClient.java */
    class c implements com.qiniu.android.http.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.InterfaceC1012c f93974a;

        c(c.InterfaceC1012c interfaceC1012c) {
            this.f93974a = interfaceC1012c;
        }

        @Override // com.qiniu.android.http.c
        public void a(long j10, long j11) {
            c.InterfaceC1012c interfaceC1012c = this.f93974a;
            if (interfaceC1012c != null) {
                interfaceC1012c.a(j10, j11);
            }
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.http.request.httpclient.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemHttpClient.java */
    class C1016d extends r {
        C1016d() {
        }

        @Override // okhttp3.r
        public void B(okhttp3.e eVar, t tVar) {
            d.this.f93967f.i0(new Date());
        }

        @Override // okhttp3.r
        public void C(okhttp3.e eVar) {
            d.this.f93967f.N(new Date());
        }

        @Override // okhttp3.r
        public void d(okhttp3.e eVar) {
            d.this.f93967f.a();
        }

        @Override // okhttp3.r
        public void e(okhttp3.e eVar, IOException iOException) {
            d.this.f93967f.a();
        }

        @Override // okhttp3.r
        public void f(okhttp3.e eVar) {
        }

        @Override // okhttp3.r
        public void h(okhttp3.e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, c0 c0Var) {
            d.this.f93967f.h0(new Date());
        }

        @Override // okhttp3.r
        public void i(okhttp3.e eVar, InetSocketAddress inetSocketAddress, Proxy proxy, c0 c0Var, IOException iOException) {
            d.this.f93967f.N(new Date());
        }

        @Override // okhttp3.r
        public void j(okhttp3.e eVar, InetSocketAddress inetSocketAddress, Proxy proxy) {
            d.this.f93967f.O(new Date());
            if (inetSocketAddress == null || inetSocketAddress.getAddress() == null) {
                return;
            }
            d.this.f93967f.Z(inetSocketAddress.getAddress().getHostAddress());
            d.this.f93967f.a0(Integer.valueOf(inetSocketAddress.getPort()));
        }

        @Override // okhttp3.r
        public void k(okhttp3.e eVar, j jVar) {
        }

        @Override // okhttp3.r
        public void l(okhttp3.e eVar, j jVar) {
        }

        @Override // okhttp3.r
        public void m(okhttp3.e eVar, String str, List<InetAddress> list) {
            d.this.f93967f.T(new Date());
        }

        @Override // okhttp3.r
        public void n(okhttp3.e eVar, String str) {
            d.this.f93967f.U(new Date());
        }

        @Override // okhttp3.r
        public void q(okhttp3.e eVar, long j10) {
            d.this.f93967f.c0(new Date());
            d.this.f93967f.P(j10);
        }

        @Override // okhttp3.r
        public void r(okhttp3.e eVar) {
        }

        @Override // okhttp3.r
        public void s(okhttp3.e eVar, IOException iOException) {
            d.this.f93967f.P(0L);
        }

        @Override // okhttp3.r
        public void t(okhttp3.e eVar, d0 d0Var) {
            d.this.f93967f.Q(d0Var.k().toString().length());
        }

        @Override // okhttp3.r
        public void u(okhttp3.e eVar) {
            d.this.f93967f.d0(new Date());
        }

        @Override // okhttp3.r
        public void v(okhttp3.e eVar, long j10) {
            d.this.f93967f.f0(new Date());
            d.this.f93967f.R(j10);
        }

        @Override // okhttp3.r
        public void w(okhttp3.e eVar) {
        }

        @Override // okhttp3.r
        public void x(okhttp3.e eVar, IOException iOException) {
            d.this.f93967f.f0(new Date());
        }

        @Override // okhttp3.r
        public void y(okhttp3.e eVar, f0 f0Var) {
            u uVarL = f0Var.L();
            if (uVarL == null || uVarL.c() <= 0) {
                return;
            }
            d.this.f93967f.S(uVarL.c());
        }

        @Override // okhttp3.r
        public void z(okhttp3.e eVar) {
            d.this.f93967f.g0(new Date());
        }
    }

    /* JADX INFO: compiled from: SystemHttpClient.java */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f93977a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f93978b = -1;

        private e() {
        }
    }

    private static JSONObject k(byte[] bArr) throws Exception {
        String str = new String(bArr, "utf-8");
        return w.d(str) ? new JSONObject() : new JSONObject(str);
    }

    private r l() {
        return new C1016d();
    }

    private b0 m(com.qiniu.android.http.d dVar) {
        if (this.f93964c == null) {
            return null;
        }
        b0.a aVarB0 = f93961n.b0();
        if (dVar != null) {
            aVarB0.g0(dVar.b());
            if (dVar.f93695c != null && dVar.f93696d != null) {
                aVarB0.h0(dVar.a());
            }
        }
        aVarB0.r(l());
        if (g.d().f94122a) {
            aVarB0.q(new b());
        }
        aVarB0.m(o());
        long j10 = this.f93964c.f93862e;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVarB0.k(j10, timeUnit);
        aVarB0.j0(this.f93964c.f93863f, timeUnit);
        aVarB0.R0(this.f93964c.f93864g, timeUnit);
        return new b0(aVarB0);
    }

    private d0.a n(c.InterfaceC1012c interfaceC1012c) {
        com.qiniu.android.http.request.httpclient.a aVar;
        f fVar = this.f93964c;
        if (fVar != null) {
            u uVarI = u.f115627b.i(fVar.f93860c);
            if (this.f93964c.f93859b.equals("HEAD") || this.f93964c.f93859b.equals("GET")) {
                d0.a aVarB = new d0.a().g().B(this.f93964c.f93858a);
                for (String str : this.f93964c.f93860c.keySet()) {
                    aVarB.n(str, this.f93964c.f93860c.get(str));
                }
                return aVarB;
            }
            if (this.f93964c.f93859b.equals("POST") || this.f93964c.f93859b.equals("PUT")) {
                d0.a aVarO = new d0.a().B(this.f93964c.f93858a).o(uVarI);
                if (this.f93964c.f93865h.length > 0) {
                    x xVarJ = x.j("application/octet-stream");
                    String str2 = this.f93964c.f93860c.get("Content-Type");
                    if (str2 != null) {
                        xVarJ = x.f115666e.d(str2);
                    }
                    aVar = new com.qiniu.android.http.request.httpclient.a(xVarJ, this.f93964c.f93865h);
                } else {
                    aVar = new com.qiniu.android.http.request.httpclient.a(null, new byte[0]);
                }
                com.qiniu.android.http.request.httpclient.b bVar = new com.qiniu.android.http.request.httpclient.b(aVar, new c(interfaceC1012c), this.f93964c.f93865h.length, null);
                return this.f93964c.f93859b.equals("POST") ? aVarO.r(bVar) : this.f93964c.f93859b.equals("PUT") ? aVarO.s(bVar) : aVarO;
            }
        }
        return null;
    }

    private static synchronized k o() {
        try {
            if (f93960m == null) {
                f93960m = new k(10, 10L, TimeUnit.MINUTES);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f93960m;
    }

    private static String p() {
        try {
            try {
                try {
                    Class<?> cls = Class.forName("okhttp3.a0");
                    return cls.getField("VERSION").get(cls) + "";
                } catch (Exception unused) {
                    return "";
                }
            } catch (Exception unused2) {
                Class<?> cls2 = Class.forName("okhttp3.internal.Version");
                return (cls2.getMethod("userAgent", null).invoke(cls2, null) + "").replace("okhttp/", "");
            }
        } catch (Exception unused3) {
            Class<?> cls3 = Class.forName("okhttp3.internal.Version");
            return (cls3.getField("userAgent").get(cls3) + "").replace("okhttp/", "");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int q(Exception exc) {
        String message = exc.getMessage();
        if ((message != null && message.contains("Canceled")) || (exc instanceof CancellationHandler.CancellationException)) {
            return -2;
        }
        if (exc instanceof UnknownHostException) {
            return com.qiniu.android.http.e.C;
        }
        if (message != null && message.indexOf("Broken pipe") == 0) {
            return com.qiniu.android.http.e.E;
        }
        if (exc instanceof SocketTimeoutException) {
            return com.qiniu.android.http.e.B;
        }
        if (exc instanceof ConnectException) {
            return com.qiniu.android.http.e.D;
        }
        if (exc instanceof ProtocolException) {
            return 100;
        }
        if (exc instanceof SSLException) {
            return com.qiniu.android.http.e.F;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(f fVar, int i10, String str, c.a aVar) {
        synchronized (this) {
            try {
                if (this.f93962a) {
                    return;
                }
                this.f93962a = true;
                com.qiniu.android.http.e eVarH = com.qiniu.android.http.e.h(fVar, null, i10, null, null, str);
                this.f93967f.e0(eVarH);
                this.f93967f.b0(fVar);
                this.f93967f.a();
                aVar.a(eVarH, this.f93967f, eVarH.f93768l);
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s(f fVar, f0 f0Var, c.a aVar) {
        String message;
        byte[] bArrC;
        synchronized (this) {
            try {
                if (this.f93962a) {
                    return;
                }
                this.f93962a = true;
                int iY = f0Var.y();
                HashMap map = new HashMap();
                int size = f0Var.L().size();
                for (int i10 = 0; i10 < size; i10++) {
                    map.put(f0Var.L().l(i10).toLowerCase(), f0Var.L().s(i10));
                }
                JSONObject jSONObjectK = null;
                try {
                    bArrC = f0Var.t().c();
                    message = null;
                } catch (Exception e10) {
                    message = e10.getMessage();
                    bArrC = null;
                }
                if (bArrC == null) {
                    message = f0Var.P();
                } else if (v(f0Var).equals("application/json")) {
                    try {
                        jSONObjectK = k(bArrC);
                    } catch (Exception e11) {
                        message = e11.getMessage();
                        iY = -1015;
                    }
                } else {
                    String str = new String(bArrC);
                    if (!str.isEmpty()) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            try {
                                jSONObject.put("error", str);
                            } catch (Exception unused) {
                            }
                            jSONObjectK = jSONObject;
                        } catch (Exception unused2) {
                        }
                    }
                }
                com.qiniu.android.http.e eVarH = com.qiniu.android.http.e.h(fVar, null, iY, map, jSONObjectK, message);
                this.f93967f.e0(eVarH);
                this.f93967f.b0(fVar);
                if (f0Var.W() == c0.HTTP_1_0) {
                    this.f93967f.W("1.0");
                } else if (f0Var.W() == c0.HTTP_1_1) {
                    this.f93967f.W("1.1");
                } else if (f0Var.W() == c0.HTTP_2) {
                    this.f93967f.W("2");
                }
                this.f93967f.a();
                aVar.a(eVarH, this.f93967f, eVarH.f93768l);
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void t() {
        this.f93964c = null;
        this.f93968g = null;
        this.f93969h = null;
        this.f93967f = null;
        this.f93965d = null;
        this.f93966e = null;
    }

    private static String v(f0 f0Var) {
        x xVarH = f0Var.t().h();
        if (xVarH == null) {
            return "";
        }
        return xVarH.l() + "/" + xVarH.k();
    }

    @Override // com.qiniu.android.http.request.c
    public synchronized void a() {
        okhttp3.e eVar = this.f93966e;
        if (eVar != null && !eVar.g1()) {
            this.f93966e.cancel();
        }
    }

    @Override // com.qiniu.android.http.request.c
    public String b() {
        return "okhttp";
    }

    @Override // com.qiniu.android.http.request.c
    public void c(f fVar, c.b bVar, c.InterfaceC1012c interfaceC1012c, c.a aVar) {
        com.qiniu.android.http.request.e eVar;
        boolean z10;
        com.qiniu.android.http.d dVar;
        if (bVar != null) {
            eVar = bVar.f93848a;
            z10 = bVar.f93849b;
            dVar = bVar.f93850c;
        } else {
            eVar = null;
            z10 = true;
            dVar = null;
        }
        com.qiniu.android.http.metrics.c cVar = new com.qiniu.android.http.metrics.c();
        this.f93967f = cVar;
        cVar.c();
        this.f93967f.K("okhttp");
        this.f93967f.L(p());
        if (eVar != null) {
            this.f93963b = eVar;
            this.f93967f.Z(eVar.d());
        }
        this.f93967f.b0(fVar);
        this.f93964c = fVar;
        this.f93968g = interfaceC1012c;
        this.f93969h = aVar;
        this.f93965d = m(dVar);
        d0.a aVarN = n(this.f93968g);
        if (aVarN == null) {
            com.qiniu.android.http.e eVarI = com.qiniu.android.http.e.i(-4, "invalid http request");
            r(fVar, eVarI.f93757a, eVarI.f93759c, aVar);
            return;
        }
        okhttp3.e eVarA = this.f93965d.a(aVarN.b());
        this.f93966e = eVarA;
        if (z10) {
            ((okhttp3.internal.connection.e) eVarA).j7(new a());
            return;
        }
        try {
            s(fVar, ((okhttp3.internal.connection.e) eVarA).F(), aVar);
        } catch (Exception e10) {
            e10.printStackTrace();
            String message = e10.getMessage();
            int iQ = q(e10);
            if (this.f93966e.g1()) {
                iQ = -2;
                message = "user cancelled";
            }
            r(fVar, iQ, message, aVar);
        }
    }

    public void u(f fVar, boolean z10, com.qiniu.android.http.d dVar, c.InterfaceC1012c interfaceC1012c, c.a aVar) {
        c(fVar, new c.b(null, z10, dVar), interfaceC1012c, aVar);
    }
}