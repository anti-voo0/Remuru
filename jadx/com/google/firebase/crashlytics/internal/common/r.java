package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.common.y;
import com.google.firebase.crashlytics.internal.model.g0;
import com.google.firebase.crashlytics.internal.model.h0;
import com.sand.airdroidkids.ProtectedSandApp;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: CrashlyticsController.java */
/* JADX INFO: loaded from: classes5.dex */
class r {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f88535z = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f88536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f88537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f88538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.metadata.n f88539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p f88540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final f0 f88541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.persistence.g f88542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.common.b f88543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.metadata.e f88544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.a f88545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.google.firebase.crashlytics.internal.analytics.a f88546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final o f88547l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v0 f88548m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y f88549n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.google.firebase.crashlytics.internal.settings.j f88550o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final TaskCompletionSource<Boolean> f88551p = new TaskCompletionSource<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final TaskCompletionSource<Boolean> f88552q = new TaskCompletionSource<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final TaskCompletionSource<Void> f88553r = new TaskCompletionSource<>();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final AtomicBoolean f88554s = new AtomicBoolean(false);
    private static final String A = "Crashlytics Android SDK/%s";
    private static final String B = "com.crashlytics.version-control-info";
    private static final String C = "version-control-info.textproto";
    private static final String D = "META-INF/";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    static final String f88529t = "fatal";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final String f88530u = "timestamp";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final String f88531v = "_ae";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    static final String f88532w = ".ae";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final String f88534y = "native-sessions";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    static final FilenameFilter f88533x = new q();

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class a implements y.a {
        a() {
        }

        @Override // com.google.firebase.crashlytics.internal.common.y.a
        public void a(@androidx.annotation.o0 com.google.firebase.crashlytics.internal.settings.j jVar, @androidx.annotation.o0 Thread thread, @androidx.annotation.o0 Throwable th) throws Throwable {
            r.this.L(jVar, thread, th);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class b implements Callable<Task<Void>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f88556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f88557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f88558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.firebase.crashlytics.internal.settings.j f88559d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f88560e;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements SuccessContinuation<com.google.firebase.crashlytics.internal.settings.d, Void> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Executor f88562a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f88563b;

            a(Executor executor, String str) {
                this.f88562a = executor;
                this.f88563b = str;
            }

            @Override // com.google.android.gms.tasks.SuccessContinuation
            @androidx.annotation.o0
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task<Void> then(@androidx.annotation.q0 com.google.firebase.crashlytics.internal.settings.d dVar) throws Exception {
                if (dVar != null) {
                    return Tasks.whenAll((Task<?>[]) new Task[]{r.this.Q(), r.this.f88548m.B(this.f88562a, b.this.f88560e ? this.f88563b : null)});
                }
                com.google.firebase.crashlytics.internal.g.f().m("Received null app settings, cannot send reports at crash time.");
                return Tasks.forResult(null);
            }
        }

        b(long j10, Throwable th, Thread thread, com.google.firebase.crashlytics.internal.settings.j jVar, boolean z10) {
            this.f88556a = j10;
            this.f88557b = th;
            this.f88558c = thread;
            this.f88559d = jVar;
            this.f88560e = z10;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> call() throws Exception {
            long j10 = this.f88556a / 1000;
            String strE = r.this.E();
            if (strE == null) {
                com.google.firebase.crashlytics.internal.g.f().d("Tried to write a fatal exception while no session was open.");
                return Tasks.forResult(null);
            }
            r.this.f88538c.a();
            r.this.f88548m.w(this.f88557b, this.f88558c, strE, j10);
            r.this.y(this.f88556a);
            r.this.v(this.f88559d);
            r.this.x(new i(r.this.f88541f).toString(), Boolean.valueOf(this.f88560e));
            if (!r.this.f88537b.d()) {
                return Tasks.forResult(null);
            }
            Executor executorC = r.this.f88540e.c();
            return this.f88559d.b().onSuccessTask(executorC, new a(executorC, strE));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class c implements SuccessContinuation<Void, Boolean> {
        c() {
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @androidx.annotation.o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Boolean> then(@androidx.annotation.q0 Void r12) throws Exception {
            return Tasks.forResult(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class d implements SuccessContinuation<Boolean, Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Task f88566a;

        /* JADX INFO: compiled from: CrashlyticsController.java */
        class a implements Callable<Task<Void>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Boolean f88568a;

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.common.r$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: CrashlyticsController.java */
            class C0935a implements SuccessContinuation<com.google.firebase.crashlytics.internal.settings.d, Void> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Executor f88570a;

                C0935a(Executor executor) {
                    this.f88570a = executor;
                }

                @Override // com.google.android.gms.tasks.SuccessContinuation
                @androidx.annotation.o0
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Task<Void> then(@androidx.annotation.q0 com.google.firebase.crashlytics.internal.settings.d dVar) throws Exception {
                    if (dVar == null) {
                        com.google.firebase.crashlytics.internal.g.f().m("Received null app settings at app startup. Cannot send cached reports");
                        return Tasks.forResult(null);
                    }
                    r.this.Q();
                    r.this.f88548m.A(this.f88570a);
                    r.this.f88553r.trySetResult(null);
                    return Tasks.forResult(null);
                }
            }

            a(Boolean bool) {
                this.f88568a = bool;
            }

            @Override // java.util.concurrent.Callable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Task<Void> call() throws Exception {
                if (this.f88568a.booleanValue()) {
                    com.google.firebase.crashlytics.internal.g.f().b("Sending cached crash reports...");
                    r.this.f88537b.c(this.f88568a.booleanValue());
                    Executor executorC = r.this.f88540e.c();
                    return d.this.f88566a.onSuccessTask(executorC, new C0935a(executorC));
                }
                com.google.firebase.crashlytics.internal.g.f().k("Deleting cached crash reports...");
                r.s(r.this.O());
                r.this.f88548m.z();
                r.this.f88553r.trySetResult(null);
                return Tasks.forResult(null);
            }
        }

        d(Task task) {
            this.f88566a = task;
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        @androidx.annotation.o0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Task<Void> then(@androidx.annotation.q0 Boolean bool) throws Exception {
            return r.this.f88540e.i(new a(bool));
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class e implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f88572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f88573b;

        e(long j10, String str) {
            this.f88572a = j10;
            this.f88573b = str;
        }

        public Void a() throws Exception {
            if (r.this.N()) {
                return null;
            }
            r.this.f88544i.g(this.f88572a, this.f88573b);
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class f implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f88575a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Throwable f88576b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Thread f88577c;

        f(long j10, Throwable th, Thread thread) {
            this.f88575a = j10;
            this.f88576b = th;
            this.f88577c = thread;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (r.this.N()) {
                return;
            }
            long j10 = this.f88575a / 1000;
            String strE = r.this.E();
            if (strE == null) {
                com.google.firebase.crashlytics.internal.g.f().m("Tried to write a non-fatal exception while no session was open.");
            } else {
                r.this.f88548m.x(this.f88576b, this.f88577c, strE, j10);
            }
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class g implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f88579a;

        g(String str) {
            this.f88579a = str;
        }

        public Void a() throws Exception {
            r.this.x(this.f88579a, Boolean.FALSE);
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    /* JADX INFO: compiled from: CrashlyticsController.java */
    class h implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f88581a;

        h(long j10) {
            this.f88581a = j10;
        }

        public Void a() throws Exception {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f88581a);
            r.this.f88546k.a("_ae", bundle);
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    r(Context context, p pVar, f0 f0Var, a0 a0Var, com.google.firebase.crashlytics.internal.persistence.g gVar, u uVar, com.google.firebase.crashlytics.internal.common.b bVar, com.google.firebase.crashlytics.internal.metadata.n nVar, com.google.firebase.crashlytics.internal.metadata.e eVar, v0 v0Var, com.google.firebase.crashlytics.internal.a aVar, com.google.firebase.crashlytics.internal.analytics.a aVar2, o oVar) {
        this.f88536a = context;
        this.f88540e = pVar;
        this.f88541f = f0Var;
        this.f88537b = a0Var;
        this.f88542g = gVar;
        this.f88538c = uVar;
        this.f88543h = bVar;
        this.f88539d = nVar;
        this.f88544i = eVar;
        this.f88545j = aVar;
        this.f88546k = aVar2;
        this.f88547l = oVar;
        this.f88548m = v0Var;
    }

    private void A(String str) {
        com.google.firebase.crashlytics.internal.g.f().k("Finalizing native report for session " + str);
        this.f88545j.b(str).getClass();
        if (!S(str, null, null)) {
            throw null;
        }
        com.google.firebase.crashlytics.internal.g.f().m("No native core present");
    }

    private static boolean C() {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private Context D() {
        return this.f88536a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.q0
    public String E() {
        SortedSet<String> sortedSetT = this.f88548m.t();
        if (sortedSetT.isEmpty()) {
            return null;
        }
        return sortedSetT.first();
    }

    private static long F() {
        return System.currentTimeMillis() / 1000;
    }

    @androidx.annotation.o0
    static List<i0> G(com.google.firebase.crashlytics.internal.h hVar, String str, com.google.firebase.crashlytics.internal.persistence.g gVar, byte[] bArr) {
        File fileR = gVar.r(str, "user-data");
        File fileR2 = gVar.r(str, "keys");
        File fileR3 = gVar.r(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.google.firebase.crashlytics.internal.common.h("logs_file", "logs", bArr));
        hVar.getClass();
        arrayList.add(new d0("crash_meta_file", "metadata", null));
        arrayList.add(new d0("session_meta_file", "session", null));
        arrayList.add(new d0("app_meta_file", "app", null));
        arrayList.add(new d0("device_meta_file", "device", null));
        arrayList.add(new d0("os_meta_file", "os", null));
        arrayList.add(T(hVar));
        arrayList.add(new d0("user_meta_file", "user", fileR));
        arrayList.add(new d0("keys_file", "keys", fileR2));
        arrayList.add(new d0("rollouts_file", "rollouts", fileR3));
        return arrayList;
    }

    private InputStream H(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader == null) {
            com.google.firebase.crashlytics.internal.g.f().m("Couldn't get Class Loader");
            return null;
        }
        InputStream inputStreamA = ProtectedSandApp.a(classLoader, str);
        if (inputStreamA != null) {
            return inputStreamA;
        }
        com.google.firebase.crashlytics.internal.g.f().g("No version control information found");
        return null;
    }

    private static long I(long j10) {
        return j10 / 1000;
    }

    private Task<Void> P(long j10) {
        if (C()) {
            com.google.firebase.crashlytics.internal.g.f().m("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return Tasks.forResult(null);
        }
        com.google.firebase.crashlytics.internal.g.f().b("Logging app exception event to Firebase Analytics");
        return Tasks.call(new ScheduledThreadPoolExecutor(1), new h(j10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Task<Void> Q() {
        ArrayList arrayList = new ArrayList();
        for (File file : O()) {
            try {
                arrayList.add(P(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                com.google.firebase.crashlytics.internal.g.f().m("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    private static boolean S(String str, File file, g0.a aVar) {
        if (file == null || !file.exists()) {
            com.google.firebase.crashlytics.internal.g.f().m("No minidump data found for session " + str);
        }
        if (aVar == null) {
            com.google.firebase.crashlytics.internal.g.f().g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    private static i0 T(com.google.firebase.crashlytics.internal.h hVar) {
        hVar.getClass();
        return new com.google.firebase.crashlytics.internal.common.h("minidump_file", "minidump", new byte[]{0});
    }

    private static byte[] V(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i10 = inputStream.read(bArr);
            if (i10 == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i10);
        }
    }

    static long b(long j10) {
        return j10 / 1000;
    }

    private Task<Boolean> d0() {
        if (this.f88537b.d()) {
            com.google.firebase.crashlytics.internal.g.f().b("Automatic data collection is enabled. Allowing upload.");
            this.f88551p.trySetResult(Boolean.FALSE);
            return Tasks.forResult(Boolean.TRUE);
        }
        com.google.firebase.crashlytics.internal.g.f().b("Automatic data collection is disabled.");
        com.google.firebase.crashlytics.internal.g.f().k("Notifying that unsent reports are available.");
        this.f88551p.trySetResult(Boolean.TRUE);
        Task taskOnSuccessTask = this.f88537b.j().onSuccessTask(new c());
        com.google.firebase.crashlytics.internal.g.f().b("Waiting for send/deleteUnsentReports to be called.");
        return c1.i(taskOnSuccessTask, this.f88552q.getTask());
    }

    private void e0(String str) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30) {
            com.google.firebase.crashlytics.internal.g.f().k("ANR feature enabled, but device is API " + i10);
            return;
        }
        List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f88536a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f88548m.y(str, historicalProcessExitReasons, new com.google.firebase.crashlytics.internal.metadata.e(this.f88542g, str), com.google.firebase.crashlytics.internal.metadata.n.j(str, this.f88542g, this.f88540e));
        } else {
            com.google.firebase.crashlytics.internal.g.f().k("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static h0.a p(f0 f0Var, com.google.firebase.crashlytics.internal.common.b bVar) {
        return h0.a.b(f0Var.f(), bVar.f88433f, bVar.f88434g, f0Var.a().c(), b0.b(bVar.f88431d).c(), bVar.f88435h);
    }

    private static h0.b q(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return h0.b.c(k.k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), k.b(context), ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize()), k.x(), k.l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static h0.c r() {
        return h0.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, k.z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void s(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            it.next().delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void w(boolean z10, com.google.firebase.crashlytics.internal.settings.j jVar) {
        String str;
        ArrayList arrayList = new ArrayList(this.f88548m.t());
        if (arrayList.size() <= z10) {
            com.google.firebase.crashlytics.internal.g.f().k("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z10 ? 1 : 0);
        if (jVar.a().f89271b.f89279b) {
            e0(str2);
        } else {
            com.google.firebase.crashlytics.internal.g.f().k("ANR feature disabled.");
        }
        if (this.f88545j.d(str2)) {
            A(str2);
        }
        if (z10 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f88547l.e(null);
            str = null;
        }
        this.f88548m.p(F(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(String str, Boolean bool) {
        long jF = F();
        com.google.firebase.crashlytics.internal.g.f().b("Opening a new session with ID " + str);
        this.f88545j.a(str, String.format(Locale.US, "Crashlytics Android SDK/%s", "19.0.3"), jF, com.google.firebase.crashlytics.internal.model.h0.b(p(this.f88541f, this.f88543h), r(), q(this.f88536a)));
        if (bool.booleanValue() && str != null) {
            this.f88539d.p(str);
        }
        this.f88544i.e(str);
        this.f88547l.e(str);
        this.f88548m.a(str, jF);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y(long j10) {
        try {
            if (this.f88542g.h(".ae" + j10).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().n("Could not create app exception marker file.", e10);
        }
    }

    boolean B(com.google.firebase.crashlytics.internal.settings.j jVar) {
        this.f88540e.b();
        if (N()) {
            com.google.firebase.crashlytics.internal.g.f().m("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        com.google.firebase.crashlytics.internal.g.f().k("Finalizing previously open sessions.");
        try {
            w(true, jVar);
            com.google.firebase.crashlytics.internal.g.f().k("Closed all previously open sessions.");
            return true;
        } catch (Exception e10) {
            com.google.firebase.crashlytics.internal.g.f().e("Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    com.google.firebase.crashlytics.internal.metadata.n J() {
        return this.f88539d;
    }

    String K() throws IOException {
        InputStream inputStreamH = H("META-INF/version-control-info.textproto");
        if (inputStreamH == null) {
            return null;
        }
        com.google.firebase.crashlytics.internal.g.f().b("Read version control info");
        return Base64.encodeToString(V(inputStreamH), 0);
    }

    void L(@androidx.annotation.o0 com.google.firebase.crashlytics.internal.settings.j jVar, @androidx.annotation.o0 Thread thread, @androidx.annotation.o0 Throwable th) throws Throwable {
        M(jVar, thread, th, false);
    }

    synchronized void M(@androidx.annotation.o0 com.google.firebase.crashlytics.internal.settings.j jVar, @androidx.annotation.o0 Thread thread, @androidx.annotation.o0 Throwable th, boolean z10) throws Throwable {
        try {
            try {
                com.google.firebase.crashlytics.internal.g.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                try {
                    c1.f(this.f88540e.i(new b(System.currentTimeMillis(), th, thread, jVar, z10)));
                } catch (TimeoutException unused) {
                    com.google.firebase.crashlytics.internal.g.f().d("Cannot send reports. Timed out while fetching settings.");
                } catch (Exception e10) {
                    com.google.firebase.crashlytics.internal.g.f().e("Error handling uncaught exception", e10);
                }
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    boolean N() {
        y yVar = this.f88549n;
        return yVar != null && yVar.a();
    }

    List<File> O() {
        return this.f88542g.i(f88533x);
    }

    void R(Thread thread, Throwable th) {
        com.google.firebase.crashlytics.internal.settings.j jVar = this.f88550o;
        if (jVar == null) {
            com.google.firebase.crashlytics.internal.g.f().m("settingsProvider not set");
        } else {
            M(jVar, thread, th, true);
        }
    }

    void U(String str) {
        this.f88540e.h(new g(str));
    }

    void W() {
        try {
            String strK = K();
            if (strK != null) {
                a0("com.crashlytics.version-control-info", strK);
                com.google.firebase.crashlytics.internal.g.f().g("Saved version control info");
            }
        } catch (IOException e10) {
            com.google.firebase.crashlytics.internal.g.f().n("Unable to save version control info", e10);
        }
    }

    Task<Void> X() {
        this.f88552q.trySetResult(Boolean.TRUE);
        return this.f88553r.getTask();
    }

    void Y(String str, String str2) {
        try {
            this.f88539d.m(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.f88536a;
            if (context != null && k.v(context)) {
                throw e10;
            }
            com.google.firebase.crashlytics.internal.g.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void Z(Map<String, String> map) {
        this.f88539d.n(map);
    }

    void a0(String str, String str2) {
        try {
            this.f88539d.o(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.f88536a;
            if (context != null && k.v(context)) {
                throw e10;
            }
            com.google.firebase.crashlytics.internal.g.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void b0(String str) {
        this.f88539d.q(str);
    }

    @SuppressLint({"TaskMainThread"})
    Task<Void> c0(Task<com.google.firebase.crashlytics.internal.settings.d> task) {
        if (this.f88548m.s()) {
            com.google.firebase.crashlytics.internal.g.f().k("Crash reports are available to be sent.");
            return d0().onSuccessTask(new d(task));
        }
        com.google.firebase.crashlytics.internal.g.f().k("No crash reports are available to be sent.");
        this.f88551p.trySetResult(Boolean.FALSE);
        return Tasks.forResult(null);
    }

    void f0(@androidx.annotation.o0 Thread thread, @androidx.annotation.o0 Throwable th) {
        this.f88540e.g(new f(System.currentTimeMillis(), th, thread));
    }

    void g0(long j10, String str) {
        this.f88540e.h(new e(j10, str));
    }

    @androidx.annotation.o0
    Task<Boolean> o() {
        if (this.f88554s.compareAndSet(false, true)) {
            return this.f88551p.getTask();
        }
        com.google.firebase.crashlytics.internal.g.f().m("checkForUnsentReports should only be called once per execution.");
        return Tasks.forResult(Boolean.FALSE);
    }

    Task<Void> t() {
        this.f88552q.trySetResult(Boolean.FALSE);
        return this.f88553r.getTask();
    }

    boolean u() {
        if (!this.f88538c.c()) {
            String strE = E();
            return strE != null && this.f88545j.d(strE);
        }
        com.google.firebase.crashlytics.internal.g.f().k("Found previous crash marker.");
        this.f88538c.d();
        return true;
    }

    void v(com.google.firebase.crashlytics.internal.settings.j jVar) {
        w(false, jVar);
    }

    void z(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, com.google.firebase.crashlytics.internal.settings.j jVar) {
        this.f88550o = jVar;
        U(str);
        y yVar = new y(new a(), jVar, uncaughtExceptionHandler, this.f88545j);
        this.f88549n = yVar;
        Thread.setDefaultUncaughtExceptionHandler(yVar);
    }
}