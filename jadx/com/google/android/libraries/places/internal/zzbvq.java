package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvq {
    static final zzbin zza = zzbin.zza("io.grpc.internal.ManagedChannelServiceConfig.MethodInfo");
    final Long zzb;
    final Boolean zzc;
    final Integer zzd;
    final Integer zze;
    final zzbyx zzf;
    final zzbsr zzg;

    zzbvq(Map map, boolean z10, int i10, int i11) {
        long j10;
        zzbyx zzbyxVar;
        zzbsr zzbsrVar;
        this.zzb = zzbtu.zzh(map, "timeout");
        this.zzc = zzbtu.zzi(map, "waitForReady");
        Integer numZzf = zzbtu.zzf(map, "maxResponseMessageBytes");
        this.zzd = numZzf;
        if (numZzf != null) {
            j0.u(numZzf.intValue() >= 0, "maxInboundMessageSize %s exceeds bounds", numZzf);
        }
        Integer numZzf2 = zzbtu.zzf(map, "maxRequestMessageBytes");
        this.zze = numZzf2;
        if (numZzf2 != null) {
            j0.u(numZzf2.intValue() >= 0, "maxOutboundMessageSize %s exceeds bounds", numZzf2);
        }
        Map mapZzd = z10 ? zzbtu.zzd(map, "retryPolicy") : null;
        if (mapZzd == null) {
            j10 = 0;
            zzbyxVar = null;
        } else {
            Integer numZzf3 = zzbtu.zzf(mapZzd, "maxAttempts");
            j0.F(numZzf3, "maxAttempts cannot be empty");
            int iIntValue = numZzf3.intValue();
            j0.k(iIntValue >= 2, "maxAttempts must be greater than 1: %s", iIntValue);
            int iMin = Math.min(iIntValue, 5);
            Long lZzh = zzbtu.zzh(mapZzd, "initialBackoff");
            j0.F(lZzh, "initialBackoff cannot be empty");
            long jLongValue = lZzh.longValue();
            j0.p(jLongValue > 0, "initialBackoffNanos must be greater than 0: %s", jLongValue);
            Long lZzh2 = zzbtu.zzh(mapZzd, "maxBackoff");
            j0.F(lZzh2, "maxBackoff cannot be empty");
            long jLongValue2 = lZzh2.longValue();
            j0.p(jLongValue2 > 0, "maxBackoff must be greater than 0: %s", jLongValue2);
            Double dZze = zzbtu.zze(mapZzd, "backoffMultiplier");
            j0.F(dZze, "backoffMultiplier cannot be empty");
            double dDoubleValue = dZze.doubleValue();
            j10 = 0;
            j0.u(dDoubleValue > 0.0d, "backoffMultiplier must be greater than 0: %s", dZze);
            Long lZzh3 = zzbtu.zzh(mapZzd, "perAttemptRecvTimeout");
            j0.u(lZzh3 == null || lZzh3.longValue() >= 0, "perAttemptRecvTimeout cannot be negative: %s", lZzh3);
            Set setZza = zzbzk.zza(mapZzd);
            j0.e((lZzh3 == null && setZza.isEmpty()) ? false : true, "retryableStatusCodes cannot be empty without perAttemptRecvTimeout");
            zzbyxVar = new zzbyx(iMin, jLongValue, jLongValue2, dDoubleValue, lZzh3, setZza);
        }
        this.zzf = zzbyxVar;
        Map mapZzd2 = z10 ? zzbtu.zzd(map, "hedgingPolicy") : null;
        if (mapZzd2 == null) {
            zzbsrVar = null;
        } else {
            Integer numZzf4 = zzbtu.zzf(mapZzd2, "maxAttempts");
            j0.F(numZzf4, "maxAttempts cannot be empty");
            int iIntValue2 = numZzf4.intValue();
            j0.k(iIntValue2 >= 2, "maxAttempts must be greater than 1: %s", iIntValue2);
            int iMin2 = Math.min(iIntValue2, 5);
            Long lZzh4 = zzbtu.zzh(mapZzd2, "hedgingDelay");
            j0.F(lZzh4, "hedgingDelay cannot be empty");
            long jLongValue3 = lZzh4.longValue();
            j0.p(jLongValue3 >= j10, "hedgingDelay must not be negative: %s", jLongValue3);
            zzbsrVar = new zzbsr(iMin2, jLongValue3, zzbzk.zzb(mapZzd2));
        }
        this.zzg = zzbsrVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbvq)) {
            return false;
        }
        zzbvq zzbvqVar = (zzbvq) obj;
        return d0.a(this.zzb, zzbvqVar.zzb) && d0.a(this.zzc, zzbvqVar.zzc) && d0.a(this.zzd, zzbvqVar.zzd) && d0.a(this.zze, zzbvqVar.zze) && d0.a(this.zzf, zzbvqVar.zzf) && d0.a(this.zzg, zzbvqVar.zzg);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("timeoutNanos", this.zzb);
        bVarC.f("waitForReady", this.zzc);
        bVarC.f("maxInboundMessageSize", this.zzd);
        bVarC.f("maxOutboundMessageSize", this.zze);
        bVarC.f("retryPolicy", this.zzf);
        bVarC.f("hedgingPolicy", this.zzg);
        return bVarC.toString();
    }
}