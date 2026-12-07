package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbye extends zzbja {
    long zzb;
    final /* synthetic */ zzbyw zzc;
    private final zzbyu zzd;

    zzbye(zzbyw zzbywVar, zzbyu zzbyuVar) {
        Objects.requireNonNull(zzbywVar);
        this.zzc = zzbywVar;
        this.zzd = zzbyuVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbnk
    public final void zza(long j10) {
        zzbyw zzbywVar = this.zzc;
        if (zzbywVar.zzQ().zzf != null) {
            return;
        }
        synchronized (zzbywVar.zzK()) {
            try {
                if (zzbywVar.zzQ().zzf == null) {
                    zzbyu zzbyuVar = this.zzd;
                    if (!zzbyuVar.zzb) {
                        long j11 = this.zzb + j10;
                        this.zzb = j11;
                        if (j11 <= zzbywVar.zzW()) {
                            return;
                        }
                        if (j11 > zzbywVar.zzM()) {
                            zzbyuVar.zzc = true;
                        } else {
                            long jZza = zzbywVar.zzL().zza(j11 - zzbywVar.zzW());
                            zzbywVar.zzX(this.zzb);
                            if (jZza > zzbywVar.zzN()) {
                                zzbyuVar.zzc = true;
                            }
                        }
                        Runnable runnableZzo = zzbyuVar.zzc ? zzbywVar.zzo(zzbyuVar) : null;
                        if (runnableZzo != null) {
                            runnableZzo.run();
                        }
                    }
                }
            } finally {
            }
        }
    }
}