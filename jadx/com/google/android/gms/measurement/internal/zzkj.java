package com.google.android.gms.measurement.internal;

import androidx.annotation.n1;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkj extends zzax {
    private final /* synthetic */ zzjk zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzkj(zzjk zzjkVar, zzja zzjaVar) {
        super(zzjaVar);
        this.zza = zzjkVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzax
    @n1
    public final void zzb() {
        if (this.zza.zzu.zzah()) {
            zzjk.zzb(this.zza).zza(2000L);
        }
    }
}