package androidx.work.impl;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.work.a1;
import androidx.work.c;
import androidx.work.d0;
import androidx.work.impl.model.x;
import androidx.work.impl.utils.ForceStopRunnable;
import com.google.common.util.concurrent.t1;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkManagerImpl.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class c1 extends androidx.work.a1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f65198o = 22;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f65199p = 23;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f65200q = 24;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f65205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.c f65206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private WorkDatabase f65207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.work.impl.utils.taskexecutor.b f65208e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<v> f65209f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private t f65210g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.work.impl.utils.h0 f65211h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f65212i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BroadcastReceiver.PendingResult f65213j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile androidx.work.multiprocess.e f65214k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final androidx.work.impl.constraints.trackers.n f65215l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final kotlinx.coroutines.r0 f65216m;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f65201r = "androidx.work.multiprocess.RemoteWorkManagerClient";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f65197n = androidx.work.d0.i("WorkManagerImpl");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static c1 f65202s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static c1 f65203t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Object f65204u = new Object();

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    class a implements i.a<List<x.c>, androidx.work.z0> {
        a() {
        }

        @Override // i.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public androidx.work.z0 apply(List<x.c> input) {
            if (input == null || input.size() <= 0) {
                return null;
            }
            return input.get(0).S();
        }
    }

    /* JADX INFO: compiled from: WorkManagerImpl.java */
    @androidx.annotation.x0(24)
    static class b {
        private b() {
        }

        static boolean a(Context context) {
            return context.isDeviceProtectedStorage();
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public c1(@androidx.annotation.o0 Context context, @androidx.annotation.o0 androidx.work.c configuration, @androidx.annotation.o0 androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @androidx.annotation.o0 WorkDatabase workDatabase, @androidx.annotation.o0 List<v> schedulers, @androidx.annotation.o0 t processor, @androidx.annotation.o0 androidx.work.impl.constraints.trackers.n trackers) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        androidx.work.d0.h(new d0.a(configuration.j()));
        this.f65205b = applicationContext;
        this.f65208e = workTaskExecutor;
        this.f65207d = workDatabase;
        this.f65210g = processor;
        this.f65215l = trackers;
        this.f65206c = configuration;
        this.f65209f = schedulers;
        kotlinx.coroutines.r0 r0VarL = d1.l(workTaskExecutor);
        this.f65216m = r0VarL;
        this.f65211h = new androidx.work.impl.utils.h0(this.f65207d);
        y.e(schedulers, this.f65210g, workTaskExecutor.d(), this.f65207d, configuration);
        this.f65208e.b(new ForceStopRunnable(applicationContext, this));
        e0.c(r0VarL, this.f65205b, configuration, workDatabase);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static void F(@androidx.annotation.o0 Context context, @androidx.annotation.o0 androidx.work.c configuration) {
        synchronized (f65204u) {
            try {
                c1 c1Var = f65202s;
                if (c1Var != null && f65203t != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c1Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f65203t == null) {
                        f65203t = d1.e(applicationContext, configuration);
                    }
                    f65202s = f65203t;
                }
            } finally {
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static boolean G() {
        return N() != null;
    }

    public static /* synthetic */ Unit J(c1 c1Var) {
        androidx.work.impl.background.systemjob.l.d(c1Var.M());
        c1Var.U().y0().I();
        y.f(c1Var.o(), c1Var.U(), c1Var.S());
        return Unit.f107790a;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Deprecated
    public static c1 N() {
        synchronized (f65204u) {
            try {
                c1 c1Var = f65202s;
                if (c1Var != null) {
                    return c1Var;
                }
                return f65203t;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static c1 O(@androidx.annotation.o0 Context context) {
        c1 c1VarN;
        synchronized (f65204u) {
            try {
                c1VarN = N();
                if (c1VarN == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (!(applicationContext instanceof c.InterfaceC0641c)) {
                        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                    }
                    F(applicationContext, ((c.InterfaceC0641c) applicationContext).a());
                    c1VarN = O(applicationContext);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1VarN;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static void a0(@androidx.annotation.q0 c1 delegate) {
        synchronized (f65204u) {
            f65202s = delegate;
        }
    }

    private void d0() {
        try {
            this.f65214k = (androidx.work.multiprocess.e) Class.forName("androidx.work.multiprocess.RemoteWorkManagerClient").getConstructor(Context.class, c1.class).newInstance(this.f65205b, this);
        } catch (Throwable unused) {
            androidx.work.d0.e().getClass();
        }
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public kotlinx.coroutines.flow.i<List<androidx.work.z0>> A(@androidx.annotation.o0 androidx.work.b1 workQuery) {
        return androidx.work.impl.model.h.a(this.f65207d.u0(), this.f65208e.a(), androidx.work.impl.utils.k0.b(workQuery));
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public t1<List<androidx.work.z0>> B(@androidx.annotation.o0 String uniqueWorkName) {
        return androidx.work.impl.utils.m0.d(this.f65207d, this.f65208e, uniqueWorkName);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public kotlinx.coroutines.flow.i<List<androidx.work.z0>> C(@androidx.annotation.o0 String uniqueWorkName) {
        return androidx.work.impl.model.z.c(this.f65207d.y0(), this.f65208e.a(), uniqueWorkName);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.lifecycle.v0<List<androidx.work.z0>> D(@androidx.annotation.o0 String uniqueWorkName) {
        return androidx.work.impl.utils.r.a(this.f65207d.y0().s(uniqueWorkName), androidx.work.impl.model.x.B, this.f65208e);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.lifecycle.v0<List<androidx.work.z0>> E(@androidx.annotation.o0 androidx.work.b1 workQuery) {
        return androidx.work.impl.utils.r.a(this.f65207d.u0().b(androidx.work.impl.utils.k0.b(workQuery)), androidx.work.impl.model.x.B, this.f65208e);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 H() {
        return androidx.work.impl.utils.j0.a(this.f65207d, this.f65206c, this.f65208e);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public t1<a1.b> I(@androidx.annotation.o0 androidx.work.c1 request) {
        return h1.e(this, request);
    }

    public void K() {
        d1.b(this);
    }

    @androidx.annotation.o0
    public g0 L(@androidx.annotation.o0 String uniqueWorkName, @androidx.annotation.o0 androidx.work.n existingPeriodicWorkPolicy, @androidx.annotation.o0 androidx.work.p0 periodicWork) {
        return new g0(this, uniqueWorkName, existingPeriodicWorkPolicy == androidx.work.n.KEEP ? androidx.work.o.KEEP : androidx.work.o.REPLACE, Collections.singletonList(periodicWork), null);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public Context M() {
        return this.f65205b;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.work.impl.utils.h0 P() {
        return this.f65211h;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public t Q() {
        return this.f65210g;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.work.multiprocess.e R() {
        if (this.f65214k == null) {
            synchronized (f65204u) {
                try {
                    if (this.f65214k == null) {
                        d0();
                        if (this.f65214k == null && !TextUtils.isEmpty(this.f65206c.c())) {
                            throw new IllegalStateException("Invalid multiprocess configuration. Define an `implementation` dependency on :work:work-multiprocess library");
                        }
                    }
                } finally {
                }
            }
        }
        return this.f65214k;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public List<v> S() {
        return this.f65209f;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.work.impl.constraints.trackers.n T() {
        return this.f65215l;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public WorkDatabase U() {
        return this.f65207d;
    }

    androidx.lifecycle.v0<List<androidx.work.z0>> V(@androidx.annotation.o0 List<String> workSpecIds) {
        return androidx.work.impl.utils.r.a(this.f65207d.y0().y(workSpecIds), androidx.work.impl.model.x.B, this.f65208e);
    }

    @androidx.annotation.o0
    kotlinx.coroutines.r0 W() {
        return this.f65216m;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public androidx.work.impl.utils.taskexecutor.b X() {
        return this.f65208e;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void Y() {
        synchronized (f65204u) {
            try {
                this.f65212i = true;
                BroadcastReceiver.PendingResult pendingResult = this.f65213j;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f65213j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void Z() {
        androidx.work.x0.a(o().n(), "ReschedulingWork", new Function0() { // from class: androidx.work.impl.b1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c1.J(this.f65059a);
            }
        });
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.y0 b(@androidx.annotation.o0 String uniqueWorkName, @androidx.annotation.o0 androidx.work.o existingWorkPolicy, @androidx.annotation.o0 List<androidx.work.h0> requests) {
        if (requests.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        return new g0(this, uniqueWorkName, existingWorkPolicy, requests, null);
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void b0(@androidx.annotation.o0 BroadcastReceiver.PendingResult rescheduleReceiverResult) {
        synchronized (f65204u) {
            try {
                BroadcastReceiver.PendingResult pendingResult = this.f65213j;
                if (pendingResult != null) {
                    pendingResult.finish();
                }
                this.f65213j = rescheduleReceiverResult;
                if (this.f65212i) {
                    rescheduleReceiverResult.finish();
                    this.f65213j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public void c0(@androidx.annotation.o0 androidx.work.impl.model.p id2, int reason) {
        this.f65208e.b(new androidx.work.impl.utils.n0(this.f65210g, new z(id2), true, reason));
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.y0 d(@androidx.annotation.o0 List<androidx.work.h0> requests) {
        if (requests.isEmpty()) {
            throw new IllegalArgumentException("beginWith needs at least one OneTimeWorkRequest.");
        }
        return new g0(this, requests);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 e() {
        return androidx.work.impl.utils.d.e(this);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 f(@androidx.annotation.o0 final String tag) {
        return androidx.work.impl.utils.d.j(tag, this);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 g(@androidx.annotation.o0 String uniqueWorkName) {
        return androidx.work.impl.utils.d.g(uniqueWorkName, this);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 h(@androidx.annotation.o0 UUID id2) {
        return androidx.work.impl.utils.d.f(id2, this);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public PendingIntent i(@androidx.annotation.o0 UUID id2) {
        return PendingIntent.getService(this.f65205b, 0, androidx.work.impl.foreground.b.c(this.f65205b, id2.toString()), Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 k(@androidx.annotation.o0 List<? extends androidx.work.c1> requests) {
        if (requests.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new g0(this, requests).c();
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 l(@androidx.annotation.o0 String uniqueWorkName, @androidx.annotation.o0 androidx.work.n existingPeriodicWorkPolicy, @androidx.annotation.o0 androidx.work.p0 request) {
        return existingPeriodicWorkPolicy == androidx.work.n.UPDATE ? h1.c(this, uniqueWorkName, request) : L(uniqueWorkName, existingPeriodicWorkPolicy, request).c();
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.j0 n(@androidx.annotation.o0 String uniqueWorkName, @androidx.annotation.o0 androidx.work.o existingWorkPolicy, @androidx.annotation.o0 List<androidx.work.h0> requests) {
        return new g0(this, uniqueWorkName, existingWorkPolicy, requests, null).c();
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.work.c o() {
        return this.f65206c;
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public t1<Long> r() {
        final androidx.work.impl.utils.h0 h0Var = this.f65211h;
        androidx.work.impl.utils.taskexecutor.a aVarD = this.f65208e.d();
        Objects.requireNonNull(h0Var);
        return androidx.work.a0.f(aVarD, "getLastCancelAllTimeMillis", new Function0() { // from class: androidx.work.impl.a1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(h0Var.b());
            }
        });
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.lifecycle.v0<Long> s() {
        return this.f65211h.c();
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public t1<androidx.work.z0> t(@androidx.annotation.o0 UUID id2) {
        return androidx.work.impl.utils.m0.c(this.f65207d, this.f65208e, id2);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public kotlinx.coroutines.flow.i<androidx.work.z0> u(@androidx.annotation.o0 UUID id2) {
        return androidx.work.impl.model.z.b(U().y0(), id2);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.lifecycle.v0<androidx.work.z0> v(@androidx.annotation.o0 UUID id2) {
        return androidx.work.impl.utils.r.a(this.f65207d.y0().y(Collections.singletonList(id2.toString())), new a(), this.f65208e);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public t1<List<androidx.work.z0>> w(@androidx.annotation.o0 androidx.work.b1 workQuery) {
        return androidx.work.impl.utils.m0.e(this.f65207d, this.f65208e, workQuery);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public t1<List<androidx.work.z0>> x(@androidx.annotation.o0 String tag) {
        return androidx.work.impl.utils.m0.b(this.f65207d, this.f65208e, tag);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public kotlinx.coroutines.flow.i<List<androidx.work.z0>> y(@androidx.annotation.o0 String tag) {
        return androidx.work.impl.model.z.d(this.f65207d.y0(), this.f65208e.a(), tag);
    }

    @Override // androidx.work.a1
    @androidx.annotation.o0
    public androidx.lifecycle.v0<List<androidx.work.z0>> z(@androidx.annotation.o0 String tag) {
        return androidx.work.impl.utils.r.a(this.f65207d.y0().u(tag), androidx.work.impl.model.x.B, this.f65208e);
    }
}