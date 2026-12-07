package androidx.work.impl.background.greedy;

import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.work.d0;
import androidx.work.impl.model.x;
import androidx.work.impl.v;
import androidx.work.t0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DelayedWorkTracker.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
public class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f65060e = d0.i("DelayedWorkTracker");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final v f65061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0 f65062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.work.b f65063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<String, Runnable> f65064d = new HashMap();

    /* JADX INFO: renamed from: androidx.work.impl.background.greedy.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DelayedWorkTracker.java */
    class RunnableC0644a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ x f65065a;

        RunnableC0644a(final x val$workSpec) {
            this.f65065a = val$workSpec;
        }

        @Override // java.lang.Runnable
        public void run() {
            d0 d0VarE = d0.e();
            String str = a.f65060e;
            String str2 = this.f65065a.f65617a;
            d0VarE.getClass();
            a.this.f65061a.c(this.f65065a);
        }
    }

    public a(@o0 v immediateScheduler, @o0 t0 runnableScheduler, @o0 androidx.work.b clock) {
        this.f65061a = immediateScheduler;
        this.f65062b = runnableScheduler;
        this.f65063c = clock;
    }

    public void a(@o0 final x workSpec, long nextRunTime) {
        Runnable runnableRemove = this.f65064d.remove(workSpec.f65617a);
        if (runnableRemove != null) {
            this.f65062b.a(runnableRemove);
        }
        RunnableC0644a runnableC0644a = new RunnableC0644a(workSpec);
        this.f65064d.put(workSpec.f65617a, runnableC0644a);
        this.f65062b.b(nextRunTime - this.f65063c.currentTimeMillis(), runnableC0644a);
    }

    public void b(@o0 String workSpecId) {
        Runnable runnableRemove = this.f65064d.remove(workSpecId);
        if (runnableRemove != null) {
            this.f65062b.a(runnableRemove);
        }
    }
}