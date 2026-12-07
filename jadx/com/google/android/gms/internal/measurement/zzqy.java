package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqy implements s0<zzqx> {
    private static zzqy zza = new zzqy();
    private final s0<zzqx> zzb = t0.e(new zzra());

    @e
    public static boolean zza() {
        return ((zzqx) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzqx) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzqx get() {
        return this.zzb.get();
    }
}