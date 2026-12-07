package com.google.android.libraries.places.internal;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzboo implements zzbyy {
    private static final Logger zzd = Logger.getLogger(zzboo.class.getName());
    private final ScheduledExecutorService zza;
    private final zzbno zzb;
    private zzbnn zzc;
    private zzbry zze;

    zzboo(zzbrx zzbrxVar, ScheduledExecutorService scheduledExecutorService, zzbno zzbnoVar) {
        this.zza = scheduledExecutorService;
        this.zzb = zzbnoVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbyy
    public final void zza(Runnable runnable) {
        zzbno zzbnoVar = this.zzb;
        zzbnoVar.zzc();
        if (this.zze == null) {
            this.zze = new zzbry();
        }
        zzbnn zzbnnVar = this.zzc;
        if (zzbnnVar == null || !zzbnnVar.zzb()) {
            long jZza = this.zze.zza();
            this.zzc = zzbnoVar.zzd(runnable, jZza, TimeUnit.NANOSECONDS, this.zza);
            zzd.logp(Level.FINE, "io.grpc.internal.BackoffPolicyRetryScheduler", "schedule", "Scheduling DNS resolution backoff for {0}ns", Long.valueOf(jZza));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbyy
    public final void zzb() {
        zzbno zzbnoVar = this.zzb;
        zzbnoVar.zzc();
        zzbnoVar.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbon
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzc();
            }
        });
        zzbnoVar.zza();
    }

    final /* synthetic */ void zzc() {
        zzbnn zzbnnVar = this.zzc;
        if (zzbnnVar != null && zzbnnVar.zzb()) {
            this.zzc.zza();
        }
        this.zze = null;
    }
}