package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqt implements s0<zzqw> {
    private static zzqt zza = new zzqt();
    private final s0<zzqw> zzb = t0.e(new zzqv());

    @e
    public static boolean zza() {
        return ((zzqw) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzqw) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzqw get() {
        return this.zzb.get();
    }
}