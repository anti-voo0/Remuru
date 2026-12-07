package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzrx implements s0<zzsa> {
    private static zzrx zza = new zzrx();
    private final s0<zzsa> zzb = t0.e(new zzrz());

    @e
    public static boolean zza() {
        return ((zzsa) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzsa) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzsa get() {
        return this.zzb.get();
    }
}