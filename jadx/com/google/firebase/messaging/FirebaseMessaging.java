package com.google.firebase.messaging;

import android.annotation.SuppressLint;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.a1;
import com.google.firebase.messaging.e1;
import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import q6.a;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f89618r = 30;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.b0("FirebaseMessaging.class")
    private static e1 f89621u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.b0("FirebaseMessaging.class")
    @androidx.annotation.m1
    static ScheduledExecutorService f89623w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.g f89624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private final q6.a f89625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f89626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i0 f89627d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a1 f89628e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f89629f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f89630g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f89631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Task<j1> f89632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final o0 f89633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private boolean f89634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f89635l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f89616p = "app";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Deprecated
    public static final String f89617q = "FCM";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final String f89620t = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String f89613m = "FirebaseMessaging";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final String f89614n = "com.google.android.gms";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f89615o = "com.google.android.gcm.intent.SEND";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f89619s = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.m1
    static r6.b<com.google.android.datatransport.m> f89622v = new x();

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final String f89636f = "firebase_messaging_auto_init_enabled";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final String f89637g = "com.google.firebase.messaging";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final String f89638h = "auto_init";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final o6.d f89639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.b0("this")
        private boolean f89640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.annotation.b0("this")
        private o6.b<com.google.firebase.c> f89641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.annotation.b0("this")
        private Boolean f89642d;

        a(o6.d dVar) {
            this.f89639a = dVar;
        }

        public static /* synthetic */ void a(a aVar, o6.a aVar2) {
            if (aVar.c()) {
                FirebaseMessaging.this.U();
            }
        }

        @androidx.annotation.q0
        private Boolean d() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextN = FirebaseMessaging.this.f89624a.n();
            SharedPreferences sharedPreferences = contextN.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextN.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextN.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f89640b) {
                    return;
                }
                Boolean boolD = d();
                this.f89642d = boolD;
                if (boolD == null) {
                    o6.b<com.google.firebase.c> bVar = new o6.b() { // from class: com.google.firebase.messaging.f0
                        @Override // o6.b
                        public final void a(o6.a aVar) {
                            FirebaseMessaging.a.a(this.f89864a, aVar);
                        }
                    };
                    this.f89641c = bVar;
                    this.f89639a.c(com.google.firebase.c.class, bVar);
                }
                this.f89640b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f89642d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f89624a.A();
        }

        synchronized void e(boolean z10) {
            try {
                b();
                o6.b<com.google.firebase.c> bVar = this.f89641c;
                if (bVar != null) {
                    this.f89639a.b(com.google.firebase.c.class, bVar);
                    this.f89641c = null;
                }
                SharedPreferences.Editor editorEdit = FirebaseMessaging.this.f89624a.n().getSharedPreferences("com.google.firebase.messaging", 0).edit();
                editorEdit.putBoolean("auto_init", z10);
                editorEdit.apply();
                if (z10) {
                    FirebaseMessaging.this.U();
                }
                this.f89642d = Boolean.valueOf(z10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    FirebaseMessaging(com.google.firebase.g gVar, @androidx.annotation.q0 q6.a aVar, r6.b<com.google.firebase.platforminfo.i> bVar, r6.b<com.google.firebase.heartbeatinfo.k> bVar2, com.google.firebase.installations.k kVar, r6.b<com.google.android.datatransport.m> bVar3, o6.d dVar) {
        this(gVar, aVar, bVar, bVar2, kVar, bVar3, dVar, new o0(gVar.n()));
    }

    private String A() {
        return "[DEFAULT]".equals(this.f89624a.r()) ? "" : this.f89624a.t();
    }

    @androidx.annotation.q0
    public static com.google.android.datatransport.m E() {
        return f89622v.get();
    }

    private void F() {
        this.f89627d.f().addOnSuccessListener(this.f89630g, new OnSuccessListener() { // from class: com.google.firebase.messaging.b0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.j(this.f89721a, (CloudMessage) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        u0.c(this.f89626c);
        w0.f(this.f89626c, this.f89627d, S());
        if (S()) {
            F();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(String str) {
        if ("[DEFAULT]".equals(this.f89624a.r())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                this.f89624a.r();
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new m(this.f89626c).i(intent);
        }
    }

    private static /* synthetic */ com.google.android.datatransport.m L() {
        return null;
    }

    private static /* synthetic */ com.google.android.datatransport.m M() {
        return null;
    }

    private boolean S() {
        u0.c(this.f89626c);
        if (!u0.d(this.f89626c)) {
            return false;
        }
        if (this.f89624a.l(com.google.firebase.analytics.connector.a.class) != null) {
            return true;
        }
        return m0.a() && f89622v != null;
    }

    private synchronized void T() {
        if (!this.f89634k) {
            W(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U() {
        q6.a aVar = this.f89625b;
        if (aVar != null) {
            aVar.a();
        } else if (X(C())) {
            T();
        }
    }

    public static /* synthetic */ Task b(FirebaseMessaging firebaseMessaging, String str, e1.a aVar, String str2) {
        z(firebaseMessaging.f89626c).g(firebaseMessaging.A(), str, str2, firebaseMessaging.f89633j.a());
        if (aVar == null || !str2.equals(aVar.f89857a)) {
            firebaseMessaging.H(str2);
        }
        return Tasks.forResult(str2);
    }

    public static /* synthetic */ void c(FirebaseMessaging firebaseMessaging) {
        if (firebaseMessaging.I()) {
            firebaseMessaging.U();
        }
    }

    public static /* synthetic */ void e(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            taskCompletionSource.setResult(firebaseMessaging.r());
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    public static /* synthetic */ void f(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            firebaseMessaging.f89625b.b(o0.c(firebaseMessaging.f89624a), "FCM");
            taskCompletionSource.setResult(null);
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    @Keep
    @androidx.annotation.o0
    static synchronized FirebaseMessaging getInstance(@androidx.annotation.o0 com.google.firebase.g gVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) gVar.l(FirebaseMessaging.class);
        Preconditions.checkNotNull(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static /* synthetic */ com.google.android.datatransport.m h() {
        return null;
    }

    public static /* synthetic */ void j(FirebaseMessaging firebaseMessaging, CloudMessage cloudMessage) {
        firebaseMessaging.getClass();
        if (cloudMessage != null) {
            m0.y(cloudMessage.getIntent());
            firebaseMessaging.F();
        }
    }

    public static /* synthetic */ com.google.android.datatransport.m k() {
        return null;
    }

    public static /* synthetic */ void m(FirebaseMessaging firebaseMessaging, j1 j1Var) {
        if (firebaseMessaging.I()) {
            j1Var.q();
        }
    }

    public static /* synthetic */ void o(FirebaseMessaging firebaseMessaging, TaskCompletionSource taskCompletionSource) {
        firebaseMessaging.getClass();
        try {
            Tasks.await(firebaseMessaging.f89627d.c());
            z(firebaseMessaging.f89626c).d(firebaseMessaging.A(), o0.c(firebaseMessaging.f89624a));
            taskCompletionSource.setResult(null);
        } catch (Exception e10) {
            taskCompletionSource.setException(e10);
        }
    }

    @androidx.annotation.m1
    static synchronized void s() {
        f89621u = null;
    }

    static void t() {
        f89622v = new w();
    }

    @androidx.annotation.o0
    public static synchronized FirebaseMessaging y() {
        return getInstance(com.google.firebase.g.p());
    }

    @androidx.annotation.o0
    private static synchronized e1 z(Context context) {
        try {
            if (f89621u == null) {
                f89621u = new e1(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f89621u;
    }

    @androidx.annotation.o0
    public Task<String> B() {
        q6.a aVar = this.f89625b;
        if (aVar != null) {
            return aVar.d();
        }
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f89630g.execute(new Runnable() { // from class: com.google.firebase.messaging.a0
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.e(this.f89713a, taskCompletionSource);
            }
        });
        return taskCompletionSource.getTask();
    }

    @androidx.annotation.q0
    @androidx.annotation.m1
    e1.a C() {
        return z(this.f89626c).e(A(), o0.c(this.f89624a));
    }

    Task<j1> D() {
        return this.f89632i;
    }

    public boolean I() {
        return this.f89629f.c();
    }

    @androidx.annotation.m1
    boolean J() {
        return this.f89633j.g();
    }

    public boolean K() {
        return u0.d(this.f89626c);
    }

    @Deprecated
    public void N(@androidx.annotation.o0 RemoteMessage remoteMessage) {
        if (TextUtils.isEmpty(remoteMessage.getTo())) {
            throw new IllegalArgumentException("Missing 'to'");
        }
        Intent intent = new Intent("com.google.android.gcm.intent.SEND");
        Intent intent2 = new Intent();
        intent2.setPackage("com.google.example.invalidpackage");
        intent.putExtra("app", PendingIntent.getBroadcast(this.f89626c, 0, intent2, 67108864));
        intent.setPackage("com.google.android.gms");
        intent.putExtras(remoteMessage.f89654a);
        this.f89626c.sendOrderedBroadcast(intent, "com.google.android.gtalkservice.permission.GTALK_SERVICE");
    }

    public void O(boolean z10) {
        this.f89629f.e(z10);
    }

    public void P(boolean z10) {
        m0.B(z10);
        w0.f(this.f89626c, this.f89627d, S());
    }

    @androidx.annotation.o0
    public Task<Void> Q(boolean z10) {
        return u0.e(this.f89630g, this.f89626c, z10).addOnSuccessListener(new androidx.media3.exoplayer.dash.offline.b(), new OnSuccessListener() { // from class: com.google.firebase.messaging.z
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging firebaseMessaging = this.f90072a;
                w0.f(firebaseMessaging.f89626c, firebaseMessaging.f89627d, firebaseMessaging.S());
            }
        });
    }

    synchronized void R(boolean z10) {
        this.f89634k = z10;
    }

    @androidx.annotation.o0
    @SuppressLint({"TaskMainThread"})
    public Task<Void> V(@androidx.annotation.o0 final String str) {
        return this.f89632i.onSuccessTask(new SuccessContinuation() { // from class: com.google.firebase.messaging.q
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return ((j1) obj).r(str);
            }
        });
    }

    synchronized void W(long j10) {
        w(new f1(this, Math.min(Math.max(f89618r, 2 * j10), f89619s)), j10);
        this.f89634k = true;
    }

    @androidx.annotation.m1
    boolean X(@androidx.annotation.q0 e1.a aVar) {
        return aVar == null || aVar.b(this.f89633j.a());
    }

    @androidx.annotation.o0
    @SuppressLint({"TaskMainThread"})
    public Task<Void> Y(@androidx.annotation.o0 final String str) {
        return this.f89632i.onSuccessTask(new SuccessContinuation() { // from class: com.google.firebase.messaging.c0
            @Override // com.google.android.gms.tasks.SuccessContinuation
            public final Task then(Object obj) {
                return ((j1) obj).u(str);
            }
        });
    }

    String r() throws IOException {
        q6.a aVar = this.f89625b;
        if (aVar != null) {
            try {
                return (String) Tasks.await(aVar.d());
            } catch (InterruptedException | ExecutionException e10) {
                throw new IOException(e10);
            }
        }
        final e1.a aVarC = C();
        if (!X(aVarC)) {
            return aVarC.f89857a;
        }
        final String strC = o0.c(this.f89624a);
        try {
            return (String) Tasks.await(this.f89628e.b(strC, new a1.a() { // from class: com.google.firebase.messaging.d0
                @Override // com.google.firebase.messaging.a1.a
                public final Task start() {
                    FirebaseMessaging firebaseMessaging = this.f89755a;
                    return firebaseMessaging.f89627d.g().onSuccessTask(firebaseMessaging.f89631h, new SuccessContinuation() { // from class: com.google.firebase.messaging.y
                        @Override // com.google.android.gms.tasks.SuccessContinuation
                        public final Task then(Object obj) {
                            return FirebaseMessaging.b(firebaseMessaging, str, aVar, (String) obj);
                        }
                    });
                }
            }));
        } catch (InterruptedException | ExecutionException e11) {
            throw new IOException(e11);
        }
    }

    @androidx.annotation.o0
    public Task<Void> u() {
        if (this.f89625b != null) {
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            this.f89630g.execute(new Runnable() { // from class: com.google.firebase.messaging.e0
                @Override // java.lang.Runnable
                public final void run() {
                    FirebaseMessaging.f(this.f89846a, taskCompletionSource);
                }
            });
            return taskCompletionSource.getTask();
        }
        if (C() == null) {
            return Tasks.forResult(null);
        }
        final TaskCompletionSource taskCompletionSource2 = new TaskCompletionSource();
        n.f().execute(new Runnable() { // from class: com.google.firebase.messaging.r
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.o(this.f90009a, taskCompletionSource2);
            }
        });
        return taskCompletionSource2.getTask();
    }

    @androidx.annotation.o0
    public boolean v() {
        return m0.a();
    }

    @SuppressLint({"ThreadPoolCreation"})
    void w(Runnable runnable, long j10) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f89623w == null) {
                    f89623w = new ScheduledThreadPoolExecutor(1, new NamedThreadFactory("TAG"));
                }
                f89623w.schedule(runnable, j10, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context x() {
        return this.f89626c;
    }

    FirebaseMessaging(com.google.firebase.g gVar, @androidx.annotation.q0 q6.a aVar, r6.b<com.google.firebase.platforminfo.i> bVar, r6.b<com.google.firebase.heartbeatinfo.k> bVar2, com.google.firebase.installations.k kVar, r6.b<com.google.android.datatransport.m> bVar3, o6.d dVar, o0 o0Var) {
        this(gVar, aVar, bVar3, dVar, o0Var, new i0(gVar, o0Var, bVar, bVar2, kVar), n.h(), n.d(), n.c());
    }

    FirebaseMessaging(com.google.firebase.g gVar, @androidx.annotation.q0 q6.a aVar, r6.b<com.google.android.datatransport.m> bVar, o6.d dVar, o0 o0Var, i0 i0Var, Executor executor, Executor executor2, Executor executor3) {
        this.f89634k = false;
        f89622v = bVar;
        this.f89624a = gVar;
        this.f89625b = aVar;
        this.f89629f = new a(dVar);
        Context contextN = gVar.n();
        this.f89626c = contextN;
        p pVar = new p();
        this.f89635l = pVar;
        this.f89633j = o0Var;
        this.f89627d = i0Var;
        this.f89628e = new a1(executor);
        this.f89630g = executor2;
        this.f89631h = executor3;
        Context contextN2 = gVar.n();
        if (contextN2 instanceof Application) {
            ((Application) contextN2).registerActivityLifecycleCallbacks(pVar);
        } else {
            Objects.toString(contextN2);
        }
        if (aVar != null) {
            aVar.c(new a.InterfaceC1298a() { // from class: com.google.firebase.messaging.s
                @Override // q6.a.InterfaceC1298a
                public final void a(String str) {
                    this.f90053a.H(str);
                }
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                FirebaseMessaging.c(this.f90054a);
            }
        });
        Task<j1> taskF = j1.f(this, o0Var, i0Var, contextN, n.i());
        this.f89632i = taskF;
        taskF.addOnSuccessListener(executor2, new OnSuccessListener() { // from class: com.google.firebase.messaging.u
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                FirebaseMessaging.m(this.f90061a, (j1) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f90063a.G();
            }
        });
    }
}