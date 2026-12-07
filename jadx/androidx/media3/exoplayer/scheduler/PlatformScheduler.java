package androidx.media3.exoplayer.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import androidx.annotation.b1;
import androidx.media3.common.audio.g;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;

/* JADX INFO: loaded from: classes3.dex */
@h1
public final class PlatformScheduler implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f52825d = "PlatformScheduler";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f52826e = "service_action";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f52827f = "service_package";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f52828g = "requirements";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f52829h = 16 | 15;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f52830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ComponentName f52831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final JobScheduler f52832c;

    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int iD = new Requirements(extras.getInt("requirements")).d(this);
            if (iD != 0) {
                g.a("Requirements not met: ", iD, "PlatformScheduler");
                jobFinished(jobParameters, true);
                return false;
            }
            String string = extras.getString("service_action");
            string.getClass();
            String string2 = extras.getString("service_package");
            string2.getClass();
            r1.C2(this, new Intent(string).setPackage(string2));
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    @b1("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i10) {
        Context applicationContext = context.getApplicationContext();
        this.f52830a = i10;
        this.f52831b = new ComponentName(applicationContext, (Class<?>) PlatformSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) applicationContext.getSystemService("jobscheduler");
        jobScheduler.getClass();
        this.f52832c = jobScheduler;
    }

    private static JobInfo c(int i10, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements requirementsB = requirements.b(f52829h);
        if (!requirementsB.equals(requirements)) {
            c0.n("PlatformScheduler", "Ignoring unsupported requirements: " + (requirementsB.e() ^ requirements.e()));
        }
        JobInfo.Builder builder = new JobInfo.Builder(i10, componentName);
        if (requirements.n()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.k()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.i());
        builder.setRequiresCharging(requirements.f());
        if (requirements.m()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str);
        persistableBundle.putString("service_package", str2);
        persistableBundle.putInt("requirements", requirements.e());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    @Override // androidx.media3.exoplayer.scheduler.d
    public boolean a(Requirements requirements, String str, String str2) {
        return this.f52832c.schedule(c(this.f52830a, this.f52831b, requirements, str2, str)) == 1;
    }

    @Override // androidx.media3.exoplayer.scheduler.d
    public Requirements b(Requirements requirements) {
        return requirements.b(f52829h);
    }

    @Override // androidx.media3.exoplayer.scheduler.d
    public boolean cancel() {
        this.f52832c.cancel(this.f52830a);
        return true;
    }
}