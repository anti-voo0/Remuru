package androidx.work.impl;

import android.text.TextUtils;
import androidx.annotation.c1;
import androidx.work.ArrayCreatingInputMerger;
import androidx.work.h0;
import androidx.work.impl.workers.CombineContinuationsWorker;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class g0 extends androidx.work.y0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f65354j = androidx.work.d0.i("WorkContinuationImpl");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1 f65355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f65356b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.o f65357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<? extends androidx.work.c1> f65358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f65359e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f65360f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List<g0> f65361g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f65362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private androidx.work.j0 f65363i;

    public g0(@androidx.annotation.o0 c1 workManagerImpl, @androidx.annotation.o0 List<? extends androidx.work.c1> work) {
        this(workManagerImpl, null, androidx.work.o.KEEP, work, null);
    }

    public static /* synthetic */ Unit h(g0 g0Var) {
        g0Var.getClass();
        androidx.work.impl.utils.h.b(g0Var);
        return Unit.f107790a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    private static boolean q(@androidx.annotation.o0 g0 continuation, @androidx.annotation.o0 Set<String> visited) {
        visited.addAll(continuation.k());
        Set<String> setT = t(continuation);
        Iterator<String> it = visited.iterator();
        while (it.hasNext()) {
            if (((HashSet) setT).contains(it.next())) {
                return true;
            }
        }
        List<g0> listM = continuation.m();
        if (listM != null && !listM.isEmpty()) {
            Iterator<g0> it2 = listM.iterator();
            while (it2.hasNext()) {
                if (q(it2.next(), visited)) {
                    return true;
                }
            }
        }
        visited.removeAll(continuation.k());
        return false;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.annotation.o0
    public static Set<String> t(@androidx.annotation.o0 g0 continuation) {
        HashSet hashSet = new HashSet();
        List<g0> listM = continuation.m();
        if (listM != null && !listM.isEmpty()) {
            Iterator<g0> it = listM.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().k());
            }
        }
        return hashSet;
    }

    @Override // androidx.work.y0
    @androidx.annotation.o0
    protected androidx.work.y0 b(@androidx.annotation.o0 List<androidx.work.y0> continuations) {
        h0.a aVar = new h0.a(CombineContinuationsWorker.class);
        aVar.D(ArrayCreatingInputMerger.class);
        androidx.work.h0 h0Var = (androidx.work.h0) aVar.b();
        ArrayList arrayList = new ArrayList(continuations.size());
        Iterator<androidx.work.y0> it = continuations.iterator();
        while (it.hasNext()) {
            arrayList.add((g0) it.next());
        }
        return new g0(this.f65355a, null, androidx.work.o.KEEP, Collections.singletonList(h0Var), arrayList);
    }

    @Override // androidx.work.y0
    @androidx.annotation.o0
    public androidx.work.j0 c() {
        if (this.f65362h) {
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            TextUtils.join(", ", this.f65359e);
            d0VarE.getClass();
        } else {
            this.f65363i = androidx.work.n0.e(this.f65355a.o().n(), "EnqueueRunnable_" + j().name(), this.f65355a.X().d(), new Function0() { // from class: androidx.work.impl.f0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return g0.h(this.f65325a);
                }
            });
        }
        return this.f65363i;
    }

    @Override // androidx.work.y0
    @androidx.annotation.o0
    public t1<List<androidx.work.z0>> d() {
        return androidx.work.impl.utils.m0.a(this.f65355a.U(), this.f65355a.X(), this.f65360f);
    }

    @Override // androidx.work.y0
    @androidx.annotation.o0
    public androidx.lifecycle.v0<List<androidx.work.z0>> e() {
        return this.f65355a.V(this.f65360f);
    }

    @Override // androidx.work.y0
    @androidx.annotation.o0
    public androidx.work.y0 g(@androidx.annotation.o0 List<androidx.work.h0> work) {
        return work.isEmpty() ? this : new g0(this.f65355a, this.f65356b, androidx.work.o.KEEP, work, Collections.singletonList(this));
    }

    @androidx.annotation.o0
    public List<String> i() {
        return this.f65360f;
    }

    @androidx.annotation.o0
    public androidx.work.o j() {
        return this.f65357c;
    }

    @androidx.annotation.o0
    public List<String> k() {
        return this.f65359e;
    }

    @androidx.annotation.q0
    public String l() {
        return this.f65356b;
    }

    @androidx.annotation.q0
    public List<g0> m() {
        return this.f65361g;
    }

    @androidx.annotation.o0
    public List<? extends androidx.work.c1> n() {
        return this.f65358d;
    }

    @androidx.annotation.o0
    public c1 o() {
        return this.f65355a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean p() {
        return q(this, new HashSet());
    }

    public boolean r() {
        return this.f65362h;
    }

    public void s() {
        this.f65362h = true;
    }

    public g0(@androidx.annotation.o0 c1 workManagerImpl, @androidx.annotation.q0 String name, @androidx.annotation.o0 androidx.work.o existingWorkPolicy, @androidx.annotation.o0 List<? extends androidx.work.c1> work) {
        this(workManagerImpl, name, existingWorkPolicy, work, null);
    }

    public g0(@androidx.annotation.o0 c1 workManagerImpl, @androidx.annotation.q0 String name, @androidx.annotation.o0 androidx.work.o existingWorkPolicy, @androidx.annotation.o0 List<? extends androidx.work.c1> work, @androidx.annotation.q0 List<g0> parents) {
        this.f65355a = workManagerImpl;
        this.f65356b = name;
        this.f65357c = existingWorkPolicy;
        this.f65358d = work;
        this.f65361g = parents;
        this.f65359e = new ArrayList(work.size());
        this.f65360f = new ArrayList();
        if (parents != null) {
            Iterator<g0> it = parents.iterator();
            while (it.hasNext()) {
                this.f65360f.addAll(it.next().f65360f);
            }
        }
        for (int i10 = 0; i10 < work.size(); i10++) {
            if (existingWorkPolicy == androidx.work.o.REPLACE && work.get(i10).d().E() != Long.MAX_VALUE) {
                throw new IllegalArgumentException("Next Schedule Time Override must be used with ExistingPeriodicWorkPolicyUPDATE (preferably) or KEEP");
            }
            String strB = work.get(i10).b();
            this.f65359e.add(strB);
            this.f65360f.add(strB);
        }
    }
}