package com.google.android.libraries.places.internal;

import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztz extends zztw {
    private static final zztl zzb = new zztx();
    private static final ThreadLocal zze = new zzty();
    final AtomicInteger zza = new AtomicInteger();

    zztz() {
    }

    static zztw zza(zzup zzupVar, zztj zztjVar) {
        Integer num = (Integer) zzupVar.zzd(zztd.zzc);
        if (num == null || num.intValue() <= 0) {
            return null;
        }
        zztz zztzVar = (zztz) zzb.zzb(zztjVar, zzupVar);
        return (((Random) zze.get()).nextInt(num.intValue()) == 0 ? zztzVar.zza.incrementAndGet() : zztzVar.zza.get()) > 0 ? zztzVar : zztw.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zztw
    public final void zzb() {
        this.zza.decrementAndGet();
    }
}