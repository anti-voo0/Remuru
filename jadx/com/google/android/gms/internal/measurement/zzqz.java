package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqz implements s0<zzrc> {
    private static zzqz zza = new zzqz();
    private final s0<zzrc> zzb = t0.e(new zzrb());

    @e
    public static boolean zza() {
        return ((zzrc) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzrc) zza.get()).zzb();
    }

    @e
    public static boolean zzc() {
        return ((zzrc) zza.get()).zzc();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzrc get() {
        return this.zzb.get();
    }
}