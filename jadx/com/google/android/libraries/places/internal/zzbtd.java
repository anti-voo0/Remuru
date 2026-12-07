package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtd implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbtr zzb;

    zzbtd(zzbtr zzbtrVar, zzbng zzbngVar) {
        this.zza = zzbngVar;
        Objects.requireNonNull(zzbtrVar);
        this.zzb = zzbtrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtr zzbtrVar = this.zzb;
        zzbjj zzbjjVarZzc = zzbtrVar.zzE().zzc();
        zzbjj zzbjjVar = zzbjj.SHUTDOWN;
        if (zzbjjVarZzc == zzbjjVar) {
            return;
        }
        zzbng zzbngVar = this.zza;
        zzbtrVar.zzG(zzbngVar);
        zzbvu zzbvuVarZzC = zzbtrVar.zzC();
        zzbtrVar.zzD(null);
        zzbtrVar.zzB(null);
        zzbtrVar.zzh(zzbjjVar);
        zzbtrVar.zzr().zzd();
        if (zzbtrVar.zzy().isEmpty()) {
            zzbtrVar.zzi();
        }
        zzbtrVar.zzk();
        if (zzbtrVar.zzu() != null) {
            zzbtrVar.zzu().zza();
            zzbtrVar.zzw().zzd(zzbngVar);
            zzbtrVar.zzv(null);
            zzbtrVar.zzx(null);
        }
        if (zzbvuVarZzC != null) {
            zzbvuVarZzC.zzd(zzbngVar);
        }
        zzbpr zzbprVarZzA = zzbtrVar.zzA();
        if (zzbprVarZzA != null) {
            zzbprVarZzA.zzd(zzbngVar);
        }
    }
}