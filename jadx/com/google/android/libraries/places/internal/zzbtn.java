package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtn implements Runnable {
    final /* synthetic */ zzbng zza;
    final /* synthetic */ zzbtp zzb;

    zzbtn(zzbtp zzbtpVar, zzbng zzbngVar) {
        this.zza = zzbngVar;
        Objects.requireNonNull(zzbtpVar);
        this.zzb = zzbtpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtp zzbtpVar = this.zzb;
        zzbtr zzbtrVar = zzbtpVar.zzc;
        if (zzbtrVar.zzE().zzc() == zzbjj.SHUTDOWN) {
            return;
        }
        zzbpr zzbprVar = zzbtpVar.zza;
        if (zzbtrVar.zzC() == zzbprVar) {
            zzbtrVar.zzD(null);
            zzbtrVar.zzr().zzd();
            zzbtrVar.zzh(zzbjj.IDLE);
        } else if (zzbtrVar.zzA() == zzbprVar) {
            j0.x0(zzbtrVar.zzE().zzc() == zzbjj.CONNECTING, "Expected state is CONNECTING, actual state is %s", zzbtrVar.zzE().zzc());
            zzbtrVar.zzr().zzc();
            if (zzbtrVar.zzr().zza()) {
                zzbtrVar.zzf();
                return;
            }
            zzbtrVar.zzB(null);
            zzbtrVar.zzr().zzd();
            zzbtrVar.zzg(this.zza);
        }
    }
}