package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcad extends zzcah {
    final /* synthetic */ zzcai zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzcad(zzcai zzcaiVar) {
        super(zzcaiVar, null);
        Objects.requireNonNull(zzcaiVar);
        this.zza = zzcaiVar;
        int i10 = zzcel.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzcah
    public final void zza() throws IOException {
        int iZzm;
        zzceu zzceuVar = new zzceu();
        int i10 = zzcel.zza;
        zzcai zzcaiVar = this.zza;
        synchronized (zzcaiVar.zzd()) {
            zzceuVar.zzc(zzcaiVar.zze(), zzcaiVar.zze().zzi());
            zzcaiVar.zzg(false);
            iZzm = zzcaiVar.zzm();
        }
        zzcai zzcaiVar2 = this.zza;
        zzcaiVar2.zzi().zzc(zzceuVar, zzceuVar.zzb());
        synchronized (zzcaiVar2.zzd()) {
            zzcaiVar2.zzn(zzcaiVar2.zzm() - iZzm);
        }
    }
}