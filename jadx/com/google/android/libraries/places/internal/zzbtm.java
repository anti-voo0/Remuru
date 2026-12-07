package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtm implements Runnable {
    final /* synthetic */ zzbtp zza;

    zzbtm(zzbtp zzbtpVar) {
        Objects.requireNonNull(zzbtpVar);
        this.zza = zzbtpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbtp zzbtpVar = this.zza;
        zzbtr zzbtrVar = zzbtpVar.zzc;
        zzbtrVar.zzI(null);
        if (zzbtrVar.zzF() != null) {
            j0.h0(zzbtrVar.zzC() == null, "Unexpected non-null activeTransport");
            zzbtpVar.zza.zzd(zzbtrVar.zzF());
            return;
        }
        zzbpr zzbprVar = zzbtpVar.zza;
        if (zzbtrVar.zzA() == zzbprVar) {
            zzbtrVar.zzD(zzbprVar);
            zzbtrVar.zzB(null);
            zzbtrVar.zzH(zzbtrVar.zzr().zzf());
            zzbtrVar.zzh(zzbjj.READY);
        }
    }
}