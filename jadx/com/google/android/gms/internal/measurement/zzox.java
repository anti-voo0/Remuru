package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzox implements s0<zzpa> {
    private static zzox zza = new zzox();
    private final s0<zzpa> zzb = t0.e(new zzoz());

    @e
    public static boolean zza() {
        return ((zzpa) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzpa) zza.get()).zzb();
    }

    @e
    public static boolean zzc() {
        return ((zzpa) zza.get()).zzc();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzpa get() {
        return this.zzb.get();
    }
}