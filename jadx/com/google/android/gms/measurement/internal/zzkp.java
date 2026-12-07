package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkp implements Runnable {
    private final /* synthetic */ com.google.android.gms.internal.measurement.zzdl zza;
    private final /* synthetic */ zzjk zzb;

    zzkp(zzjk zzjkVar, com.google.android.gms.internal.measurement.zzdl zzdlVar) {
        this.zza = zzdlVar;
        this.zzb = zzjkVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0069 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Long lValueOf;
        zznb zznbVarZzp = this.zzb.zzp();
        if (zznbVarZzp.zzk().zzn().zzj()) {
            if (!zznbVarZzp.zzk().zza(zznbVarZzp.zzb().currentTimeMillis()) && zznbVarZzp.zzk().zzl.zza() != 0) {
                lValueOf = Long.valueOf(zznbVarZzp.zzk().zzl.zza());
            }
            if (lValueOf == null) {
                this.zzb.zzu.zzt().zza(this.zza, lValueOf.longValue());
                return;
            }
            try {
                this.zza.zza(null);
                return;
            } catch (RemoteException e10) {
                this.zzb.zzu.zzj().zzg().zza("getSessionId failed with exception", e10);
                return;
            }
        }
        zznbVarZzp.zzj().zzv().zza("Analytics storage consent denied; will not get session id");
        lValueOf = null;
        if (lValueOf == null) {
        }
    }
}