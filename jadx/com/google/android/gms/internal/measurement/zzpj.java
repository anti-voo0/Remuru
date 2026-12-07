package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpj implements s0<zzpm> {
    private static zzpj zza = new zzpj();
    private final s0<zzpm> zzb = t0.e(new zzpl());

    @e
    public static boolean zza() {
        return ((zzpm) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzpm) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzpm get() {
        return this.zzb.get();
    }
}