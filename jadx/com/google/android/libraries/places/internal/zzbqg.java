package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqg implements Runnable {
    final /* synthetic */ zzbma zza;
    final /* synthetic */ zzbqk zzb;

    zzbqg(zzbqk zzbqkVar, zzbma zzbmaVar) {
        this.zza = zzbmaVar;
        Objects.requireNonNull(zzbqkVar);
        this.zzb = zzbqkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zza(this.zza);
    }
}