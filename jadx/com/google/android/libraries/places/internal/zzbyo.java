package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyo implements Runnable {
    final /* synthetic */ zzbyg zza;
    final /* synthetic */ zzbyu zzb;
    final /* synthetic */ zzbyt zzc;

    zzbyo(zzbyt zzbytVar, zzbyg zzbygVar, zzbyu zzbyuVar) {
        this.zza = zzbygVar;
        this.zzb = zzbyuVar;
        Objects.requireNonNull(zzbytVar);
        this.zzc = zzbytVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbyg zzbygVar = this.zza;
        synchronized (zzbygVar.zza) {
            if (zzbygVar.zzc) {
                return;
            }
            zzbygVar.zzb();
            zzbyt zzbytVar = this.zzc;
            zzbytVar.zzb.zzE().execute(new zzbyn(this, this.zzb));
        }
    }
}