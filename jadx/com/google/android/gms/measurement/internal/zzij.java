package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzij implements Callable<List<zzom>> {
    private final /* synthetic */ String zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ String zzc;
    private final /* synthetic */ zzia zzd;

    zzij(zzia zziaVar, String str, String str2, String str3) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zziaVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zzom> call() throws Exception {
        zzia.zza(this.zzd).zzr();
        return zzia.zza(this.zzd).zzf().zzb(this.zza, this.zzb, this.zzc);
    }
}