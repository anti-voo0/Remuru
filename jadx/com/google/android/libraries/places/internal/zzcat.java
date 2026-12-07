package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcat implements zzbnu {
    final /* synthetic */ zzcav zza;

    zzcat(zzcav zzcavVar) {
        Objects.requireNonNull(zzcavVar);
        this.zza = zzcavVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbnu
    public final void zza(zzbma zzbmaVar, byte[] bArr) {
        int i10 = zzcel.zza;
        zzcav zzcavVar = this.zza;
        String strZzb = zzcavVar.zzF().zzb();
        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzb).length() + 1);
        sb2.append("/");
        sb2.append(strZzb);
        String string = sb2.toString();
        synchronized (zzcavVar.zzJ().zzO()) {
            zzcavVar.zzJ().zzN(zzbmaVar, string);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbnu
    public final void zzb(zzcab zzcabVar, boolean z10, boolean z11, int i10) {
        zzceu zzceuVarZze;
        int i11 = zzcel.zza;
        if (zzcabVar == null) {
            zzceuVarZze = zzcav.zzb;
        } else {
            zzceuVarZze = ((zzcbm) zzcabVar).zze();
            int iZzb = (int) zzceuVarZze.zzb();
            if (iZzb > 0) {
                this.zza.zzw(iZzb);
            }
        }
        zzcav zzcavVar = this.zza;
        synchronized (zzcavVar.zzJ().zzO()) {
            zzcavVar.zzJ().zzM(zzceuVarZze, z10, z11);
            zzcavVar.zzo().zzc(i10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbnu
    public final void zzc(zzbng zzbngVar) {
        int i10 = zzcel.zza;
        zzcav zzcavVar = this.zza;
        synchronized (zzcavVar.zzJ().zzO()) {
            zzcavVar.zzJ().zzL(zzbngVar, true, null);
        }
    }
}