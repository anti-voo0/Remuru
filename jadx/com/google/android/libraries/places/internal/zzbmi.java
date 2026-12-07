package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmi {
    private Integer zza;
    private zzbmy zzb;
    private zzbno zzc;
    private zzbmp zzd;
    private ScheduledExecutorService zze;
    private zzbir zzf;
    private Executor zzg;
    private zzbmh zzh;
    private zzbmu zzi;

    zzbmi() {
    }

    public final zzbmi zza(int i10) {
        this.zza = 443;
        return this;
    }

    public final zzbmi zzb(zzbmy zzbmyVar) {
        zzbmyVar.getClass();
        this.zzb = zzbmyVar;
        return this;
    }

    public final zzbmi zzc(zzbno zzbnoVar) {
        zzbnoVar.getClass();
        this.zzc = zzbnoVar;
        return this;
    }

    public final zzbmi zzd(ScheduledExecutorService scheduledExecutorService) {
        scheduledExecutorService.getClass();
        this.zze = scheduledExecutorService;
        return this;
    }

    public final zzbmi zze(zzbmp zzbmpVar) {
        zzbmpVar.getClass();
        this.zzd = zzbmpVar;
        return this;
    }

    public final zzbmi zzf(zzbir zzbirVar) {
        zzbirVar.getClass();
        this.zzf = zzbirVar;
        return this;
    }

    public final zzbmi zzg(Executor executor) {
        this.zzg = executor;
        return this;
    }

    public final zzbmi zzh(zzbmh zzbmhVar) {
        this.zzh = zzbmhVar;
        return this;
    }

    public final zzbmi zzi(zzbmu zzbmuVar) {
        this.zzi = zzbmuVar;
        return this;
    }

    public final zzbmj zzj() {
        return new zzbmj(this, null);
    }

    final /* synthetic */ Integer zzk() {
        return this.zza;
    }

    final /* synthetic */ zzbmy zzl() {
        return this.zzb;
    }

    final /* synthetic */ zzbno zzm() {
        return this.zzc;
    }

    final /* synthetic */ zzbmp zzn() {
        return this.zzd;
    }

    final /* synthetic */ ScheduledExecutorService zzo() {
        return this.zze;
    }

    final /* synthetic */ zzbir zzp() {
        return this.zzf;
    }

    final /* synthetic */ Executor zzq() {
        return this.zzg;
    }

    final /* synthetic */ zzbmh zzr() {
        return this.zzh;
    }

    final /* synthetic */ zzbmu zzs() {
        return this.zzi;
    }
}