package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.work.d0;
import androidx.work.impl.a0;
import androidx.work.impl.model.p;
import androidx.work.impl.t;
import androidx.work.impl.utils.p0;
import androidx.work.impl.utils.w0;
import androidx.work.impl.x0;
import androidx.work.impl.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: SystemAlarmDispatcher.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class g implements androidx.work.impl.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f65153o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f65154a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final androidx.work.impl.utils.taskexecutor.b f65155b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final w0 f65156c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t f65157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.impl.c1 f65158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final androidx.work.impl.background.systemalarm.b f65159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final List<Intent> f65160g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    Intent f65161h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @q0
    private c f65162i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a0 f65163j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x0 f65164k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f65151m = "ProcessCommand";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f65152n = "KEY_START_ID";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final String f65150l = d0.i("SystemAlarmDispatcher");

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (g.this.f65160g) {
                g gVar = g.this;
                gVar.f65161h = gVar.f65160g.get(0);
            }
            Intent intent = g.this.f65161h;
            if (intent != null) {
                String action = intent.getAction();
                int intExtra = g.this.f65161h.getIntExtra("KEY_START_ID", 0);
                d0 d0VarE = d0.e();
                String str = g.f65150l;
                Objects.toString(g.this.f65161h);
                d0VarE.getClass();
                PowerManager.WakeLock wakeLockB = p0.b(g.this.f65154a, action + " (" + intExtra + ")");
                try {
                    try {
                        d0 d0VarE2 = d0.e();
                        wakeLockB.toString();
                        d0VarE2.getClass();
                        wakeLockB.acquire();
                        g gVar2 = g.this;
                        gVar2.f65159f.q(gVar2.f65161h, intExtra, gVar2);
                        d0 d0VarE3 = d0.e();
                        wakeLockB.toString();
                        d0VarE3.getClass();
                        wakeLockB.release();
                        g.this.f65155b.c().execute(new d(g.this));
                    } catch (Throwable th) {
                        d0 d0VarE4 = d0.e();
                        String str2 = g.f65150l;
                        wakeLockB.toString();
                        d0VarE4.getClass();
                        wakeLockB.release();
                        g.this.f65155b.c().execute(new d(g.this));
                        throw th;
                    }
                } catch (Throwable unused) {
                    d0 d0VarE5 = d0.e();
                    String str3 = g.f65150l;
                    d0VarE5.getClass();
                    d0 d0VarE6 = d0.e();
                    wakeLockB.toString();
                    d0VarE6.getClass();
                    wakeLockB.release();
                    g.this.f65155b.c().execute(new d(g.this));
                }
            }
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f65166a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Intent f65167b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f65168c;

        b(@o0 g dispatcher, @o0 Intent intent, int startId) {
            this.f65166a = dispatcher;
            this.f65167b = intent;
            this.f65168c = startId;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f65166a.a(this.f65167b, this.f65168c);
        }
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    interface c {
        void b();
    }

    /* JADX INFO: compiled from: SystemAlarmDispatcher.java */
    static class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f65169a;

        d(@o0 g dispatcher) {
            this.f65169a = dispatcher;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f65169a.c();
        }
    }

    g(@o0 Context context) {
        this(context, null, null, null);
    }

    private void b() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    @l0
    private boolean j(@o0 String action) {
        b();
        synchronized (this.f65160g) {
            try {
                Iterator<Intent> it = this.f65160g.iterator();
                while (it.hasNext()) {
                    if (action.equals(it.next().getAction())) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @l0
    private void l() {
        b();
        PowerManager.WakeLock wakeLockB = p0.b(this.f65154a, "ProcessCommand");
        try {
            wakeLockB.acquire();
            this.f65158e.X().b(new a());
        } finally {
            wakeLockB.release();
        }
    }

    @l0
    public boolean a(@o0 final Intent intent, final int startId) {
        d0 d0VarE = d0.e();
        Objects.toString(intent);
        d0VarE.getClass();
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            d0.e().getClass();
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action) && j("ACTION_CONSTRAINTS_CHANGED")) {
            return false;
        }
        intent.putExtra("KEY_START_ID", startId);
        synchronized (this.f65160g) {
            try {
                boolean zIsEmpty = this.f65160g.isEmpty();
                this.f65160g.add(intent);
                if (zIsEmpty) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    @l0
    void c() {
        d0.e().getClass();
        b();
        synchronized (this.f65160g) {
            try {
                if (this.f65161h != null) {
                    d0 d0VarE = d0.e();
                    Objects.toString(this.f65161h);
                    d0VarE.getClass();
                    if (!this.f65160g.remove(0).equals(this.f65161h)) {
                        throw new IllegalStateException("Dequeue-d command is not the first.");
                    }
                    this.f65161h = null;
                }
                androidx.work.impl.utils.taskexecutor.a aVarD = this.f65155b.d();
                if (!this.f65159f.p() && this.f65160g.isEmpty() && !aVarD.X1()) {
                    d0.e().getClass();
                    c cVar = this.f65162i;
                    if (cVar != null) {
                        cVar.b();
                    }
                } else if (!this.f65160g.isEmpty()) {
                    l();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.f
    public void d(@o0 p id2, boolean needsReschedule) {
        this.f65155b.c().execute(new b(this, androidx.work.impl.background.systemalarm.b.c(this.f65154a, id2, needsReschedule), 0));
    }

    t e() {
        return this.f65157d;
    }

    androidx.work.impl.utils.taskexecutor.b f() {
        return this.f65155b;
    }

    androidx.work.impl.c1 g() {
        return this.f65158e;
    }

    w0 h() {
        return this.f65156c;
    }

    x0 i() {
        return this.f65164k;
    }

    void k() {
        d0.e().getClass();
        this.f65157d.n(this);
        this.f65162i = null;
    }

    void m(@o0 c listener) {
        if (this.f65162i != null) {
            d0.e().getClass();
        } else {
            this.f65162i = listener;
        }
    }

    @m1
    g(@o0 Context context, @q0 t processor, @q0 androidx.work.impl.c1 workManager, @q0 x0 launcher) {
        Context applicationContext = context.getApplicationContext();
        this.f65154a = applicationContext;
        this.f65163j = a0.create();
        workManager = workManager == null ? androidx.work.impl.c1.O(context) : workManager;
        this.f65158e = workManager;
        this.f65159f = new androidx.work.impl.background.systemalarm.b(applicationContext, workManager.o().a(), this.f65163j);
        this.f65156c = new w0(workManager.o().k());
        processor = processor == null ? workManager.Q() : processor;
        this.f65157d = processor;
        androidx.work.impl.utils.taskexecutor.b bVarX = workManager.X();
        this.f65155b = bVarX;
        this.f65164k = launcher == null ? new z0(processor, bVarX) : launcher;
        processor.e(this);
        this.f65160g = new ArrayList();
        this.f65161h = null;
    }
}