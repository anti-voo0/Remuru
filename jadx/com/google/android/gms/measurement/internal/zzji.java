package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.m1;
import androidx.annotation.q0;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
@m1
public final class zzji {
    final Context zza;

    @q0
    String zzb;

    @q0
    String zzc;

    @q0
    String zzd;

    @q0
    Boolean zze;
    long zzf;

    @q0
    com.google.android.gms.internal.measurement.zzdt zzg;
    boolean zzh;

    @q0
    Long zzi;

    @q0
    String zzj;

    @m1
    public zzji(Context context, @q0 com.google.android.gms.internal.measurement.zzdt zzdtVar, @q0 Long l10) {
        this.zzh = true;
        Preconditions.checkNotNull(context);
        Context applicationContext = context.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.zza = applicationContext;
        this.zzi = l10;
        if (zzdtVar != null) {
            this.zzg = zzdtVar;
            this.zzb = zzdtVar.zzf;
            this.zzc = zzdtVar.zze;
            this.zzd = zzdtVar.zzd;
            this.zzh = zzdtVar.zzc;
            this.zzf = zzdtVar.zzb;
            this.zzj = zzdtVar.zzh;
            Bundle bundle = zzdtVar.zzg;
            if (bundle != null) {
                this.zze = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}