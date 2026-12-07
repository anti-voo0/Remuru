package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpu implements s0<zzpt> {
    private static zzpu zza = new zzpu();
    private final s0<zzpt> zzb = t0.e(new zzpw());

    @e
    public static boolean zza() {
        return ((zzpt) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzpt) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzpt get() {
        return this.zzb.get();
    }
}