package androidx.work.impl.background.systemjob;

import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.net.Network;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.PersistableBundle;
import androidx.annotation.c1;
import androidx.annotation.l0;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.work.WorkerParameters;
import androidx.work.d0;
import androidx.work.impl.a0;
import androidx.work.impl.model.p;
import androidx.work.impl.t;
import androidx.work.impl.z;
import androidx.work.z0;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@x0(23)
public class SystemJobService extends JobService implements androidx.work.impl.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f65172e = d0.i("SystemJobService");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private androidx.work.impl.c1 f65173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<p, JobParameters> f65174b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0 f65175c = a0.f(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.work.impl.x0 f65176d;

    @x0(24)
    static class a {
        private a() {
        }

        static String[] a(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentAuthorities();
        }

        static Uri[] b(JobParameters jobParameters) {
            return jobParameters.getTriggeredContentUris();
        }
    }

    @x0(28)
    static class b {
        private b() {
        }

        static Network a(JobParameters jobParameters) {
            return jobParameters.getNetwork();
        }
    }

    @x0(31)
    static class c {
        private c() {
        }

        static int a(JobParameters jobParameters) {
            return SystemJobService.b(jobParameters.getStopReason());
        }
    }

    private static void a(String methodName) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException(android.support.v4.media.d.a("Cannot invoke ", methodName, " on a background thread"));
        }
    }

    static int b(int jobReason) {
        switch (jobReason) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return jobReason;
            default:
                return z0.f65978p;
        }
    }

    @q0
    private static p c(@o0 JobParameters parameters) {
        try {
            PersistableBundle extras = parameters.getExtras();
            if (extras == null || !extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new p(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION"));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // androidx.work.impl.f
    @l0
    public void d(@o0 p id2, boolean needsReschedule) {
        a("onExecuted");
        d0 d0VarE = d0.e();
        id2.f();
        d0VarE.getClass();
        JobParameters jobParametersRemove = this.f65174b.remove(id2);
        this.f65175c.c(id2);
        if (jobParametersRemove != null) {
            jobFinished(jobParametersRemove, needsReschedule);
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            androidx.work.impl.c1 c1VarO = androidx.work.impl.c1.O(getApplicationContext());
            this.f65173a = c1VarO;
            t tVarQ = c1VarO.Q();
            this.f65176d = new androidx.work.impl.z0(tVarQ, this.f65173a.X());
            tVarQ.e(this);
        } catch (IllegalStateException e10) {
            if (!Application.class.equals(getApplication().getClass())) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
            }
            d0.e().getClass();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        androidx.work.impl.c1 c1Var = this.f65173a;
        if (c1Var != null) {
            c1Var.Q().n(this);
        }
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(@o0 JobParameters params) {
        a("onStartJob");
        if (this.f65173a == null) {
            d0.e().getClass();
            jobFinished(params, true);
            return false;
        }
        p pVarC = c(params);
        if (pVarC == null) {
            d0.e().getClass();
            return false;
        }
        if (this.f65174b.containsKey(pVarC)) {
            d0 d0VarE = d0.e();
            pVarC.toString();
            d0VarE.getClass();
            return false;
        }
        d0 d0VarE2 = d0.e();
        pVarC.toString();
        d0VarE2.getClass();
        this.f65174b.put(pVarC, params);
        int i10 = Build.VERSION.SDK_INT;
        WorkerParameters.a aVar = new WorkerParameters.a();
        if (params.getTriggeredContentUris() != null) {
            aVar.f64889b = Arrays.asList(params.getTriggeredContentUris());
        }
        if (params.getTriggeredContentAuthorities() != null) {
            aVar.f64888a = Arrays.asList(params.getTriggeredContentAuthorities());
        }
        if (i10 >= 28) {
            aVar.f64890c = b.a(params);
        }
        this.f65176d.c(this.f65175c.e(pVarC), aVar);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(@o0 JobParameters params) {
        a("onStopJob");
        if (this.f65173a == null) {
            d0.e().getClass();
            return true;
        }
        p pVarC = c(params);
        if (pVarC == null) {
            d0.e().getClass();
            return false;
        }
        d0 d0VarE = d0.e();
        pVarC.toString();
        d0VarE.getClass();
        this.f65174b.remove(pVarC);
        z zVarC = this.f65175c.c(pVarC);
        if (zVarC != null) {
            this.f65176d.a(zVarC, Build.VERSION.SDK_INT >= 31 ? c.a(params) : z0.f65978p);
        }
        return !this.f65173a.Q().k(pVarC.f());
    }
}