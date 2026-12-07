package androidx.work.impl.background.systemjob;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.x0;
import androidx.work.d0;
import androidx.work.e;
import androidx.work.f0;
import androidx.work.impl.model.x;
import java.util.Iterator;

/* JADX INFO: compiled from: SystemJobInfoConverter.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@SuppressLint({"ClassVerificationFailure"})
@x0(api = 23)
class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ComponentName f65185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.b f65186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f65187c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final String f65182e = "EXTRA_WORK_SPEC_ID";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final String f65183f = "EXTRA_IS_PERIODIC";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f65184g = "EXTRA_WORK_SPEC_GENERATION";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f65181d = d0.i("SystemJobInfoConverter");

    /* JADX INFO: compiled from: SystemJobInfoConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f65188a;

        static {
            int[] iArr = new int[f0.values().length];
            f65188a = iArr;
            try {
                iArr[f0.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f65188a[f0.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f65188a[f0.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f65188a[f0.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f65188a[f0.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    j(@o0 Context context, androidx.work.b clock, boolean markImportantWhileForeground) {
        this.f65186b = clock;
        this.f65185a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
        this.f65187c = markImportantWhileForeground;
    }

    @x0(24)
    private static JobInfo.TriggerContentUri b(e.c cVar) {
        return new JobInfo.TriggerContentUri(cVar.a(), cVar.b() ? 1 : 0);
    }

    static int c(f0 networkType) {
        int i10 = a.f65188a[networkType.ordinal()];
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 1;
        }
        if (i10 == 3) {
            return 2;
        }
        if (i10 == 4) {
            return 3;
        }
        if (i10 == 5) {
            return 4;
        }
        d0 d0VarE = d0.e();
        networkType.toString();
        d0VarE.getClass();
        return 1;
    }

    static void d(@o0 JobInfo.Builder builder, @o0 f0 networkType) {
        if (Build.VERSION.SDK_INT < 30 || networkType != f0.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(c(networkType));
        } else {
            f.a(builder, new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    JobInfo a(x workSpec, int jobId) {
        String strI;
        androidx.work.e eVar = workSpec.f65626j;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", workSpec.f65617a);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", workSpec.D());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", workSpec.L());
        JobInfo.Builder extras = new JobInfo.Builder(jobId, this.f65185a).setRequiresCharging(eVar.i()).setRequiresDeviceIdle(eVar.j()).setExtras(persistableBundle);
        NetworkRequest networkRequestD = eVar.d();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 28 || networkRequestD == null) {
            d(extras, eVar.f());
        } else {
            k.a(extras, networkRequestD);
        }
        if (!eVar.j()) {
            extras.setBackoffCriteria(workSpec.f65629m, workSpec.f65628l == androidx.work.a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(workSpec.c() - this.f65186b.currentTimeMillis(), 0L);
        if (i10 <= 28 || jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!workSpec.f65633q && this.f65187c) {
            g.a(extras, true);
        }
        if (eVar.g()) {
            Iterator it = eVar.c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(b((e.c) it.next()));
            }
            extras.setTriggerContentUpdateDelay(eVar.b());
            extras.setTriggerContentMaxDelay(eVar.a());
        }
        extras.setPersisted(false);
        int i11 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(eVar.h());
        extras.setRequiresStorageNotLow(eVar.k());
        boolean z10 = workSpec.f65627k > 0;
        boolean z11 = jMax > 0;
        if (i11 >= 31 && workSpec.f65633q && !z10 && !z11) {
            h.a(extras, true);
        }
        if (i11 >= 35 && (strI = workSpec.I()) != null) {
            i.a(extras, strI);
        }
        return extras.build();
    }
}