package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbul implements zzbvt {
    final /* synthetic */ zzbvi zza;

    /* synthetic */ zzbul(zzbvi zzbviVar, byte[] bArr) {
        Objects.requireNonNull(zzbviVar);
        this.zza = zzbviVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final zzbik zza(zzbik zzbikVar) {
        return zzbikVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zzb() {
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zzc(boolean z10) {
        zzbvi zzbviVar = this.zza;
        zzbviVar.zzf.zza(zzbviVar.zzK(), z10);
        if (z10) {
            zzbviVar.zze();
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zzd(zzbng zzbngVar) {
        j0.h0(this.zza.zzM().get(), "Channel must have been shut down");
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zze() {
        zzbvi zzbviVar = this.zza;
        j0.h0(zzbviVar.zzM().get(), "Channel must have been shut down");
        zzbviVar.zzQ(true);
        zzbviVar.zzj(false);
        zzbviVar.zzi();
        zzbviVar.zzq();
    }
}