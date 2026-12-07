package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxk implements Runnable {
    final /* synthetic */ zzbxm zza;

    /* synthetic */ zzbxk(zzbxm zzbxmVar, byte[] bArr) {
        Objects.requireNonNull(zzbxmVar);
        this.zza = zzbxmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbxm zzbxmVar = this.zza;
        byte[] bArr = null;
        if (!zzbxmVar.zzh()) {
            zzbxmVar.zzj(null);
            return;
        }
        long jZzg = zzbxmVar.zzg();
        long jZzc = zzbxmVar.zzc();
        if (jZzg - jZzc > 0) {
            zzbxmVar.zzj(zzbxmVar.zzd().schedule(new zzbxl(zzbxmVar, bArr), zzbxmVar.zzg() - jZzc, TimeUnit.NANOSECONDS));
        } else {
            zzbxmVar.zzi(false);
            zzbxmVar.zzj(null);
            zzbxmVar.zzf().run();
        }
    }
}