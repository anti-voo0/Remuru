package androidx.work.impl.background.greedy;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.work.d0;
import androidx.work.e;
import androidx.work.impl.a0;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.f;
import androidx.work.impl.constraints.i;
import androidx.work.impl.constraints.j;
import androidx.work.impl.constraints.trackers.n;
import androidx.work.impl.model.p;
import androidx.work.impl.model.x;
import androidx.work.impl.t;
import androidx.work.impl.utils.i0;
import androidx.work.impl.v;
import androidx.work.impl.x0;
import androidx.work.impl.z;
import androidx.work.t0;
import androidx.work.z0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import kotlinx.coroutines.m2;

/* JADX INFO: compiled from: GreedyScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class b implements v, f, androidx.work.impl.f {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f65067o = d0.i("GreedyScheduler");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f65068p = 5;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65069a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.impl.background.greedy.a f65071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f65072d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t f65075g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final x0 f65076h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final androidx.work.c f65077i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Boolean f65079k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final i f65080l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final androidx.work.impl.utils.taskexecutor.b f65081m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final d f65082n;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p, m2> f65070b = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f65073e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a0 f65074f = a0.create();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Map<p, C0645b> f65078j = new HashMap();

    /* JADX INFO: renamed from: androidx.work.impl.background.greedy.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GreedyScheduler.java */
    private static class C0645b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f65083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f65084b;

        private C0645b(int runAttemptCount, long timeStamp) {
            this.f65083a = runAttemptCount;
            this.f65084b = timeStamp;
        }
    }

    public b(@o0 Context context, @o0 androidx.work.c configuration, @o0 n trackers, @o0 t processor, @o0 x0 workLauncher, @o0 androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        this.f65069a = context;
        t0 t0VarK = configuration.k();
        this.f65071c = new androidx.work.impl.background.greedy.a(this, t0VarK, configuration.a());
        this.f65082n = new d(t0VarK, workLauncher);
        this.f65081m = taskExecutor;
        this.f65080l = new i(trackers);
        this.f65077i = configuration;
        this.f65075g = processor;
        this.f65076h = workLauncher;
    }

    private void f() {
        this.f65079k = Boolean.valueOf(i0.b(this.f65069a, this.f65077i));
    }

    private void g() {
        if (this.f65072d) {
            return;
        }
        this.f65075g.e(this);
        this.f65072d = true;
    }

    private void h(@o0 p id2) {
        m2 m2VarRemove;
        synchronized (this.f65073e) {
            m2VarRemove = this.f65070b.remove(id2);
        }
        if (m2VarRemove != null) {
            d0 d0VarE = d0.e();
            Objects.toString(id2);
            d0VarE.getClass();
            m2VarRemove.d(null);
        }
    }

    private long j(x workSpec) {
        long jMax;
        synchronized (this.f65073e) {
            try {
                p pVarA = androidx.work.impl.model.d0.a(workSpec);
                C0645b c0645b = this.f65078j.get(pVarA);
                if (c0645b == null) {
                    c0645b = new C0645b(workSpec.f65627k, this.f65077i.a().currentTimeMillis());
                    this.f65078j.put(pVarA, c0645b);
                }
                jMax = (((long) Math.max((workSpec.f65627k - c0645b.f65083a) - 5, 0)) * 30000) + c0645b.f65084b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jMax;
    }

    @Override // androidx.work.impl.v
    public boolean a() {
        return false;
    }

    @Override // androidx.work.impl.v
    public void b(@o0 String workSpecId) {
        if (this.f65079k == null) {
            f();
        }
        if (!this.f65079k.booleanValue()) {
            d0.e().getClass();
            return;
        }
        g();
        d0.e().getClass();
        androidx.work.impl.background.greedy.a aVar = this.f65071c;
        if (aVar != null) {
            aVar.b(workSpecId);
        }
        for (z zVar : this.f65074f.remove(workSpecId)) {
            this.f65082n.b(zVar);
            this.f65076h.e(zVar);
        }
    }

    @Override // androidx.work.impl.v
    public void c(@o0 x... workSpecs) {
        if (this.f65079k == null) {
            f();
        }
        if (!this.f65079k.booleanValue()) {
            d0.e().getClass();
            return;
        }
        g();
        HashSet<x> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (x xVar : workSpecs) {
            if (!this.f65074f.b(androidx.work.impl.model.d0.a(xVar))) {
                long jMax = Math.max(xVar.c(), j(xVar));
                long jCurrentTimeMillis = this.f65077i.a().currentTimeMillis();
                if (xVar.f65618b == z0.c.ENQUEUED) {
                    if (jCurrentTimeMillis < jMax) {
                        androidx.work.impl.background.greedy.a aVar = this.f65071c;
                        if (aVar != null) {
                            aVar.a(xVar, jMax);
                        }
                    } else if (xVar.J()) {
                        e eVar = xVar.f65626j;
                        if (eVar.j()) {
                            d0 d0VarE = d0.e();
                            xVar.toString();
                            d0VarE.getClass();
                        } else if (eVar.g()) {
                            d0 d0VarE2 = d0.e();
                            xVar.toString();
                            d0VarE2.getClass();
                        } else {
                            hashSet.add(xVar);
                            hashSet2.add(xVar.f65617a);
                        }
                    } else if (!this.f65074f.b(androidx.work.impl.model.d0.a(xVar))) {
                        d0.e().getClass();
                        z zVarD = this.f65074f.d(xVar);
                        this.f65082n.c(zVarD);
                        this.f65076h.b(zVarD);
                    }
                }
            }
        }
        synchronized (this.f65073e) {
            try {
                if (!hashSet.isEmpty()) {
                    TextUtils.join(",", hashSet2);
                    d0.e().getClass();
                    for (x xVar2 : hashSet) {
                        p pVarA = androidx.work.impl.model.d0.a(xVar2);
                        if (!this.f65070b.containsKey(pVarA)) {
                            this.f65070b.put(pVarA, j.c(this.f65080l, xVar2, this.f65081m.a(), this));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.f
    public void d(@o0 p id2, boolean needsReschedule) {
        z zVarC = this.f65074f.c(id2);
        if (zVarC != null) {
            this.f65082n.b(zVarC);
        }
        h(id2);
        if (needsReschedule) {
            return;
        }
        synchronized (this.f65073e) {
            this.f65078j.remove(id2);
        }
    }

    @Override // androidx.work.impl.constraints.f
    public void e(@o0 x workSpec, @o0 androidx.work.impl.constraints.b state) {
        p pVarA = androidx.work.impl.model.d0.a(workSpec);
        if (state instanceof b.a) {
            if (this.f65074f.b(pVarA)) {
                return;
            }
            d0 d0VarE = d0.e();
            pVarA.toString();
            d0VarE.getClass();
            z zVarE = this.f65074f.e(pVarA);
            this.f65082n.c(zVarE);
            this.f65076h.b(zVarE);
            return;
        }
        d0 d0VarE2 = d0.e();
        pVarA.toString();
        d0VarE2.getClass();
        z zVarC = this.f65074f.c(pVarA);
        if (zVarC != null) {
            this.f65082n.b(zVarC);
            this.f65076h.a(zVarC, ((b.C0646b) state).d());
        }
    }

    @m1
    public void i(@o0 androidx.work.impl.background.greedy.a delayedWorkTracker) {
        this.f65071c = delayedWorkTracker;
    }
}