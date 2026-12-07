package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztv {
    private static final zztl zza = new zztu();
    private final AtomicBoolean zzb = new AtomicBoolean();
    private final AtomicInteger zzc = new AtomicInteger();

    private zztv() {
    }

    static int zza(zztw zztwVar, zztj zztjVar, zzup zzupVar) {
        zztv zztvVar = (zztv) zza.zzb(zztjVar, zzupVar);
        int iIncrementAndGet = zztvVar.zzc.incrementAndGet();
        if (zztwVar == zztw.zzc || !zztvVar.zzb.compareAndSet(false, true)) {
            return -1;
        }
        try {
            zztwVar.zzb();
            zztvVar.zzb.set(false);
            zztvVar.zzc.addAndGet(-iIncrementAndGet);
            return iIncrementAndGet - 1;
        } catch (Throwable th) {
            zztvVar.zzb.set(false);
            throw th;
        }
    }

    /* synthetic */ zztv(byte[] bArr) {
    }
}