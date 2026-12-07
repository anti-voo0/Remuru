package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmd<K, V> {
    static <K, V> int zza(zzmc<K, V> zzmcVar, K k10, V v10) {
        return zzkv.zza(zzmcVar.zza, 1, k10) + zzkv.zza(zzmcVar.zzc, 2, v10);
    }

    static <K, V> void zza(zzkl zzklVar, zzmc<K, V> zzmcVar, K k10, V v10) throws IOException {
        zzkv.zza(zzklVar, zzmcVar.zza, 1, k10);
        zzkv.zza(zzklVar, zzmcVar.zzc, 2, v10);
    }
}