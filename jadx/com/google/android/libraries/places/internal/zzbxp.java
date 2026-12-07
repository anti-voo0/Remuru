package com.google.android.libraries.places.internal;

import java.util.Collection;
import java.util.Objects;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxp implements Runnable {
    final /* synthetic */ Collection zza;
    final /* synthetic */ zzbyu zzb;
    final /* synthetic */ Future zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ Future zze;
    final /* synthetic */ zzbyw zzf;

    zzbxp(zzbyw zzbywVar, Collection collection, zzbyu zzbyuVar, Future future, boolean z10, Future future2) {
        this.zza = collection;
        this.zzb = zzbyuVar;
        this.zzc = future;
        this.zzd = z10;
        this.zze = future2;
        Objects.requireNonNull(zzbywVar);
        this.zzf = zzbywVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (zzbyu zzbyuVar : this.zza) {
            if (zzbyuVar != this.zzb) {
                zzbyuVar.zza.zzl(zzbyw.zza);
            }
        }
        Future future = this.zzc;
        if (future != null) {
            future.cancel(false);
            if (!this.zzd) {
                zzbyw zzbywVar = this.zzf;
                if (zzbywVar.zzU().decrementAndGet() == Integer.MIN_VALUE) {
                    zzbno zzbnoVar = (zzbno) zzbywVar.zzF();
                    zzbnoVar.zzb(new zzbxo(this));
                    zzbnoVar.zza();
                }
            }
        }
        Future future2 = this.zze;
        if (future2 != null) {
            future2.cancel(false);
        }
        this.zzf.zzg();
    }
}