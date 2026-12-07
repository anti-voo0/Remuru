package com.google.android.gms.internal.measurement;

import com.google.common.base.s0;
import com.google.common.base.t0;
import md.e;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpo implements s0<zzpn> {
    private static zzpo zza = new zzpo();
    private final s0<zzpn> zzb = t0.e(new zzpq());

    @e
    public static boolean zza() {
        return ((zzpn) zza.get()).zza();
    }

    @e
    public static boolean zzb() {
        return ((zzpn) zza.get()).zzb();
    }

    @Override // com.google.common.base.s0
    public final /* synthetic */ zzpn get() {
        return this.zzb.get();
    }
}