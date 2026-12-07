package com.qiniu.android.http.request;

import android.support.v4.media.session.PlaybackStateCompat;
import com.qiniu.android.http.request.c;
import com.qiniu.android.storage.a0;
import com.qiniu.android.storage.t;
import com.qiniu.android.utils.q;
import com.qiniu.android.utils.w;
import com.qiniu.android.utils.z;
import java.util.ArrayList;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: compiled from: HttpSingleRequest.java */
/* JADX INFO: loaded from: classes5.dex */
class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f93828a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.qiniu.android.storage.c f93829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f93830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f93831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f93832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i f93833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<com.qiniu.android.http.metrics.c> f93834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.qiniu.android.http.request.c f93835h;

    /* JADX INFO: compiled from: HttpSingleRequest.java */
    class a implements i8.a {
        a() {
        }

        @Override // i8.a
        public boolean a() {
            boolean zD = b.this.f93833f.d();
            return (zD || b.this.f93830c == null || b.this.f93830c.f94041f == null) ? zD : b.this.f93830c.f94041f.isCancelled();
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.http.request.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HttpSingleRequest.java */
    class C1011b implements c.InterfaceC1012c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i8.a f93837a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i8.b f93838b;

        C1011b(i8.a aVar, i8.b bVar) {
            this.f93837a = aVar;
            this.f93838b = bVar;
        }

        @Override // com.qiniu.android.http.request.c.InterfaceC1012c
        public void a(long j10, long j11) {
            if (this.f93837a.a()) {
                b.this.f93833f.g(true);
                if (b.this.f93835h != null) {
                    b.this.f93835h.a();
                    return;
                }
                return;
            }
            i8.b bVar = this.f93838b;
            if (bVar != null) {
                bVar.a(j10, j11);
            }
        }
    }

    /* JADX INFO: compiled from: HttpSingleRequest.java */
    class c implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f93840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i8.a f93841b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d f93842c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i8.c f93843d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ f f93844e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f93845f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ i8.b f93846g;

        c(e eVar, i8.a aVar, d dVar, i8.c cVar, f fVar, boolean z10, i8.b bVar) {
            this.f93840a = eVar;
            this.f93841b = aVar;
            this.f93842c = dVar;
            this.f93843d = cVar;
            this.f93844e = fVar;
            this.f93845f = z10;
            this.f93846g = bVar;
        }

        @Override // com.qiniu.android.http.request.c.a
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.c cVar, JSONObject jSONObject) {
            String str;
            b.this.t(this.f93840a, eVar);
            if (cVar != null) {
                b.this.f93834g.add(cVar);
            }
            if (this.f93841b.a()) {
                com.qiniu.android.http.e eVarB = com.qiniu.android.http.e.b();
                b.this.o(eVarB, this.f93840a, cVar);
                b.this.n(this.f93840a, eVarB, eVarB.f93768l, cVar, this.f93842c);
                return;
            }
            com.qiniu.android.http.e eVarC = eVar != null ? eVar.c() : eVar;
            boolean z10 = false;
            boolean z11 = com.qiniu.android.http.dns.h.a(this.f93840a.g()) || com.qiniu.android.http.dns.h.c(this.f93840a.g()) || com.qiniu.android.http.dns.h.b(this.f93840a.g());
            if (eVarC != null && eVarC.r() && !z11) {
                z10 = true;
            }
            if (z10 && cVar != null) {
                cVar.V("forsure");
                try {
                    cVar.k0(com.qiniu.android.http.dns.g.o().v(this.f93840a.a()));
                } catch (Exception e10) {
                    cVar.j0(e10.toString());
                }
            }
            if (!z10 && b.this.r(eVarC)) {
                com.qiniu.android.http.metrics.c cVarB = com.qiniu.android.http.connectCheck.a.b();
                if (cVar != null) {
                    cVar.M(cVarB);
                }
                if (!com.qiniu.android.http.connectCheck.a.f(cVarB)) {
                    if (eVarC == null) {
                        str = "";
                    } else {
                        str = "check origin statusCode:" + eVarC.f93757a + " error:" + eVarC.f93763g;
                    }
                    eVarC = com.qiniu.android.http.e.i(-1009, str);
                } else if (cVar != null && !z11) {
                    cVar.V("maybe");
                    try {
                        cVar.k0(com.qiniu.android.http.dns.g.o().v(this.f93840a.a()));
                    } catch (Exception e11) {
                        cVar.j0(e11.toString());
                    }
                }
            }
            b.this.o(eVarC, this.f93840a, cVar);
            q.k("key:" + w.k(b.this.f93832e.f93923c) + " response:" + w.k(eVarC));
            i8.c cVar2 = this.f93843d;
            if (cVar2 == null || !cVar2.a(eVarC, jSONObject) || b.this.f93828a >= b.this.f93829b.f94060d || eVarC == null || !eVarC.d()) {
                b.this.n(this.f93840a, eVarC, jSONObject, cVar, this.f93842c);
                return;
            }
            b.this.f93828a++;
            try {
                Thread.sleep(b.this.f93829b.f94061e);
            } catch (InterruptedException unused) {
            }
            b.this.q(this.f93844e, this.f93840a, this.f93845f, this.f93843d, this.f93846g, this.f93842c);
        }
    }

    /* JADX INFO: compiled from: HttpSingleRequest.java */
    interface d {
        void a(com.qiniu.android.http.e eVar, ArrayList<com.qiniu.android.http.metrics.c> arrayList, JSONObject jSONObject);
    }

    b(com.qiniu.android.storage.c cVar, a0 a0Var, t tVar, h hVar, i iVar) {
        this.f93829b = cVar;
        this.f93830c = a0Var;
        this.f93831d = tVar;
        this.f93832e = hVar;
        this.f93833f = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void n(e eVar, com.qiniu.android.http.e eVar2, JSONObject jSONObject, com.qiniu.android.http.metrics.c cVar, d dVar) {
        if (this.f93835h == null) {
            return;
        }
        this.f93835h = null;
        s(eVar2, eVar, cVar);
        if (dVar != null) {
            dVar.a(eVar2, this.f93834g, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o(com.qiniu.android.http.e eVar, e eVar2, com.qiniu.android.http.metrics.c cVar) {
        h hVar;
        String str;
        t tVar = this.f93831d;
        if (tVar == null || !tVar.f() || (hVar = this.f93832e) == null || !hVar.a() || cVar == null) {
            return;
        }
        long jC = z.c();
        com.qiniu.android.collect.b bVar = new com.qiniu.android.collect.b();
        bVar.e("request", "log_type");
        bVar.e(Long.valueOf(cVar.b().getTime() / 1000), "up_time");
        bVar.e(com.qiniu.android.collect.b.d(eVar), "status_code");
        bVar.e(eVar != null ? eVar.f93760d : null, "req_id");
        bVar.e(cVar.x() != null ? cVar.x().b() : null, "host");
        bVar.e(cVar.v(), "remote_ip");
        bVar.e(cVar.w(), "port");
        bVar.e(this.f93832e.f93922b, "target_bucket");
        bVar.e(this.f93832e.f93923c, "target_key");
        bVar.e(Long.valueOf(cVar.d()), "total_elapsed_time");
        bVar.e(Long.valueOf(cVar.o0()), "dns_elapsed_time");
        bVar.e(Long.valueOf(cVar.n0()), "connect_elapsed_time");
        bVar.e(Long.valueOf(cVar.r0()), "tls_connect_elapsed_time");
        bVar.e(Long.valueOf(cVar.p0()), "request_elapsed_time");
        bVar.e(Long.valueOf(cVar.s0()), "wait_elapsed_time");
        bVar.e(Long.valueOf(cVar.s0()), "response_elapsed_time");
        bVar.e(Long.valueOf(cVar.q0()), "response_elapsed_time");
        bVar.e(this.f93832e.f93924d, "file_offset");
        bVar.e(cVar.f(), "bytes_sent");
        bVar.e(Long.valueOf(cVar.m0()), "bytes_total");
        bVar.e(z.h(), "pid");
        bVar.e(z.j(), "tid");
        bVar.e(this.f93832e.f93925e, "target_region_id");
        bVar.e(this.f93832e.f93926f, "current_region_id");
        String strC = com.qiniu.android.collect.b.c(eVar);
        bVar.e(strC, "error_type");
        if (eVar == null || strC == null) {
            str = null;
        } else {
            str = eVar.f93763g;
            if (str == null) {
                str = eVar.f93759c;
            }
        }
        bVar.e(str, "error_description");
        bVar.e(this.f93832e.f93921a, "up_type");
        bVar.e(z.t(), "os_name");
        bVar.e(z.u(), "os_version");
        bVar.e("Android", "sdk_name");
        bVar.e("8.8.0", "sdk_version");
        bVar.e(Long.valueOf(jC), "client_time");
        bVar.e(z.g(), "network_type");
        bVar.e(null, "signal_strength");
        bVar.e(eVar2.g(), "prefetched_dns_source");
        if (eVar2.e() != null) {
            bVar.e(Long.valueOf((jC / 1000) - eVar2.e().longValue()), "prefetched_before");
        }
        bVar.e(com.qiniu.android.http.dns.g.o().f93724h, "prefetched_error_message");
        bVar.e(cVar.g(), "http_client");
        bVar.e(cVar.h(), "http_client_version");
        if (!com.qiniu.android.storage.g.d().f94139r) {
            bVar.e("disable", "network_measuring");
        } else if (cVar.i() != null) {
            Locale locale = Locale.ENGLISH;
            bVar.e(String.format("duration:%s status_code:%s", String.format(locale, "%d", Long.valueOf(cVar.i().d())), cVar.i().A() != null ? String.format(locale, "%d", Integer.valueOf(cVar.i().A().f93757a)) : ""), "network_measuring");
        }
        bVar.e(cVar.r(), "hijacking");
        bVar.e(cVar.G(), "dns_source");
        bVar.e(cVar.F(), "dns_error_message");
        if (eVar.s()) {
            bVar.e(cVar.J(), "perceptive_speed");
        }
        bVar.e(cVar.s(), "http_version");
        com.qiniu.android.collect.c.o().q(bVar, this.f93831d.f94255a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q(f fVar, e eVar, boolean z10, i8.c cVar, i8.b bVar, d dVar) {
        com.qiniu.android.http.request.c cVar2 = this.f93829b.f94075s;
        if (cVar2 == null || (cVar2.b().equals("qn-curl") && (eVar == null || !eVar.i()))) {
            this.f93835h = new com.qiniu.android.http.request.httpclient.d();
        } else {
            this.f93835h = this.f93829b.f94075s;
        }
        a aVar = new a();
        q.k("key:" + w.k(this.f93832e.f93923c) + " retry:" + this.f93828a + " url:" + w.k(fVar.f93858a) + " ip:" + w.k(eVar.d()));
        this.f93835h.c(fVar, new c.b(eVar, z10, this.f93829b.f94073q), new C1011b(aVar, bVar), new c(eVar, aVar, dVar, cVar, fVar, z10, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean r(com.qiniu.android.http.e eVar) {
        com.qiniu.android.storage.g gVarD = com.qiniu.android.storage.g.d();
        String[] strArrA = gVarD.a();
        if ((!gVarD.f94139r && strArrA == null) || strArrA.length == 0 || eVar == null) {
            return false;
        }
        int i10 = eVar.f93757a;
        return i10 == -1 || i10 == -1001 || i10 == -1003 || i10 == -1004 || i10 == -1005 || i10 == -1009 || eVar.w();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void s(com.qiniu.android.http.e eVar, e eVar2, com.qiniu.android.http.metrics.c cVar) {
        double d10;
        double d11;
        if (cVar == null) {
            return;
        }
        long jLongValue = cVar.f().longValue();
        long jD = cVar.d();
        if (jD <= 0 || jLongValue < 1024) {
            return;
        }
        if (jLongValue <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
            d10 = jD;
            d11 = 0.08d;
        } else if (jLongValue <= 16384) {
            d10 = jD;
            d11 = 0.15d;
        } else if (jLongValue <= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID) {
            d10 = jD;
            d11 = 0.22d;
        } else if (jLongValue <= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
            d10 = jD;
            d11 = 0.3d;
        } else if (jLongValue <= PlaybackStateCompat.ACTION_PREPARE_FROM_URI) {
            d10 = jD;
            d11 = 0.45d;
        } else if (jLongValue <= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            d10 = jD;
            d11 = 0.76d;
        } else {
            if (jLongValue > PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                if (jLongValue <= 1048576) {
                    d10 = jD;
                    d11 = 0.95d;
                }
                if (jD <= 0) {
                    jD = 10;
                }
                eVar2.getClass();
                com.qiniu.android.http.networkStatus.a.a().e(com.qiniu.android.http.networkStatus.a.d(eVar2.b(), eVar2.a(), eVar2.d()), (int) (jLongValue / jD));
            }
            d10 = jD;
            d11 = 0.88d;
        }
        jD = (long) (d10 * d11);
        if (jD <= 0) {
        }
        eVar2.getClass();
        com.qiniu.android.http.networkStatus.a.a().e(com.qiniu.android.http.networkStatus.a.d(eVar2.b(), eVar2.a(), eVar2.d()), (int) (jLongValue / jD));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(e eVar, com.qiniu.android.http.e eVar2) {
        String str;
        if (eVar2 == null || eVar2.f93767k == null || eVar == null || eVar.a() == null || (str = (String) eVar2.f93767k.get("x-alt-svc")) == null) {
            return;
        }
        String strA = eVar.a();
        String str2 = null;
        int i10 = 0;
        for (String str3 : str.split(";")) {
            String strReplace = str3.replace(" ", "").replace("\"", "");
            if (strReplace.contains("ip=")) {
                String[] strArrSplit = strReplace.split("=");
                if (strArrSplit.length == 2 && strArrSplit[0].equals("ip")) {
                    str2 = strArrSplit[1];
                }
            } else if (strReplace.contains("ma=")) {
                String[] strArrSplit2 = strReplace.split("=");
                if (strArrSplit2.length == 2 && strArrSplit2[0].equals("ma")) {
                    i10 = Integer.parseInt(strArrSplit2[1]);
                }
            }
        }
        if (strA == null || str2 == null || i10 <= 0) {
            return;
        }
        com.qiniu.android.http.serverRegion.a.b().a(strA, str2, i10);
    }

    void p(f fVar, e eVar, boolean z10, i8.c cVar, i8.b bVar, d dVar) {
        this.f93828a = 0;
        this.f93834g = new ArrayList<>();
        q(fVar, eVar, z10, cVar, bVar, dVar);
    }
}