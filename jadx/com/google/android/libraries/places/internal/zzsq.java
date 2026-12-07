package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzsq extends zztw {
    private static final zztl zza = new zzsp();
    private final AtomicLong zzb = new AtomicLong(2147483647L);

    zzsq() {
    }

    static zztw zza(zzup zzupVar, zztj zztjVar) {
        Integer num = (Integer) zzupVar.zzd(zztd.zzb);
        if (num == null) {
            return null;
        }
        zzsq zzsqVar = (zzsq) zza.zzb(zztjVar, zzupVar);
        return zzsqVar.zzb.incrementAndGet() >= ((long) num.intValue()) ? zzsqVar : zztw.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zztw
    public final void zzb() {
        this.zzb.set(0L);
    }
}