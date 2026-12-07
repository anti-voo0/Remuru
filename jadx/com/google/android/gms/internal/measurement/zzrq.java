package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrq implements s0<zzrp> {
    private static zzrq zza = new zzrq();
    private final s0<zzrp> zzb = t0.e(new zzrs());

    @e
    public static boolean zza() {
        return ((zzrp) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzrp) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzrp get() {
        return this.zzb.get();
    }
}