package com.google.android.gms.internal.measurement;

import android.os.RemoteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdv;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzed extends zzdv.zzb {
    private final /* synthetic */ Boolean zzc;
    private final /* synthetic */ zzdv zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzed(zzdv zzdvVar, Boolean bool) {
        super(zzdvVar);
        this.zzc = bool;
        this.zzd = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    final void zza() throws RemoteException {
        if (this.zzc != null) {
            ((zzdk) Preconditions.checkNotNull(zzdv.zza(this.zzd))).setMeasurementEnabled(this.zzc.booleanValue(), this.zza);
        } else {
            ((zzdk) Preconditions.checkNotNull(zzdv.zza(this.zzd))).clearMeasurementEnabled(this.zza);
        }
    }
}