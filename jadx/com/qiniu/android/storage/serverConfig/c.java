package com.qiniu.android.storage.serverConfig;

import androidx.media3.extractor.ts.c0;
import com.qiniu.android.storage.g;
import com.qiniu.android.storage.serverConfig.a;
import com.qiniu.android.storage.serverConfig.d;
import com.qiniu.android.transaction.a;
import java.util.ArrayList;
import java.util.Random;

/* JADX INFO: compiled from: ServerConfigMonitor.java */
/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f94238c = "ServerConfig";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final c f94239d = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f94240a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.qiniu.android.storage.serverConfig.b f94241b = new com.qiniu.android.storage.serverConfig.b();

    /* JADX INFO: compiled from: ServerConfigMonitor.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.f94239d.i();
        }
    }

    /* JADX INFO: compiled from: ServerConfigMonitor.java */
    class b implements d.c {
        b() {
        }

        @Override // com.qiniu.android.storage.serverConfig.d.c
        public void a(com.qiniu.android.storage.serverConfig.a aVar) {
            if (aVar == null) {
                return;
            }
            c.this.g(aVar);
            c.this.f94241b.d(aVar);
        }
    }

    /* JADX INFO: renamed from: com.qiniu.android.storage.serverConfig.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ServerConfigMonitor.java */
    class C1023c implements d.InterfaceC1024d {
        C1023c() {
        }

        @Override // com.qiniu.android.storage.serverConfig.d.InterfaceC1024d
        public void a(e eVar) {
            if (eVar == null) {
                return;
            }
            c.this.h(eVar);
            c.this.f94241b.e(eVar);
        }
    }

    private c() {
    }

    public static synchronized void f() {
        com.qiniu.android.transaction.a aVarF = com.qiniu.android.transaction.a.f();
        ArrayList<a.b> arrayListM = aVarF.m("ServerConfig");
        int size = arrayListM.size();
        int i10 = 0;
        while (i10 < size) {
            a.b bVar = arrayListM.get(i10);
            i10++;
            aVarF.k(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(com.qiniu.android.storage.serverConfig.a aVar) {
        if (aVar == null) {
            return;
        }
        com.qiniu.android.storage.serverConfig.a aVarA = this.f94241b.a();
        a.e eVarE = aVar.e();
        a.e eVarE2 = aVarA != null ? aVarA.e() : null;
        if (eVarE != null && eVarE2 != null && eVarE.b() > eVarE2.b() && eVarE.a()) {
            com.qiniu.android.common.a.i();
        }
        a.b bVarC = aVar.c();
        if (bVarC != null) {
            if (bVarC.d() != null) {
                g.d().f94122a = bVarC.d().booleanValue();
            }
            a.b bVarC2 = aVarA != null ? aVarA.c() : null;
            if (bVarC2 != null && bVarC.b() > bVarC2.b() && bVarC.a()) {
                try {
                    com.qiniu.android.http.dns.g.o().f();
                } catch (Exception unused) {
                }
            }
            a.f fVarE = bVarC.e();
            if (fVarE != null) {
                if (fVarE.a() != null) {
                    g.d().f94129h = fVarE.a().booleanValue();
                }
                a.c cVarB = fVarE.b();
                if (cVarB != null && cVarB.a()) {
                    g.f94116u = cVarB.b();
                }
                a.c cVarC = fVarE.c();
                if (cVarC != null && cVarC.a()) {
                    g.f94117v = cVarC.b();
                }
            }
            a.d dVarC = bVarC.c();
            if (dVarC != null) {
                if (dVarC.a() != null) {
                    g.d().f94132k = dVarC.a().booleanValue();
                }
                a.c cVarB2 = dVarC.b();
                if (cVarB2 != null && cVarB2.a()) {
                    g.f94118w = cVarB2.b();
                }
                a.c cVarC2 = dVarC.c();
                if (cVarC2 != null && cVarC2.a()) {
                    g.f94119x = cVarC2.b();
                }
            }
        }
        a.C1022a c1022aB = aVar.b();
        if (c1022aB != null) {
            if (c1022aB.a() != null) {
                g.d().f94139r = c1022aB.a().booleanValue();
            }
            if (c1022aB.c() != null) {
                g.d().f94138q = c1022aB.c().intValue();
            }
            String[] strArrD = c1022aB.d();
            Boolean boolB = c1022aB.b();
            if (boolB == null || !boolB.booleanValue() || strArrD == null || strArrD.length <= 0) {
                return;
            }
            g.f94120y = strArrD;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(e eVar) {
        if (eVar == null) {
            return;
        }
        if (eVar.d() != null) {
            g.d().f94139r = eVar.d().booleanValue();
        }
        if (eVar.b() != null) {
            g.d().f94140s = eVar.b().booleanValue();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        if (this.f94240a) {
            com.qiniu.android.storage.serverConfig.a aVarA = this.f94241b.a();
            if (aVarA == null || !aVarA.f()) {
                d.g(new b());
            } else {
                g(aVarA);
            }
            e eVarB = this.f94241b.b();
            if (eVarB == null || !eVarB.e()) {
                d.h(new C1023c());
            } else {
                h(eVarB);
            }
        }
    }

    public static void j() {
        f94239d.f94241b.c();
    }

    public static void k(boolean z10) {
        f94239d.f94240a = z10;
    }

    public static void l(String[] strArr) {
        d.i(strArr);
    }

    public static void m(String str) {
        d.j(str);
    }

    public static synchronized void n() {
        if (f94239d.f94240a) {
            com.qiniu.android.transaction.a aVarF = com.qiniu.android.transaction.a.f();
            if (aVarF.e("ServerConfig")) {
                return;
            }
            aVarF.b(new a.b("ServerConfig", 0, new Random().nextInt(c0.A) + 120, new a()));
        }
    }
}