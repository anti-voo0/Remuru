package com.qiniu.android.http.connectCheck;

import com.qiniu.android.http.request.c;
import com.qiniu.android.utils.a0;
import com.qiniu.android.utils.q;
import com.qiniu.android.utils.t;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: compiled from: ConnectChecker.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ScheduledExecutorService f93674a = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static t<com.qiniu.android.http.metrics.c> f93675b = new t<>();

    /* JADX INFO: renamed from: com.qiniu.android.http.connectCheck.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectChecker.java */
    class C1007a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f93676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f93677b;

        C1007a(h hVar, a0 a0Var) {
            this.f93676a = hVar;
            this.f93677b = a0Var;
        }

        @Override // com.qiniu.android.http.connectCheck.a.g
        public void a(com.qiniu.android.http.metrics.c cVar) {
            this.f93676a.f93689a = cVar;
            this.f93677b.b();
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    class b implements t.b<com.qiniu.android.http.metrics.c> {

        /* JADX INFO: renamed from: com.qiniu.android.http.connectCheck.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConnectChecker.java */
        class C1008a implements g {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ t.c f93678a;

            C1008a(t.c cVar) {
                this.f93678a = cVar;
            }

            @Override // com.qiniu.android.http.connectCheck.a.g
            public void a(com.qiniu.android.http.metrics.c cVar) {
                this.f93678a.h(cVar);
            }
        }

        b() {
        }

        @Override // com.qiniu.android.utils.t.b
        public void a(t.c<com.qiniu.android.http.metrics.c> cVar) throws Exception {
            a.d(new C1008a(cVar));
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    class c implements t.c<com.qiniu.android.http.metrics.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f93680a;

        c(g gVar) {
            this.f93680a = gVar;
        }

        @Override // com.qiniu.android.utils.t.c
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void h(com.qiniu.android.http.metrics.c cVar) {
            this.f93680a.a(cVar);
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    class d implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f93681a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f93682b;

        d(i iVar, g gVar) {
            this.f93681a = iVar;
            this.f93682b = gVar;
        }

        @Override // com.qiniu.android.http.connectCheck.a.g
        public void a(com.qiniu.android.http.metrics.c cVar) {
            boolean zF = a.f(cVar);
            synchronized (this.f93681a) {
                this.f93681a.f93691b++;
            }
            if (!zF && this.f93681a.f93691b != this.f93681a.f93690a) {
                q.k("== check all hosts not completed totalCount:" + this.f93681a.f93690a + " completeCount:" + this.f93681a.f93691b);
                return;
            }
            synchronized (this.f93681a) {
                try {
                    if (this.f93681a.f93692c) {
                        q.k("== check all hosts has completed totalCount:" + this.f93681a.f93690a + " completeCount:" + this.f93681a.f93691b);
                        return;
                    }
                    q.k("== check all hosts completed totalCount:" + this.f93681a.f93690a + " completeCount:" + this.f93681a.f93691b);
                    this.f93681a.f93692c = true;
                    this.f93682b.a(cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    class e implements Callable<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f93683a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.qiniu.android.http.metrics.c f93684b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f93685c;

        e(boolean[] zArr, com.qiniu.android.http.metrics.c cVar, g gVar) {
            this.f93683a = zArr;
            this.f93684b = cVar;
            this.f93685c = gVar;
        }

        @Override // java.util.concurrent.Callable
        public Object call() throws Exception {
            synchronized (this) {
                try {
                    boolean[] zArr = this.f93683a;
                    if (zArr[0]) {
                        return null;
                    }
                    zArr[0] = true;
                    this.f93684b.a();
                    this.f93685c.a(this.f93684b);
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    class f implements c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean[] f93686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f93687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g f93688c;

        f(boolean[] zArr, String str, g gVar) {
            this.f93686a = zArr;
            this.f93687b = str;
            this.f93688c = gVar;
        }

        @Override // com.qiniu.android.http.request.c.a
        public void a(com.qiniu.android.http.e eVar, com.qiniu.android.http.metrics.c cVar, JSONObject jSONObject) {
            synchronized (this) {
                try {
                    boolean[] zArr = this.f93686a;
                    if (zArr[0]) {
                        return;
                    }
                    zArr[0] = true;
                    q.k("== checkHost:" + this.f93687b + " responseInfo:" + eVar);
                    this.f93688c.a(cVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    private interface g {
        void a(com.qiniu.android.http.metrics.c cVar);
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    private static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.qiniu.android.http.metrics.c f93689a;

        private h() {
        }

        h(com.qiniu.android.http.connectCheck.b bVar) {
        }
    }

    /* JADX INFO: compiled from: ConnectChecker.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f93690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f93691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f93692c;

        private i() {
            this.f93690a = 0;
            this.f93691b = 0;
            this.f93692c = false;
        }
    }

    private a() {
    }

    public static com.qiniu.android.http.metrics.c b() {
        h hVar = new h();
        a0 a0Var = new a0();
        c(new C1007a(hVar, a0Var));
        a0Var.a();
        return hVar.f93689a;
    }

    private static void c(g gVar) {
        try {
            f93675b.b("connect_check", new b(), new c(gVar));
        } catch (Exception unused) {
            gVar.a(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(g gVar) {
        String[] strArrA = com.qiniu.android.storage.g.d().a();
        if (strArrA == null || strArrA.length == 0) {
            gVar.a(null);
            return;
        }
        String[] strArr = (String[]) strArrA.clone();
        i iVar = new i();
        iVar.f93690a = strArr.length;
        iVar.f93691b = 0;
        iVar.f93692c = false;
        for (String str : strArr) {
            e(str, new d(iVar, gVar));
        }
    }

    private static void e(String str, g gVar) {
        boolean[] zArr = {false};
        int i10 = com.qiniu.android.storage.g.d().f94138q;
        com.qiniu.android.http.metrics.c cVar = new com.qiniu.android.http.metrics.c();
        cVar.c();
        f93674a.schedule(new e(zArr, cVar, gVar), i10, TimeUnit.SECONDS);
        com.qiniu.android.http.request.f fVar = new com.qiniu.android.http.request.f(str, "HEAD", null, null, i10, i10, i10);
        com.qiniu.android.http.request.httpclient.d dVar = new com.qiniu.android.http.request.httpclient.d();
        q.k("== checkHost:" + str);
        dVar.c(fVar, new c.b(null, true, null), null, new f(zArr, str, gVar));
    }

    public static boolean f(com.qiniu.android.http.metrics.c cVar) {
        return (cVar == null || cVar.A() == null || cVar.A().f93757a <= 99) ? false : true;
    }
}