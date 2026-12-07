package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqi implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbma zzb;
    final /* synthetic */ zzbqk zzc;

    zzbqi(zzbqk zzbqkVar, zzbng zzbngVar, zzbma zzbmaVar) {
        this.zza = zzbngVar;
        this.zzb = zzbmaVar;
        Objects.requireNonNull(zzbqkVar);
        this.zzc = zzbqkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzf().zzc(this.zza, this.zzb);
    }
}