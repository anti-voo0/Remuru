package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrr implements s0<zzru> {
    private static zzrr zza = new zzrr();
    private final s0<zzru> zzb = t0.e(new zzrt());

    @e
    public static boolean zza() {
        return ((zzru) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzru) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzru get() {
        return this.zzb.get();
    }
}