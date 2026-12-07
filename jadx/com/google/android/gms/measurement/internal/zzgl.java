package com.google.android.gms.measurement.internal;

import android.support.v4.media.c;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzgl implements Runnable {
    private final /* synthetic */ int zza;
    private final /* synthetic */ String zzb;
    private final /* synthetic */ Object zzc;
    private final /* synthetic */ Object zzd;
    private final /* synthetic */ Object zze;
    private final /* synthetic */ zzgi zzf;

    zzgl(zzgi zzgiVar, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.zza = i10;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        this.zze = obj3;
        this.zzf = zzgiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgu zzguVarZzn = this.zzf.zzu.zzn();
        if (!zzguVarZzn.zzaf()) {
            this.zzf.zza(6, "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (zzgi.zza(this.zzf) == 0) {
            if (this.zzf.zze().zzab()) {
                zzgi.zza(this.zzf, 'C');
            } else {
                zzgi.zza(this.zzf, 'c');
            }
        }
        if (zzgi.zzb(this.zzf) < 0) {
            zzgi.zza(this.zzf, 102001L);
        }
        char cCharAt = "01VDIWEA?".charAt(this.zza);
        char cZza = zzgi.zza(this.zzf);
        long jZzb = zzgi.zzb(this.zzf);
        String strZza = zzgi.zza(true, this.zzb, this.zzc, this.zzd, this.zze);
        StringBuilder sb2 = new StringBuilder("2");
        sb2.append(cCharAt);
        sb2.append(cZza);
        sb2.append(jZzb);
        String strA = c.a(sb2, ":", strZza);
        if (strA.length() > 1024) {
            strA = this.zzb.substring(0, 1024);
        }
        zzgy zzgyVar = zzguVarZzn.zzb;
        if (zzgyVar != null) {
            zzgyVar.zza(strA, 1L);
        }
    }
}