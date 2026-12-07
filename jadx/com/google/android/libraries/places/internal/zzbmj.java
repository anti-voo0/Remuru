package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmj {
    private final int zza;
    private final zzbmy zzb;
    private final zzbno zzc;
    private final zzbmp zzd;

    @h
    private final ScheduledExecutorService zze;

    @h
    private final zzbir zzf;

    @h
    private final Executor zzg;

    @h
    private final zzbmh zzh;

    @h
    private final zzbmu zzi;

    /* synthetic */ zzbmj(zzbmi zzbmiVar, byte[] bArr) {
        Integer numZzk = zzbmiVar.zzk();
        j0.F(numZzk, "defaultPort not set");
        this.zza = numZzk.intValue();
        zzbmy zzbmyVarZzl = zzbmiVar.zzl();
        j0.F(zzbmyVarZzl, "proxyDetector not set");
        this.zzb = zzbmyVarZzl;
        zzbno zzbnoVarZzm = zzbmiVar.zzm();
        j0.F(zzbnoVarZzm, "syncContext not set");
        this.zzc = zzbnoVarZzm;
        zzbmp zzbmpVarZzn = zzbmiVar.zzn();
        j0.F(zzbmpVarZzn, "serviceConfigParser not set");
        this.zzd = zzbmpVarZzn;
        this.zze = zzbmiVar.zzo();
        this.zzf = zzbmiVar.zzp();
        this.zzg = zzbmiVar.zzq();
        this.zzh = zzbmiVar.zzr();
        this.zzi = zzbmiVar.zzs();
    }

    public static zzbmi zzg() {
        return new zzbmi();
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.d("defaultPort", this.zza);
        bVarC.f("proxyDetector", this.zzb);
        bVarC.f("syncContext", this.zzc);
        bVarC.f("serviceConfigParser", this.zzd);
        bVarC.f("customArgs", null);
        bVarC.f("scheduledExecutorService", this.zze);
        bVarC.f("channelLogger", this.zzf);
        bVarC.f("executor", this.zzg);
        bVarC.f("overrideAuthority", null);
        bVarC.f("metricRecorder", this.zzh);
        bVarC.f("nameResolverRegistry", this.zzi);
        return bVarC.toString();
    }

    public final int zza() {
        return this.zza;
    }

    public final zzbmy zzb() {
        return this.zzb;
    }

    public final zzbno zzc() {
        return this.zzc;
    }

    public final ScheduledExecutorService zzd() {
        ScheduledExecutorService scheduledExecutorService = this.zze;
        if (scheduledExecutorService != null) {
            return scheduledExecutorService;
        }
        throw new IllegalStateException("ScheduledExecutorService not set in Builder");
    }

    public final zzbmp zze() {
        return this.zzd;
    }

    @h
    public final Executor zzf() {
        return this.zzg;
    }
}