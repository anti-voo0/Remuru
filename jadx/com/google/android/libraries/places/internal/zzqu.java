package com.google.android.libraries.places.internal;

import com.google.common.collect.k6;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzqu extends zzru {
    private k6 zza;
    private k6 zzb;
    private UUID zzc;
    private long zzd;
    private byte zze;

    zzqu() {
    }

    @Override // com.google.android.libraries.places.internal.zzru
    public final zzru zza(k6 k6Var) {
        if (k6Var == null) {
            throw new NullPointerException("Null spansNames");
        }
        this.zza = k6Var;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzru
    public final zzru zzb(k6 k6Var) {
        if (k6Var == null) {
            throw new NullPointerException("Null extras");
        }
        this.zzb = k6Var;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzru
    public final zzru zzc(UUID uuid) {
        if (uuid == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        this.zzc = uuid;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzru
    public final zzru zzd(long j10) {
        this.zzd = -1L;
        this.zze = (byte) 1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzru
    public final zzrv zze() {
        k6 k6Var;
        k6 k6Var2;
        UUID uuid;
        if (this.zze == 1 && (k6Var = this.zza) != null && (k6Var2 = this.zzb) != null && (uuid = this.zzc) != null) {
            return new zzqv(k6Var, k6Var2, uuid, this.zzd, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" spansNames");
        }
        if (this.zzb == null) {
            sb2.append(" extras");
        }
        if (this.zzc == null) {
            sb2.append(" rootTraceId");
        }
        if (this.zze == 0) {
            sb2.append(" rootDurationMs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}