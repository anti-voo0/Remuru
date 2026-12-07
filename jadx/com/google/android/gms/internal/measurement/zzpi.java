package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpi implements s0<zzph> {
    private static zzpi zza = new zzpi();
    private final s0<zzph> zzb = t0.e(new zzpk());

    @e
    public static boolean zza() {
        return ((zzph) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzph) zza.get()).zzb();
    }

    @e
    public static boolean zzc() {
        return ((zzph) zza.get()).zzc();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzph get() {
        return this.zzb.get();
    }
}