package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zziv implements Callable<List<zzom>> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ zzia zzb;

    zziv(zzia zziaVar, String str) {
        this.zza = str;
        this.zzb = zziaVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzom> call() throws Exception {
        zzia.zza(this.zzb).zzr();
        return zzia.zza(this.zzb).zzf().zzl(this.zza);
    }
}