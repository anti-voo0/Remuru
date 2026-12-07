package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import androidx.annotation.x0;
import com.google.android.datatransport.runtime.s;

/* JADX INFO: loaded from: classes3.dex */
@x0(api = 21)
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i10 = jobParameters.getExtras().getInt("priority");
        int i11 = jobParameters.getExtras().getInt("attemptNumber");
        com.google.android.datatransport.runtime.x.f(getApplicationContext());
        s.a aVarA = com.google.android.datatransport.runtime.s.a();
        aVarA.b(string);
        aVarA.d(j5.a.b(i10));
        if (string2 != null) {
            aVarA.c(Base64.decode(string2, 0));
        }
        com.google.android.datatransport.runtime.x.c().e().m(aVarA.a(), i11, new Runnable() { // from class: com.google.android.datatransport.runtime.scheduling.jobscheduling.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f77603a.jobFinished(jobParameters, false);
            }
        });
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}