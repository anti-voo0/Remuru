package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuq extends zzblc {
    zzboh zza;
    final /* synthetic */ zzbvi zzb;

    /* synthetic */ zzbuq(zzbvi zzbviVar, byte[] bArr) {
        Objects.requireNonNull(zzbviVar);
        this.zzb = zzbviVar;
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final /* bridge */ /* synthetic */ zzbli zza(zzbkz zzbkzVar) {
        zzbvi zzbviVar = this.zzb;
        zzbviVar.zze.zzc();
        j0.h0(!zzbviVar.zzP(), "Channel is being terminated");
        return new zzbvg(zzbviVar, zzbkzVar);
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final void zzb(zzbjj zzbjjVar, zzblj zzbljVar) {
        zzbvi zzbviVar = this.zzb;
        zzbviVar.zze.zzc();
        j0.F(zzbjjVar, "newState");
        j0.F(zzbljVar, "newPicker");
        if (this != zzbviVar.zzE() || zzbviVar.zzF()) {
            return;
        }
        zzbviVar.zzo(zzbljVar);
        if (zzbjjVar != zzbjj.SHUTDOWN) {
            zzbviVar.zzV().zzb(2, "Entering {0} state with picker: {1}", zzbjjVar, zzbljVar);
            zzbviVar.zzA().zza(zzbjjVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final void zzc() {
        zzbno zzbnoVar = this.zzb.zze;
        zzbnoVar.zzc();
        zzbnoVar.zzb(new zzbup(this));
        zzbnoVar.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final zzbno zzd() {
        return this.zzb.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final ScheduledExecutorService zze() {
        return this.zzb.zzv();
    }
}