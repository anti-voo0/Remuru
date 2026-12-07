package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqa implements s0<zzpz> {
    private static zzqa zza = new zzqa();
    private final s0<zzpz> zzb = t0.e(new zzqc());

    @e
    public static boolean zza() {
        return ((zzpz) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzpz) zza.get()).zzb();
    }

    @e
    public static boolean zzc() {
        return ((zzpz) zza.get()).zzc();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzpz get() {
        return this.zzb.get();
    }
}