package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqb implements Runnable {
    final /* synthetic */ Object zza;
    final /* synthetic */ zzbql zzb;

    zzbqb(zzbql zzbqlVar, Object obj) {
        this.zza = obj;
        Objects.requireNonNull(zzbqlVar);
        this.zzb = zzbqlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzk().zzb(this.zza);
    }
}