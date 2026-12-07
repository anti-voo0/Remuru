package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyh implements Runnable {
    final /* synthetic */ zzbyu zza;
    final /* synthetic */ zzbyi zzb;

    zzbyh(zzbyi zzbyiVar, zzbyu zzbyuVar) {
        this.zza = zzbyuVar;
        Objects.requireNonNull(zzbyiVar);
        this.zzb = zzbyiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyg zzbygVar;
        boolean z10;
        zzbyi zzbyiVar = this.zzb;
        zzbyw zzbywVar = zzbyiVar.zzb;
        synchronized (zzbywVar.zzK()) {
            try {
                zzbygVar = null;
                if (zzbyiVar.zza.zzc) {
                    z10 = true;
                } else {
                    zzbywVar.zzR(zzbywVar.zzQ().zzc(this.zza));
                    if (zzbywVar.zzz(zzbywVar.zzQ()) && (zzbywVar.zzO() == null || zzbywVar.zzO().zza())) {
                        zzbygVar = new zzbyg(zzbywVar.zzK());
                        zzbywVar.zzaa(zzbygVar);
                    } else {
                        zzbywVar.zzR(zzbywVar.zzQ().zzb());
                        zzbywVar.zzaa(null);
                    }
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            zzbyu zzbyuVar = this.zza;
            zzbyuVar.zza.zzf(new zzbyt(this.zzb.zzb, zzbyuVar));
            zzbyuVar.zza.zzl(zzbng.zzb.zze("Unneeded hedging"));
            return;
        }
        if (zzbygVar != null) {
            zzbyw zzbywVar2 = this.zzb.zzb;
            zzbygVar.zza(zzbywVar2.zzG().schedule(new zzbyi(zzbywVar2, zzbygVar), zzbywVar2.zzI().zzb, TimeUnit.NANOSECONDS));
        }
        this.zzb.zzb.zzx(this.zza);
    }
}