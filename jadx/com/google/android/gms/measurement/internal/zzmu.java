package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.l0;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzmy;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmu<T extends Context & zzmy> {
    private final T zza;

    public zzmu(T t10) {
        Preconditions.checkNotNull(t10);
        this.zza = t10;
    }

    private final zzgi zzc() {
        return zzhw.zza(this.zza, null, null).zzj();
    }

    @l0
    public final int zza(final Intent intent, int i10, final int i11) {
        final zzgi zzgiVarZzj = zzhw.zza(this.zza, null, null).zzj();
        if (intent == null) {
            zzgiVarZzj.zzu().zza("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        zzgiVarZzj.zzp().zza("Local AppMeasurementService called. startId, action", Integer.valueOf(i11), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmw
                @Override // java.lang.Runnable
                public final void run() {
                    this.zza.zza(i11, zzgiVarZzj, intent);
                }
            });
        }
        return 2;
    }

    @l0
    public final void zzb() {
        zzhw.zza(this.zza, null, null).zzj().zzp().zza("Local AppMeasurementService is shutting down");
    }

    @l0
    public final boolean zzc(Intent intent) {
        if (intent == null) {
            zzc().zzg().zza("onUnbind called with null intent");
            return true;
        }
        zzc().zzp().zza("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    @l0
    public final void zzb(Intent intent) {
        if (intent == null) {
            zzc().zzg().zza("onRebind called with null intent");
        } else {
            zzc().zzp().zza("onRebind called. action", intent.getAction());
        }
    }

    @l0
    public final IBinder zza(Intent intent) {
        if (intent == null) {
            zzc().zzg().zza("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzia(zznv.zza(this.zza));
        }
        zzc().zzu().zza("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void zza(int i10, zzgi zzgiVar, Intent intent) {
        if (this.zza.zza(i10)) {
            zzgiVar.zzp().zza("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i10));
            zzc().zzp().zza("Completed wakeful intent.");
            this.zza.zza(intent);
        }
    }

    final /* synthetic */ void zza(zzgi zzgiVar, JobParameters jobParameters) {
        zzgiVar.zzp().zza("AppMeasurementJobService processed last upload request.");
        this.zza.zza(jobParameters, false);
    }

    @l0
    public final void zza() {
        zzhw.zza(this.zza, null, null).zzj().zzp().zza("Local AppMeasurementService is starting up");
    }

    private final void zza(Runnable runnable) {
        zznv zznvVarZza = zznv.zza(this.zza);
        zznvVarZza.zzl().zzb(new zzmz(this, zznvVarZza, runnable));
    }

    @TargetApi(24)
    @l0
    public final boolean zza(final JobParameters jobParameters) {
        final zzgi zzgiVarZzj = zzhw.zza(this.zza, null, null).zzj();
        String string = jobParameters.getExtras().getString("action");
        zzgiVarZzj.zzp().zza("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        zza(new Runnable() { // from class: com.google.android.gms.measurement.internal.zzmx
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zza(zzgiVarZzj, jobParameters);
            }
        });
        return true;
    }
}