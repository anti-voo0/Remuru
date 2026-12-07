package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcaf implements Runnable {
    final /* synthetic */ zzcai zza;

    zzcaf(zzcai zzcaiVar) {
        Objects.requireNonNull(zzcaiVar);
        this.zza = zzcaiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            zzcai zzcaiVar = this.zza;
            if (zzcaiVar.zzi() != null && zzcaiVar.zze().zzb() > 0) {
                zzcaiVar.zzi().zzc(zzcaiVar.zze(), zzcaiVar.zze().zzb());
            }
        } catch (IOException e10) {
            this.zza.zzf().zzg(e10);
        }
        try {
            zzcai zzcaiVar2 = this.zza;
            if (zzcaiVar2.zzi() != null) {
                zzcaiVar2.zzi().close();
            }
        } catch (IOException e11) {
            this.zza.zzf().zzg(e11);
        }
        try {
            zzcai zzcaiVar3 = this.zza;
            if (zzcaiVar3.zzj() != null) {
                zzcaiVar3.zzj().close();
            }
        } catch (IOException e12) {
            this.zza.zzf().zzg(e12);
        }
    }
}