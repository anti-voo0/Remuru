package com.qiniu.android.bigdata.client;

import com.qiniu.android.http.CancellationHandler;
import com.qiniu.android.http.dns.k;
import com.qiniu.android.http.request.httpclient.c;
import com.qiniu.android.storage.o;
import com.qiniu.android.storage.t;
import com.qiniu.android.utils.v;
import java.io.IOException;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.b0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.q;
import okhttp3.w;
import okhttp3.x;
import org.json.JSONObject;

/* JADX INFO: compiled from: Client.java */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f93383c = "Content-Type";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f93384d = "application/octet-stream";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f93385e = "application/json";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f93386f = "application/x-www-form-urlencoded";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.qiniu.android.http.f f93387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b0 f93388b;

    /* JADX INFO: renamed from: com.qiniu.android.bigdata.client.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Client.java */
    class C0997a implements q {
        C0997a() {
        }

        @Override // okhttp3.q
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            InetAddress byName;
            List<k> listN = com.qiniu.android.http.dns.g.o().n(str);
            if (listN != null && listN.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (k kVar : listN) {
                    if (kVar.c() != null && (byName = InetAddress.getByName(kVar.c())) != null) {
                        arrayList.add(byName);
                    }
                }
                if (arrayList.size() > 0) {
                    return arrayList;
                }
            }
            return q.f115608b.lookup(str);
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class b implements w {
        b() {
        }

        @Override // okhttp3.w
        public f0 a(w.a aVar) throws IOException {
            String string;
            d0 d0VarZ = aVar.z();
            long jCurrentTimeMillis = System.currentTimeMillis();
            f0 f0VarC = aVar.c(d0VarZ);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            j jVar = (j) d0VarZ.p(Object.class);
            try {
                string = ((okhttp3.internal.connection.f) aVar.A()).c().getRemoteSocketAddress().toString();
            } catch (Exception e10) {
                e10.printStackTrace();
                string = "";
            }
            jVar.f93407a = string;
            jVar.f93408b = jCurrentTimeMillis2 - jCurrentTimeMillis;
            return f0VarC;
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.bigdata.client.c f93391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.e f93392b;

        c(com.qiniu.android.bigdata.client.c cVar, com.qiniu.android.http.e eVar) {
            this.f93391a = cVar;
            this.f93392b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.qiniu.android.bigdata.client.c cVar = this.f93391a;
            com.qiniu.android.http.e eVar = this.f93392b;
            cVar.a(eVar, eVar.f93768l);
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class d implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0.a f93393a;

        d(d0.a aVar) {
            this.f93393a = aVar;
        }

        @Override // com.qiniu.android.utils.v.b
        public void a(String str, Object obj) {
            this.f93393a.n(str, obj.toString());
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class e implements okhttp3.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.bigdata.client.c f93395a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t f93396b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f93397c;

        e(com.qiniu.android.bigdata.client.c cVar, t tVar, long j10) {
            this.f93395a = cVar;
            this.f93396b = tVar;
            this.f93397c = j10;
        }

        @Override // okhttp3.f
        public void d(okhttp3.e eVar, IOException iOException) {
            iOException.printStackTrace();
            String message = iOException.getMessage();
            this.f93395a.a(com.qiniu.android.http.e.h(null, null, iOException instanceof CancellationHandler.CancellationException ? -2 : iOException instanceof UnknownHostException ? com.qiniu.android.http.e.C : (message == null || message.indexOf("Broken pipe") != 0) ? iOException instanceof SocketTimeoutException ? com.qiniu.android.http.e.B : iOException instanceof ConnectException ? com.qiniu.android.http.e.D : -1 : com.qiniu.android.http.e.E, null, null, iOException.getMessage()), null);
        }

        @Override // okhttp3.f
        public void e(okhttp3.e eVar, f0 f0Var) throws IOException {
            j jVar = (j) f0Var.a0().p(Object.class);
            a.l(f0Var, jVar.f93407a, jVar.f93408b, this.f93396b, this.f93397c, this.f93395a);
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class f implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f93399a;

        f(c.a aVar) {
            this.f93399a = aVar;
        }

        @Override // com.qiniu.android.utils.v.b
        public void a(String str, Object obj) {
            this.f93399a.a(str, obj.toString());
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class g implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0.a f93401a;

        g(d0.a aVar) {
            this.f93401a = aVar;
        }

        @Override // com.qiniu.android.utils.v.b
        public void a(String str, Object obj) {
            this.f93401a.n(str, obj.toString());
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class h implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c.a f93403a;

        h(c.a aVar) {
            this.f93403a = aVar;
        }

        @Override // com.qiniu.android.utils.v.b
        public void a(String str, Object obj) {
            this.f93403a.a(str, obj.toString());
        }
    }

    /* JADX INFO: compiled from: Client.java */
    class i implements v.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d0.a f93405a;

        i(d0.a aVar) {
            this.f93405a = aVar;
        }

        @Override // com.qiniu.android.utils.v.b
        public void a(String str, Object obj) {
            this.f93405a.n(str, obj.toString());
        }
    }

    /* JADX INFO: compiled from: Client.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f93407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f93408b;

        private j() {
            this.f93407a = "";
            this.f93408b = -1L;
        }
    }

    public a() {
        this(null, 10, 30, null, null);
    }

    private void d(String str, v vVar, t tVar, long j10, com.qiniu.android.http.c cVar, String str2, e0 e0Var, com.qiniu.android.bigdata.client.c cVar2, CancellationHandler cancellationHandler) {
        com.qiniu.android.http.f fVar = this.f93387a;
        if (fVar != null) {
            str = fVar.a(str);
        }
        c.a aVar = new c.a();
        aVar.d(c.b.e("file", str2, e0Var));
        vVar.a(new f(aVar));
        aVar.g(x.f115666e.d("multipart/form-data"));
        e0 e0VarF = aVar.f();
        if (cVar != null || cancellationHandler != null) {
            e0VarF = new com.qiniu.android.http.request.httpclient.b(e0VarF, cVar, j10, cancellationHandler);
        }
        g(new d0.a().B(str).r(e0VarF), null, tVar, j10, cVar2);
    }

    private static JSONObject h(byte[] bArr) throws Exception {
        String str = new String(bArr, "utf-8");
        return com.qiniu.android.utils.w.d(str) ? new JSONObject() : new JSONObject(str);
    }

    private static com.qiniu.android.http.e i(f0 f0Var, String str, long j10, t tVar, long j11) {
        String message;
        byte[] bArrC;
        int iY = f0Var.y();
        JSONObject jSONObjectH = null;
        String strD = f0Var.D("X-Reqid", null);
        if (strD != null) {
            String str2 = strD.trim().split(",")[0];
        }
        try {
            bArrC = f0Var.t().c();
            message = null;
        } catch (IOException e10) {
            message = e10.getMessage();
            bArrC = null;
        }
        if (!j(f0Var).equals("application/json") || bArrC == null) {
            message = bArrC == null ? "null body" : new String(bArrC);
        } else {
            try {
                jSONObjectH = h(bArrC);
                if (f0Var.y() != 200) {
                    message = jSONObjectH.optString("error", new String(bArrC, "utf-8"));
                }
            } catch (Exception e11) {
                if (f0Var.y() < 300) {
                    message = e11.getMessage();
                }
            }
        }
        HashMap map = new HashMap();
        int size = f0Var.L().size();
        for (int i10 = 0; i10 < size; i10++) {
            map.put(f0Var.L().l(i10).toLowerCase(), f0Var.L().s(i10));
        }
        return com.qiniu.android.http.e.h(null, null, iY, map, jSONObjectH, message);
    }

    private static String j(f0 f0Var) {
        x xVarH = f0Var.t().h();
        if (xVarH == null) {
            return "";
        }
        return xVarH.l() + "/" + xVarH.k();
    }

    private static long k(f0 f0Var) {
        try {
            e0 e0VarF = f0Var.a0().f();
            if (e0VarF == null) {
                return 0L;
            }
            return e0VarF.a();
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void l(f0 f0Var, String str, long j10, t tVar, long j11, com.qiniu.android.bigdata.client.c cVar) {
        com.qiniu.android.utils.b.g(new c(cVar, i(f0Var, str, j10, tVar, j11)));
    }

    private com.qiniu.android.http.e m(d0.a aVar, v vVar) {
        if (vVar != null) {
            vVar.a(new g(aVar));
        }
        aVar.n("User-Agent", com.qiniu.android.http.g.d().b(""));
        System.currentTimeMillis();
        j jVar = new j();
        try {
            return i(((okhttp3.internal.connection.e) this.f93388b.a(aVar.A(jVar).b())).F(), jVar.f93407a, jVar.f93408b, null, 0L);
        } catch (IOException e10) {
            e10.printStackTrace();
            return com.qiniu.android.http.e.h(null, null, -1, null, null, e10.getMessage());
        }
    }

    private com.qiniu.android.http.e p(String str, v vVar, t tVar, long j10, String str2, e0 e0Var) {
        c.a aVar = new c.a();
        aVar.d(c.b.e("file", str2, e0Var));
        vVar.a(new h(aVar));
        aVar.g(x.f115666e.d("multipart/form-data"));
        return q(new d0.a().B(str).r(aVar.f()), null, tVar, j10);
    }

    private static String r(f0 f0Var) {
        String strD = f0Var.D("X-Via", "");
        if (!strD.equals("")) {
            return strD;
        }
        String strD2 = f0Var.D("X-Px", "");
        if (!strD2.equals("")) {
            return strD2;
        }
        String strD3 = f0Var.D("Fw-Via", "");
        strD3.equals("");
        return strD3;
    }

    public void b(String str, v vVar, t tVar, com.qiniu.android.bigdata.client.c cVar) {
        g(new d0.a().g().B(str), vVar, tVar, 0L, cVar);
    }

    public void c(String str, com.qiniu.android.bigdata.client.d dVar, t tVar, com.qiniu.android.http.c cVar, com.qiniu.android.bigdata.client.c cVar2, CancellationHandler cancellationHandler) {
        e0 e0VarF;
        long length;
        if (dVar.f93410b != null) {
            e0VarF = e0.f114707a.c(x.j(dVar.f93413e), dVar.f93410b);
            length = dVar.f93410b.length();
        } else {
            e0VarF = e0.f114707a.f(x.j(dVar.f93413e), dVar.f93409a);
            length = dVar.f93409a.length;
        }
        d(str, dVar.f93411c, tVar, length, cVar, dVar.f93412d, e0VarF, cVar2, cancellationHandler);
    }

    public void e(String str, byte[] bArr, int i10, int i11, v vVar, t tVar, long j10, com.qiniu.android.http.c cVar, com.qiniu.android.bigdata.client.c cVar2, CancellationHandler cancellationHandler) {
        e0 e0VarF;
        Object objC;
        com.qiniu.android.http.f fVar = this.f93387a;
        if (fVar != null) {
            str = fVar.a(str);
        }
        if (bArr == null || bArr.length <= 0) {
            e0VarF = e0.f114707a.f(null, new byte[0]);
        } else {
            x xVarJ = x.j("application/octet-stream");
            if (vVar != null && (objC = vVar.c("Content-Type")) != null) {
                xVarJ = x.f115666e.d(objC.toString());
            }
            e0.a aVar = e0.f114707a;
            aVar.getClass();
            e0VarF = aVar.m(bArr, xVarJ, i10, i11);
        }
        e0 bVar = e0VarF;
        if (cVar != null || cancellationHandler != null) {
            bVar = new com.qiniu.android.http.request.httpclient.b(bVar, cVar, j10, cancellationHandler);
        }
        g(new d0.a().B(str).r(bVar), vVar, tVar, j10, cVar2);
    }

    public void f(String str, byte[] bArr, v vVar, t tVar, long j10, com.qiniu.android.http.c cVar, com.qiniu.android.bigdata.client.c cVar2, o oVar) {
        e(str, bArr, 0, bArr.length, vVar, tVar, j10, cVar, cVar2, oVar);
    }

    public void g(d0.a aVar, v vVar, t tVar, long j10, com.qiniu.android.bigdata.client.c cVar) {
        if (vVar != null) {
            vVar.a(new d(aVar));
        }
        if (tVar != null) {
            aVar.n("User-Agent", com.qiniu.android.http.g.d().b(tVar.f94256b));
        } else {
            aVar.n("User-Agent", com.qiniu.android.http.g.d().b("pandora"));
        }
        ((okhttp3.internal.connection.e) this.f93388b.a(aVar.A(new j()).b())).j7(new e(cVar, tVar, j10));
    }

    public com.qiniu.android.http.e n(String str, v vVar) {
        return m(new d0.a().g().B(str), vVar);
    }

    public com.qiniu.android.http.e o(String str, com.qiniu.android.bigdata.client.d dVar, t tVar) {
        e0 e0VarF;
        long length;
        if (dVar.f93410b != null) {
            e0VarF = e0.f114707a.c(x.j(dVar.f93413e), dVar.f93410b);
            length = dVar.f93410b.length();
        } else {
            e0VarF = e0.f114707a.f(x.j(dVar.f93413e), dVar.f93409a);
            length = dVar.f93409a.length;
        }
        return p(str, dVar.f93411c, tVar, length, dVar.f93412d, e0VarF);
    }

    public com.qiniu.android.http.e q(d0.a aVar, v vVar, t tVar, long j10) {
        if (vVar != null) {
            vVar.a(new i(aVar));
        }
        aVar.n("User-Agent", com.qiniu.android.http.g.d().b(tVar.f94256b));
        j jVar = new j();
        try {
            return i(((okhttp3.internal.connection.e) this.f93388b.a(aVar.A(jVar).b())).F(), jVar.f93407a, jVar.f93408b, tVar, j10);
        } catch (Exception e10) {
            e10.printStackTrace();
            String message = e10.getMessage();
            return com.qiniu.android.http.e.h(null, null, e10 instanceof UnknownHostException ? com.qiniu.android.http.e.C : (message == null || message.indexOf("Broken pipe") != 0) ? e10 instanceof SocketTimeoutException ? com.qiniu.android.http.e.B : e10 instanceof ConnectException ? com.qiniu.android.http.e.D : -1 : com.qiniu.android.http.e.E, null, null, e10.getMessage());
        }
    }

    public a(com.qiniu.android.http.d dVar, int i10, int i11, com.qiniu.android.http.f fVar, com.qiniu.android.http.dns.b bVar) {
        this.f93387a = fVar;
        b0.a aVar = new b0.a();
        if (dVar != null) {
            aVar.g0(dVar.b());
            if (dVar.f93695c != null && dVar.f93696d != null) {
                aVar.h0(dVar.a());
            }
        }
        aVar.q(new C0997a());
        aVar.c0().add(new b());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        aVar.k(i10, timeUnit);
        aVar.j0(i11, timeUnit);
        aVar.R0(0L, timeUnit);
        this.f93388b = new b0(aVar);
    }
}