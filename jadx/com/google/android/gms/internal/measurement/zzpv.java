package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpv implements s0<zzpy> {
    private static zzpv zza = new zzpv();
    private final s0<zzpy> zzb = t0.e(new zzpx());

    @e
    public static boolean zza() {
        return ((zzpy) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzpy) zza.get()).zzb();
    }

    @e
    public static boolean zzc() {
        return ((zzpy) zza.get()).zzc();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzpy get() {
        return this.zzb.get();
    }
}