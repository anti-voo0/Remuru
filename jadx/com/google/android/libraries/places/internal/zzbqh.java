package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqh implements Runnable {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbqk zzb;

    zzbqh(zzbqk zzbqkVar, Object obj) {
        this.zza = obj;
        Objects.requireNonNull(zzbqkVar);
        this.zzb = zzbqkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzf().zzb(this.zza);
    }
}