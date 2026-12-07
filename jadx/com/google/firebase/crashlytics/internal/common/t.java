package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.m1;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: CrashlyticsCore.java */
/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final int f88585t = 1024;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final int f88586u = 10;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final boolean f88588w = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final int f88589x = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.g f88593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f88594c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private u f88597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u f88598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f88599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private r f88600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final f0 f88601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.g f88602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @m1
    public final f6.b f88603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.analytics.a f88604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ExecutorService f88605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p f88606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final o f88607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.a f88608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.l f88609r;
    private static final String A = "initialization_marker";
    static final String B = "crash_marker";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f88584s = "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f88587v = "com.crashlytics.RequireBuildId";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f88590y = "com.crashlytics.on-demand.recorded-exceptions";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final String f88591z = "com.crashlytics.on-demand.dropped-exceptions";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f88596e = System.currentTimeMillis();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final k0 f88595d = new k0();

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class a implements Callable<Task<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.j f88610a;

        a(com.google.firebase.crashlytics.internal.settings.j jVar) {
            this.f88610a = jVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> call() throws Exception {
            return t.this.i(this.f88610a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.j f88612a;

        b(com.google.firebase.crashlytics.internal.settings.j jVar) {
            this.f88612a = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            t.this.i(this.f88612a);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class c implements Callable<Boolean> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            try {
                boolean zD = t.this.f88597f.d();
                if (!zD) {
                    com.google.firebase.crashlytics.internal.g.f().m("Initialization marker file was not properly removed.");
                }
                return Boolean.valueOf(zD);
            } catch (Exception e10) {
                com.google.firebase.crashlytics.internal.g.f().e("Problem encountered deleting Crashlytics initialization marker.", e10);
                return Boolean.FALSE;
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsCore.java */
    class d implements Callable<Boolean> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() throws Exception {
            return Boolean.valueOf(t.this.f88600i.u());
        }
    }

    public t(com.google.firebase.g gVar, f0 f0Var, com.google.firebase.crashlytics.internal.a aVar, a0 a0Var, f6.b bVar, com.google.firebase.crashlytics.internal.analytics.a aVar2, com.google.firebase.crashlytics.internal.persistence.g gVar2, ExecutorService executorService, o oVar, com.google.firebase.crashlytics.internal.l lVar) {
        this.f88593b = gVar;
        this.f88594c = a0Var;
        this.f88592a = gVar.n();
        this.f88601j = f0Var;
        this.f88608q = aVar;
        this.f88603l = bVar;
        this.f88604m = aVar2;
        this.f88605n = executorService;
        this.f88602k = gVar2;
        this.f88606o = new p(executorService);
        this.f88607p = oVar;
        this.f88609r = lVar;
    }

    private void d() {
        try {
            this.f88599h = Boolean.TRUE.equals((Boolean) c1.f(this.f88606o.h(new d())));
        } catch (Exception unused) {
            this.f88599h = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @y5.a
    public Task<Void> i(com.google.firebase.crashlytics.internal.settings.j jVar) {
        s();
        try {
            this.f88603l.a(new f6.a() { // from class: com.google.firebase.crashlytics.internal.common.s
                @Override // f6.a
                public final void a(String str) {
                    this.f88583a.o(str);
                }
            });
            this.f88600i.W();
            if (!jVar.a().f89271b.f89278a) {
                com.google.firebase.crashlytics.internal.g.f().b("Collection of crash reports disabled in Crashlytics settings.");
                return Tasks.forException(new RuntimeException("Collection of crash reports disabled in Crashlytics settings."));
            }
            if (!this.f88600i.B(jVar)) {
                com.google.firebase.crashlytics.internal.g.f().m("Previous sessions could not be finalized.");
            }
            return this.f88600i.c0(jVar.b());
        } catch (Exception e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Crashlytics encountered a problem during asynchronous initialization.", e10);
            return Tasks.forException(e10);
        } finally {
            r();
        }
    }

    private void k(com.google.firebase.crashlytics.internal.settings.j jVar) {
        Future<?> futureSubmit = this.f88605n.submit(new b(jVar));
        com.google.firebase.crashlytics.internal.g.f().b("Crashlytics detected incomplete initialization on previous app launch. Will initialize synchronously.");
        try {
            futureSubmit.get(3L, TimeUnit.SECONDS);
        } catch (InterruptedException e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Crashlytics was interrupted during initialization.", e10);
        } catch (ExecutionException e11) {
            com.google.firebase.crashlytics.internal.g.f().e("Crashlytics encountered a problem during initialization.", e11);
        } catch (TimeoutException e12) {
            com.google.firebase.crashlytics.internal.g.f().e("Crashlytics timed out during initialization.", e12);
        }
    }

    public static String m() {
        return "19.0.3";
    }

    static boolean n(String str, boolean z10) {
        if (z10) {
            return !TextUtils.isEmpty(str);
        }
        com.google.firebase.crashlytics.internal.g.f().k("Configured not to require a build ID.");
        return true;
    }

    @androidx.annotation.o0
    public Task<Boolean> e() {
        return this.f88600i.o();
    }

    public Task<Void> f() {
        return this.f88600i.t();
    }

    public boolean g() {
        return this.f88599h;
    }

    boolean h() {
        return this.f88597f.c();
    }

    @y5.a
    public Task<Void> j(com.google.firebase.crashlytics.internal.settings.j jVar) {
        return c1.h(this.f88605n, new a(jVar));
    }

    r l() {
        return this.f88600i;
    }

    public void o(String str) {
        this.f88600i.g0(System.currentTimeMillis() - this.f88596e, str);
    }

    public void p(@androidx.annotation.o0 Throwable th) {
        this.f88600i.f0(Thread.currentThread(), th);
    }

    public void q(Throwable th) {
        com.google.firebase.crashlytics.internal.g.f().b("Recorded on-demand fatal events: " + this.f88595d.b());
        com.google.firebase.crashlytics.internal.g.f().b("Dropped on-demand fatal events: " + this.f88595d.a());
        this.f88600i.a0("com.crashlytics.on-demand.recorded-exceptions", Integer.toString(this.f88595d.b()));
        this.f88600i.a0("com.crashlytics.on-demand.dropped-exceptions", Integer.toString(this.f88595d.a()));
        this.f88600i.R(Thread.currentThread(), th);
    }

    void r() {
        this.f88606o.h(new c());
    }

    void s() {
        this.f88606o.b();
        this.f88597f.a();
        com.google.firebase.crashlytics.internal.g.f().k("Initialization marker file was created.");
    }

    public boolean t(com.google.firebase.crashlytics.internal.common.b bVar, com.google.firebase.crashlytics.internal.settings.j jVar) {
        if (!n(bVar.f88429b, k.i(this.f88592a, "com.crashlytics.RequireBuildId", true))) {
            throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
        }
        String string = new i(this.f88601j).toString();
        try {
            com.google.firebase.crashlytics.internal.persistence.g gVar = this.f88602k;
            this.f88598g = new u("crash_marker", gVar);
            this.f88597f = new u("initialization_marker", gVar);
            com.google.firebase.crashlytics.internal.metadata.n nVar = new com.google.firebase.crashlytics.internal.metadata.n(string, gVar, this.f88606o);
            com.google.firebase.crashlytics.internal.metadata.e eVar = new com.google.firebase.crashlytics.internal.metadata.e(this.f88602k);
            h6.a aVar = new h6.a(1024, new h6.c(10));
            this.f88609r.b(nVar);
            this.f88600i = new r(this.f88592a, this.f88606o, this.f88601j, this.f88594c, this.f88602k, this.f88598g, bVar, nVar, eVar, v0.m(this.f88592a, this.f88601j, this.f88602k, bVar, eVar, nVar, aVar, jVar, this.f88595d, this.f88607p), this.f88608q, this.f88604m, this.f88607p);
            boolean zH = h();
            d();
            this.f88600i.z(string, Thread.getDefaultUncaughtExceptionHandler(), jVar);
            if (!zH || !k.d(this.f88592a)) {
                com.google.firebase.crashlytics.internal.g.f().b("Successfully configured exception handler.");
                return true;
            }
            com.google.firebase.crashlytics.internal.g.f().b("Crashlytics did not finish previous background initialization. Initializing synchronously.");
            k(jVar);
            return false;
        } catch (Exception e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Crashlytics was not started due to an exception during initialization", e10);
            this.f88600i = null;
            return false;
        }
    }

    public Task<Void> u() {
        return this.f88600i.X();
    }

    public void v(@androidx.annotation.q0 Boolean bool) {
        this.f88594c.h(bool);
    }

    public void w(String str, String str2) {
        this.f88600i.Y(str, str2);
    }

    public void x(Map<String, String> map) {
        this.f88600i.Z(map);
    }

    public void y(String str, String str2) {
        this.f88600i.a0(str, str2);
    }

    public void z(String str) {
        this.f88600i.b0(str);
    }
}