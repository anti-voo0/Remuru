package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpp implements s0<zzps> {
    private static zzpp zza = new zzpp();
    private final s0<zzps> zzb = t0.e(new zzpr());

    @e
    public static boolean zza() {
        return ((zzps) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzps) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzps get() {
        return this.zzb.get();
    }
}