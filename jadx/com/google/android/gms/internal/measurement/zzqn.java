package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqn implements s0<zzqq> {
    private static zzqn zza = new zzqn();
    private final s0<zzqq> zzb = t0.e(new zzqp());

    @e
    public static boolean zza() {
        return ((zzqq) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzqq) zza.get()).zzb();
    }

    @e
    public static boolean zzc() {
        return ((zzqq) zza.get()).zzc();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzqq get() {
        return this.zzb.get();
    }
}