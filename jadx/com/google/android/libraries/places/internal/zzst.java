package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzst extends zztw {
    private static final zztl zza = new zzsr();
    private final AtomicLong zzb = new AtomicLong(-1);

    zzst() {
    }

    static zztw zza(zzup zzupVar, zztj zztjVar, long j10) {
        if (((zzss) zzupVar.zzd(zztd.zzd)) == null) {
            return null;
        }
        zzst zzstVar = (zzst) zza.zzb(zztjVar, zzupVar);
        zzwx.zzb(j10 >= 0, "timestamp cannot be negative");
        AtomicLong atomicLong = zzstVar.zzb;
        long j11 = atomicLong.get();
        if (j11 >= 0) {
            throw null;
        }
        atomicLong.compareAndSet(j11, -j10);
        return zzstVar;
    }

    @Override // com.google.android.libraries.places.internal.zztw
    public final void zzb() {
        AtomicLong atomicLong = this.zzb;
        atomicLong.set(Math.max(-atomicLong.get(), 0L));
    }
}