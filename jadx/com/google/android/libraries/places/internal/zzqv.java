package com.google.android.libraries.places.internal;

import com.google.common.collect.k6;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzqv extends zzrv {
    private final k6 zza;
    private final k6 zzb;
    private final UUID zzc;
    private final long zzd;

    /* synthetic */ zzqv(k6 k6Var, k6 k6Var2, UUID uuid, long j10, byte[] bArr) {
        this.zza = k6Var;
        this.zzb = k6Var2;
        this.zzc = uuid;
        this.zzd = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzrv) {
            zzrv zzrvVar = (zzrv) obj;
            if (this.zza.equals(zzrvVar.zza()) && this.zzb.equals(zzrvVar.zzb()) && this.zzc.equals(zzrvVar.zzc()) && this.zzd == zzrvVar.zzd()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode();
        long j10 = this.zzd;
        return (iHashCode * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    public final k6 zza() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    public final k6 zzb() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    public final UUID zzc() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    public final long zzd() {
        return this.zzd;
    }
}