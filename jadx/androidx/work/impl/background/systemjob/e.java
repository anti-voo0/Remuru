package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: JobSchedulerExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\n\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\t\"\u0014\u0010\f\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\t\"\u0018\u0010\u0010\u001a\u00020\r*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\"\u001d\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011*\u00020\r8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0013¨\u0006\u0015"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "", "a", "(Landroid/content/Context;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;)Ljava/lang/String;", "Ljava/lang/String;", "WORKMANAGER_NAMESPACE", "b", "TAG", "Landroid/app/job/JobScheduler;", "c", "(Landroid/content/Context;)Landroid/app/job/JobScheduler;", "wmJobScheduler", "", "Landroid/app/job/JobInfo;", "(Landroid/app/job/JobScheduler;)Ljava/util/List;", "safePendingJobs", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nJobSchedulerExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JobSchedulerExt.kt\nandroidx/work/impl/background/systemjob/JobSchedulerExtKt\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,127:1\n32#2:128\n*S KotlinDebug\n*F\n+ 1 JobSchedulerExt.kt\nandroidx/work/impl/background/systemjob/JobSchedulerExtKt\n*L\n70#1:128\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f65179a = "androidx.work.systemjobscheduler";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f65180b;

    static {
        String strI = d0.i("SystemJobScheduler");
        Intrinsics.o(strI, "tagWithPrefix(\"SystemJobScheduler\")");
        f65180b = strI;
    }

    @qd.l
    @x0(23)
    public static final String a(@qd.l Context context, @qd.l WorkDatabase workDatabase, @qd.l androidx.work.c configuration) {
        String str;
        Intrinsics.p(context, "context");
        Intrinsics.p(workDatabase, "workDatabase");
        Intrinsics.p(configuration, "configuration");
        int i10 = Build.VERSION.SDK_INT;
        int i11 = i10 >= 31 ? 150 : 100;
        int size = ((ArrayList) workDatabase.y0().E()).size();
        String strR3 = "<faulty JobScheduler failed to getPendingJobs>";
        if (i10 >= 34) {
            JobScheduler jobSchedulerC = c(context);
            List<JobInfo> listB = b(jobSchedulerC);
            if (listB != null) {
                List<JobInfo> listG = l.g(context, jobSchedulerC);
                int size2 = listG != null ? listB.size() - ((ArrayList) listG).size() : 0;
                String str2 = null;
                if (size2 == 0) {
                    str = null;
                } else {
                    str = size2 + " of which are not owned by WorkManager";
                }
                Object systemService = context.getSystemService("jobscheduler");
                Intrinsics.n(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                List<JobInfo> listG2 = l.g(context, (JobScheduler) systemService);
                int size3 = listG2 != null ? ((ArrayList) listG2).size() : 0;
                if (size3 != 0) {
                    str2 = size3 + " from WorkManager in the default namespace";
                }
                strR3 = CollectionsKt.r3(CollectionsKt.S(listB.size() + " jobs in \"androidx.work.systemjobscheduler\" namespace", str, str2), ",\n", null, null, 0, null, null, 62, null);
            }
        } else {
            List<JobInfo> listG3 = l.g(context, c(context));
            if (listG3 != null) {
                strR3 = ((ArrayList) listG3).size() + " jobs from WorkManager";
            }
        }
        StringBuilder sbA = d.a("JobScheduler ", i11, " job limit exceeded.\nIn JobScheduler there are ", strR3, ".\nThere are ");
        sbA.append(size);
        sbA.append(" jobs tracked by WorkManager's database;\nthe Configuration limit is ");
        sbA.append(configuration.h());
        sbA.append(org.apache.commons.io.j.f116242a);
        return sbA.toString();
    }

    @qd.m
    @x0(21)
    public static final List<JobInfo> b(@qd.l JobScheduler jobScheduler) {
        Intrinsics.p(jobScheduler, "<this>");
        try {
            return a.f65177a.a(jobScheduler);
        } catch (Throwable unused) {
            d0.e().getClass();
            return null;
        }
    }

    @qd.l
    @x0(21)
    public static final JobScheduler c(@qd.l Context context) {
        Intrinsics.p(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        Intrinsics.n(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? c.f65178a.a(jobScheduler) : jobScheduler;
    }
}