package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqs implements s0<zzqr> {
    private static zzqs zza = new zzqs();
    private final s0<zzqr> zzb = t0.e(new zzqu());

    @e
    public static boolean zza() {
        return ((zzqr) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzqr) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzqr get() {
        return this.zzb.get();
    }
}