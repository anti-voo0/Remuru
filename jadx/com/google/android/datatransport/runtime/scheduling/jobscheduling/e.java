package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import androidx.annotation.m1;
import androidx.annotation.x0;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.zip.Adler32;

/* JADX INFO: compiled from: JobInfoScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@x0(api = 21)
public class e implements y {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f77595d = "JobInfoScheduler";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f77596e = "attemptNumber";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f77597f = "backendName";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f77598g = "priority";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f77599h = "extras";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f77600a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.datatransport.runtime.scheduling.persistence.d f77601b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f77602c;

    public e(Context context, com.google.android.datatransport.runtime.scheduling.persistence.d dVar, g gVar) {
        this.f77600a = context;
        this.f77601b = dVar;
        this.f77602c = gVar;
    }

    private boolean d(JobScheduler jobScheduler, int i10, int i11) {
        Iterator<JobInfo> it = jobScheduler.getAllPendingJobs().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            JobInfo next = it.next();
            int i12 = next.getExtras().getInt("attemptNumber");
            if (next.getId() == i10) {
                if (i12 >= i11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.y
    public void a(com.google.android.datatransport.runtime.s sVar, int i10, boolean z10) {
        ComponentName componentName = new ComponentName(this.f77600a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f77600a.getSystemService("jobscheduler");
        int iC = c(sVar);
        if (!z10 && d(jobScheduler, iC, i10)) {
            g5.a.c("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", sVar);
            return;
        }
        long jC3 = this.f77601b.C3(sVar);
        JobInfo.Builder builderC = this.f77602c.c(new JobInfo.Builder(iC, componentName), sVar.d(), jC3, i10);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i10);
        persistableBundle.putString("backendName", sVar.b());
        persistableBundle.putInt("priority", j5.a.a(sVar.d()));
        if (sVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(sVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        g5.a.e("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", sVar, Integer.valueOf(iC), Long.valueOf(this.f77602c.h(sVar.d(), jC3, i10)), Long.valueOf(jC3), Integer.valueOf(i10));
        jobScheduler.schedule(builderC.build());
    }

    @Override // com.google.android.datatransport.runtime.scheduling.jobscheduling.y
    public void b(com.google.android.datatransport.runtime.s sVar, int i10) {
        a(sVar, i10, false);
    }

    @m1
    int c(com.google.android.datatransport.runtime.s sVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f77600a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(sVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(j5.a.a(sVar.d())).array());
        if (sVar.c() != null) {
            adler32.update(sVar.c());
        }
        return (int) adler32.getValue();
    }
}