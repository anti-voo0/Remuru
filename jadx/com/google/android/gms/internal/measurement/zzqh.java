package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqh implements s0<zzqk> {
    private static zzqh zza = new zzqh();
    private final s0<zzqk> zzb = t0.e(new zzqj());

    @e
    public static boolean zza() {
        return ((zzqk) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzqk) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzqk get() {
        return this.zzb.get();
    }
}