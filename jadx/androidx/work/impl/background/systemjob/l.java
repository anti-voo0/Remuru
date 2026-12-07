package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.c1;
import androidx.annotation.m1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.o;
import androidx.work.impl.model.p;
import androidx.work.impl.model.x;
import androidx.work.impl.model.y;
import androidx.work.impl.v;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: SystemJobScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@x0(23)
public class l implements v {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f65189f = d0.i("SystemJobScheduler");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f65190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JobScheduler f65191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f65192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WorkDatabase f65193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final androidx.work.c f65194e;

    public l(@o0 Context context, @o0 WorkDatabase workDatabase, @o0 androidx.work.c configuration) {
        this(context, workDatabase, configuration, e.c(context), new j(context, configuration.a(), configuration.s()));
    }

    public static void d(@o0 Context context) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.c(context).cancelAll();
        }
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG != null) {
            ArrayList arrayList = (ArrayList) listG;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                e(jobScheduler, ((JobInfo) obj).getId());
            }
        }
    }

    private static void e(@o0 JobScheduler jobScheduler, int id2) {
        try {
            jobScheduler.cancel(id2);
        } catch (Throwable unused) {
            d0 d0VarE = d0.e();
            String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(id2));
            d0VarE.getClass();
        }
    }

    @q0
    private static List<Integer> f(@o0 Context context, @o0 JobScheduler jobScheduler, @o0 String workSpecId) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = (ArrayList) listG;
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            JobInfo jobInfo = (JobInfo) obj;
            p pVarH = h(jobInfo);
            if (pVarH != null && workSpecId.equals(pVarH.f())) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    @q0
    static List<JobInfo> g(@o0 Context context, @o0 JobScheduler jobScheduler) {
        List<JobInfo> listB = e.b(jobScheduler);
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(listB.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : listB) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    @q0
    private static p h(@o0 JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new p(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(@o0 Context context, @o0 WorkDatabase workDatabase) {
        boolean z10;
        JobScheduler jobSchedulerC = e.c(context);
        List<JobInfo> listG = g(context, jobSchedulerC);
        List<String> listF = workDatabase.v0().f();
        int i10 = 0;
        HashSet hashSet = new HashSet(listG != null ? ((ArrayList) listG).size() : 0);
        if (listG != null) {
            ArrayList arrayList = (ArrayList) listG;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i11 = 0;
                while (i11 < size) {
                    Object obj = arrayList.get(i11);
                    i11++;
                    JobInfo jobInfo = (JobInfo) obj;
                    p pVarH = h(jobInfo);
                    if (pVarH != null) {
                        hashSet.add(pVarH.f());
                    } else {
                        e(jobSchedulerC, jobInfo.getId());
                    }
                }
            }
        }
        ArrayList arrayList2 = (ArrayList) listF;
        int size2 = arrayList2.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                z10 = false;
                break;
            }
            Object obj2 = arrayList2.get(i12);
            i12++;
            if (!hashSet.contains((String) obj2)) {
                d0.e().getClass();
                z10 = true;
                break;
            }
        }
        if (!z10) {
            return z10;
        }
        workDatabase.j();
        try {
            y yVarY0 = workDatabase.y0();
            int size3 = arrayList2.size();
            while (i10 < size3) {
                Object obj3 = arrayList2.get(i10);
                i10++;
                yVarY0.J((String) obj3, -1L);
            }
            workDatabase.n0();
            workDatabase.t();
            return z10;
        } catch (Throwable th) {
            workDatabase.t();
            throw th;
        }
    }

    @Override // androidx.work.impl.v
    public boolean a() {
        return true;
    }

    @Override // androidx.work.impl.v
    public void b(@o0 String workSpecId) {
        List<Integer> listF = f(this.f65190a, this.f65191b, workSpecId);
        if (listF != null) {
            ArrayList arrayList = (ArrayList) listF;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                e(this.f65191b, ((Integer) obj).intValue());
            }
            this.f65193d.v0().i(workSpecId);
        }
    }

    @Override // androidx.work.impl.v
    public void c(@o0 x... workSpecs) {
        androidx.work.impl.utils.p pVar = new androidx.work.impl.utils.p(this.f65193d);
        for (x xVar : workSpecs) {
            this.f65193d.j();
            try {
                x xVarG = this.f65193d.y0().G(xVar.f65617a);
                if (xVarG != null && xVarG.f65618b == z0.c.ENQUEUED) {
                    p pVarA = androidx.work.impl.model.d0.a(xVar);
                    androidx.work.impl.model.l lVarE = this.f65193d.v0().e(pVarA);
                    int iE = lVarE != null ? lVarE.f65591c : pVar.e(this.f65194e.i(), this.f65194e.g());
                    if (lVarE == null) {
                        this.f65193d.v0().d(o.a(pVarA, iE));
                    }
                    j(xVar, iE);
                    this.f65193d.n0();
                } else {
                    d0.e().getClass();
                    this.f65193d.n0();
                }
            } finally {
                this.f65193d.t();
            }
        }
    }

    @m1
    public void j(@o0 x workSpec, int jobId) {
        JobInfo jobInfoA = this.f65192c.a(workSpec, jobId);
        d0.e().getClass();
        try {
            if (this.f65191b.schedule(jobInfoA) == 0) {
                d0.e().getClass();
                if (workSpec.f65633q && workSpec.f65634r == androidx.work.o0.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    workSpec.f65633q = false;
                    String.format("Scheduling a non-expedited job (work ID %s)", workSpec.f65617a);
                    d0.e().getClass();
                    j(workSpec, jobId);
                }
            }
        } catch (IllegalStateException e10) {
            String strA = e.a(this.f65190a, this.f65193d, this.f65194e);
            d0.e().getClass();
            IllegalStateException illegalStateException = new IllegalStateException(strA, e10);
            androidx.core.util.e eVarL = this.f65194e.l();
            if (eVarL == null) {
                throw illegalStateException;
            }
            eVarL.accept(illegalStateException);
        } catch (Throwable unused) {
            d0 d0VarE = d0.e();
            workSpec.toString();
            d0VarE.getClass();
        }
    }

    @m1
    public l(@o0 Context context, @o0 WorkDatabase workDatabase, @o0 androidx.work.c configuration, @o0 JobScheduler jobScheduler, @o0 j systemJobInfoConverter) {
        this.f65190a = context;
        this.f65191b = jobScheduler;
        this.f65192c = systemJobInfoConverter;
        this.f65193d = workDatabase;
        this.f65194e = configuration;
    }
}