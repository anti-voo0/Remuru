package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.c1;
import androidx.work.WorkerParameters;
import androidx.work.impl.k1;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Processor.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class t implements androidx.work.impl.foreground.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f65693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.work.c f65694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.work.impl.utils.taskexecutor.b f65695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WorkDatabase f65696e;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f65691m = "ProcessorForegroundLck";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f65690l = androidx.work.d0.i("Processor");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, k1> f65698g = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map<String, k1> f65697f = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Set<String> f65700i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List<f> f65701j = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private PowerManager.WakeLock f65692a = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f65702k = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, Set<z>> f65699h = new HashMap();

    public t(@androidx.annotation.o0 Context appContext, @androidx.annotation.o0 androidx.work.c configuration, @androidx.annotation.o0 androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @androidx.annotation.o0 WorkDatabase workDatabase) {
        this.f65693b = appContext;
        this.f65694c = configuration;
        this.f65695d = workTaskExecutor;
        this.f65696e = workDatabase;
    }

    public static /* synthetic */ androidx.work.impl.model.x b(t tVar, ArrayList arrayList, String str) {
        arrayList.addAll(tVar.f65696e.z0().d(str));
        return tVar.f65696e.y0().G(str);
    }

    public static /* synthetic */ void c(t tVar, androidx.work.impl.model.p pVar, boolean z10) {
        synchronized (tVar.f65702k) {
            try {
                Iterator<f> it = tVar.f65701j.iterator();
                while (it.hasNext()) {
                    it.next().d(pVar, z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(t tVar, t1 t1Var, k1 k1Var) {
        boolean zBooleanValue;
        tVar.getClass();
        try {
            zBooleanValue = ((Boolean) t1Var.get()).booleanValue();
        } catch (InterruptedException | ExecutionException unused) {
            zBooleanValue = true;
        }
        tVar.m(k1Var, zBooleanValue);
    }

    @androidx.annotation.q0
    private k1 f(@androidx.annotation.o0 String id2) {
        k1 k1VarRemove = this.f65697f.remove(id2);
        boolean z10 = k1VarRemove != null;
        if (!z10) {
            k1VarRemove = this.f65698g.remove(id2);
        }
        this.f65699h.remove(id2);
        if (z10) {
            s();
        }
        return k1VarRemove;
    }

    @androidx.annotation.q0
    private k1 h(@androidx.annotation.o0 String workSpecId) {
        k1 k1Var = this.f65697f.get(workSpecId);
        return k1Var == null ? this.f65698g.get(workSpecId) : k1Var;
    }

    private static boolean j(@androidx.annotation.o0 String id2, @androidx.annotation.q0 k1 wrapper, int stopReason) {
        if (wrapper == null) {
            androidx.work.d0.e().getClass();
            return false;
        }
        wrapper.o(stopReason);
        androidx.work.d0.e().getClass();
        return true;
    }

    private void m(@androidx.annotation.o0 k1 wrapper, boolean needsReschedule) {
        synchronized (this.f65702k) {
            try {
                androidx.work.impl.model.p pVarL = wrapper.l();
                String strF = pVarL.f();
                if (h(strF) == wrapper) {
                    f(strF);
                }
                androidx.work.d0.e().getClass();
                Iterator<f> it = this.f65701j.iterator();
                while (it.hasNext()) {
                    it.next().d(pVarL, needsReschedule);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void o(@androidx.annotation.o0 final androidx.work.impl.model.p id2, final boolean needsReschedule) {
        this.f65695d.c().execute(new Runnable() { // from class: androidx.work.impl.q
            @Override // java.lang.Runnable
            public final void run() {
                t.c(this.f65680a, id2, needsReschedule);
            }
        });
    }

    private void s() {
        synchronized (this.f65702k) {
            try {
                if (this.f65697f.isEmpty()) {
                    try {
                        this.f65693b.startService(androidx.work.impl.foreground.b.h(this.f65693b));
                    } catch (Throwable unused) {
                        androidx.work.d0.e().getClass();
                    }
                    PowerManager.WakeLock wakeLock = this.f65692a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f65692a = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.work.impl.foreground.a
    public void a(@androidx.annotation.o0 String workSpecId, @androidx.annotation.o0 androidx.work.q foregroundInfo) {
        synchronized (this.f65702k) {
            try {
                androidx.work.d0.e().getClass();
                k1 k1VarRemove = this.f65698g.remove(workSpecId);
                if (k1VarRemove != null) {
                    if (this.f65692a == null) {
                        PowerManager.WakeLock wakeLockB = androidx.work.impl.utils.p0.b(this.f65693b, "ProcessorForegroundLck");
                        this.f65692a = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f65697f.put(workSpecId, k1VarRemove);
                    androidx.core.content.e.startForegroundService(this.f65693b, androidx.work.impl.foreground.b.g(this.f65693b, k1VarRemove.l(), foregroundInfo));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(@androidx.annotation.o0 f executionListener) {
        synchronized (this.f65702k) {
            this.f65701j.add(executionListener);
        }
    }

    @androidx.annotation.q0
    public androidx.work.impl.model.x g(@androidx.annotation.o0 String workSpecId) {
        synchronized (this.f65702k) {
            try {
                k1 k1VarH = h(workSpecId);
                if (k1VarH == null) {
                    return null;
                }
                return k1VarH.m();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean i() {
        boolean z10;
        synchronized (this.f65702k) {
            try {
                z10 = (this.f65698g.isEmpty() && this.f65697f.isEmpty()) ? false : true;
            } finally {
            }
        }
        return z10;
    }

    public boolean k(@androidx.annotation.o0 String id2) {
        boolean zContains;
        synchronized (this.f65702k) {
            zContains = this.f65700i.contains(id2);
        }
        return zContains;
    }

    public boolean l(@androidx.annotation.o0 String workSpecId) {
        boolean z10;
        synchronized (this.f65702k) {
            z10 = h(workSpecId) != null;
        }
        return z10;
    }

    public void n(@androidx.annotation.o0 f executionListener) {
        synchronized (this.f65702k) {
            this.f65701j.remove(executionListener);
        }
    }

    public boolean p(@androidx.annotation.o0 z id2) {
        return q(id2, null);
    }

    public boolean q(@androidx.annotation.o0 z startStopToken, @androidx.annotation.q0 WorkerParameters.a runtimeExtras) throws Throwable {
        Throwable th;
        androidx.work.impl.model.p pVarA = startStopToken.a();
        final String strF = pVarA.f();
        final ArrayList arrayList = new ArrayList();
        androidx.work.impl.model.x xVar = (androidx.work.impl.model.x) this.f65696e.h0(new Callable() { // from class: androidx.work.impl.r
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return t.b(this.f65683a, arrayList, strF);
            }
        });
        if (xVar == null) {
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            pVarA.toString();
            d0VarE.getClass();
            o(pVarA, false);
            return false;
        }
        synchronized (this.f65702k) {
            try {
                try {
                    try {
                        if (l(strF)) {
                            Set<z> set = this.f65699h.get(strF);
                            if (set.iterator().next().a().e() == pVarA.e()) {
                                set.add(startStopToken);
                                androidx.work.d0 d0VarE2 = androidx.work.d0.e();
                                pVarA.toString();
                                d0VarE2.getClass();
                            } else {
                                o(pVarA, false);
                            }
                            return false;
                        }
                        if (xVar.D() != pVarA.e()) {
                            o(pVarA, false);
                            return false;
                        }
                        k1.a aVar = new k1.a(this.f65693b, this.f65694c, this.f65695d, this, this.f65696e, xVar, arrayList);
                        aVar.m(runtimeExtras);
                        final k1 k1Var = new k1(aVar);
                        final t1<Boolean> t1VarQ = k1Var.q();
                        t1VarQ.addListener(new Runnable() { // from class: androidx.work.impl.s
                            @Override // java.lang.Runnable
                            public final void run() {
                                t.d(this.f65686a, t1VarQ, k1Var);
                            }
                        }, this.f65695d.c());
                        this.f65698g.put(strF, k1Var);
                        HashSet hashSet = new HashSet();
                        hashSet.add(startStopToken);
                        this.f65699h.put(strF, hashSet);
                        androidx.work.d0 d0VarE3 = androidx.work.d0.e();
                        pVarA.toString();
                        d0VarE3.getClass();
                        return true;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            th = th;
            throw th;
        }
    }

    public boolean r(@androidx.annotation.o0 String id2, int reason) {
        k1 k1VarF;
        synchronized (this.f65702k) {
            androidx.work.d0.e().getClass();
            this.f65700i.add(id2);
            k1VarF = f(id2);
        }
        return j(id2, k1VarF, reason);
    }

    public boolean t(@androidx.annotation.o0 z token, int reason) {
        k1 k1VarF;
        String strF = token.a().f();
        synchronized (this.f65702k) {
            k1VarF = f(strF);
        }
        return j(strF, k1VarF, reason);
    }

    public boolean u(@androidx.annotation.o0 z runId, int reason) {
        String strF = runId.a().f();
        synchronized (this.f65702k) {
            try {
                if (this.f65697f.get(strF) != null) {
                    androidx.work.d0.e().getClass();
                    return false;
                }
                Set<z> set = this.f65699h.get(strF);
                if (set != null && set.contains(runId)) {
                    return j(strF, f(strF), reason);
                }
                return false;
            } finally {
            }
        }
    }
}