package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbry {
    private final Random zza = new Random();
    private final long zzb;
    private final long zzc;
    private long zzd;

    public zzbry() {
        long nanos = TimeUnit.SECONDS.toNanos(1L);
        this.zzb = nanos;
        this.zzc = TimeUnit.MINUTES.toNanos(2L);
        this.zzd = nanos;
    }

    public final long zza() {
        long j10 = this.zzd;
        double d10 = j10;
        this.zzd = Math.min((long) (1.6d * d10), this.zzc);
        double d11 = 0.2d * d10;
        double d12 = d10 * (-0.2d);
        j0.d(d11 >= d12);
        return j10 + ((long) ((this.zza.nextDouble() * (d11 - d12)) + d12));
    }
}