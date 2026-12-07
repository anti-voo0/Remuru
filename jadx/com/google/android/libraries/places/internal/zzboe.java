package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzboe {
    final /* synthetic */ zzbof zza;
    private final long zzb;

    /* synthetic */ zzboe(zzbof zzbofVar, long j10, byte[] bArr) {
        Objects.requireNonNull(zzbofVar);
        this.zza = zzbofVar;
        this.zzb = j10;
    }

    public final void zza() {
        zzbof zzbofVar = this.zza;
        AtomicLong atomicLongZzd = zzbofVar.zzd();
        long j10 = this.zzb;
        long jMax = Math.max(j10 + j10, j10);
        if (atomicLongZzd.compareAndSet(j10, jMax)) {
            String strZzc = zzbofVar.zzc();
            zzbof.zza.logp(Level.WARNING, "io.grpc.internal.AtomicBackoff$State", "backoff", "Increased {0} to {1}", new Object[]{strZzc, Long.valueOf(jMax)});
        }
    }
}