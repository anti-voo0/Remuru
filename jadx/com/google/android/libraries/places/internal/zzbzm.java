package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbzm implements Runnable {
    final /* synthetic */ zzbzn zza;
    final /* synthetic */ zzbzo zzb;
    final /* synthetic */ Object zzc;
    final /* synthetic */ zzbzp zzd;

    zzbzm(zzbzp zzbzpVar, zzbzn zzbznVar, zzbzo zzbzoVar, Object obj) {
        this.zza = zzbznVar;
        this.zzb = zzbzoVar;
        this.zzc = obj;
        Objects.requireNonNull(zzbzpVar);
        this.zzd = zzbzpVar;
    }

    /* JADX WARN: Finally extract failed */
    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zzd) {
            try {
                if (this.zza.zzb == 0) {
                    try {
                        this.zzb.zza(this.zzc);
                        zzbzp zzbzpVar = this.zzd;
                        zzbzpVar.zze().remove(this.zzb);
                        if (zzbzpVar.zze().isEmpty()) {
                            zzbzpVar.zzf().shutdown();
                            zzbzpVar.zzg(null);
                        }
                    } catch (Throwable th) {
                        zzbzp zzbzpVar2 = this.zzd;
                        zzbzpVar2.zze().remove(this.zzb);
                        if (zzbzpVar2.zze().isEmpty()) {
                            zzbzpVar2.zzf().shutdown();
                            zzbzpVar2.zzg(null);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}