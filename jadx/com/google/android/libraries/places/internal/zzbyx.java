package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.collect.y6;
import java.util.Arrays;
import java.util.Set;
import tb.g;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
final class zzbyx {
    final int zza;
    final long zzb;
    final long zzc;
    final double zzd;

    @h
    final Long zze;
    final Set zzf;

    zzbyx(int i10, long j10, long j11, double d10, @h Long l10, @g Set set) {
        this.zza = i10;
        this.zzb = j10;
        this.zzc = j11;
        this.zzd = d10;
        this.zze = l10;
        this.zzf = y6.B(set);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbyx)) {
            return false;
        }
        zzbyx zzbyxVar = (zzbyx) obj;
        return this.zza == zzbyxVar.zza && this.zzb == zzbyxVar.zzb && this.zzc == zzbyxVar.zzc && Double.compare(this.zzd, zzbyxVar.zzd) == 0 && d0.a(this.zze, zzbyxVar.zze) && d0.a(this.zzf, zzbyxVar.zzf);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.zza), Long.valueOf(this.zzb), Long.valueOf(this.zzc), Double.valueOf(this.zzd), this.zze, this.zzf});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.d("maxAttempts", this.zza);
        bVarC.e("initialBackoffNanos", this.zzb);
        bVarC.e("maxBackoffNanos", this.zzc);
        bVarC.b("backoffMultiplier", this.zzd);
        bVarC.f("perAttemptRecvTimeoutNanos", this.zze);
        bVarC.f("retryableStatusCodes", this.zzf);
        return bVarC.toString();
    }
}