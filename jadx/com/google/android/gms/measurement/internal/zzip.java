package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzip implements Callable<zzak> {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ zzia zzb;

    zzip(zzia zziaVar, zzp zzpVar) {
        this.zza = zzpVar;
        this.zzb = zziaVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ zzak call() throws Exception {
        zzia.zza(this.zzb).zzr();
        return new zzak(zzia.zza(this.zzb).zza(this.zza.zza));
    }
}