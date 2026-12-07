package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbtp implements zzbvt {
    final zzbpr zza;
    boolean zzb;
    final /* synthetic */ zzbtr zzc;

    zzbtp(zzbtr zzbtrVar, zzbpr zzbprVar) {
        Objects.requireNonNull(zzbtrVar);
        this.zzc = zzbtrVar;
        this.zzb = false;
        this.zza = zzbprVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final zzbik zza(zzbik zzbikVar) {
        Iterator it = this.zzc.zzp().iterator();
        if (!it.hasNext()) {
            return zzbikVar;
        }
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zzb() {
        zzbtr zzbtrVar = this.zzc;
        zzbtrVar.zzo().zza(2, "READY");
        zzbtm zzbtmVar = new zzbtm(this);
        zzbno zzbnoVarZzq = zzbtrVar.zzq();
        zzbnoVarZzq.zzb(zzbtmVar);
        zzbnoVarZzq.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zzc(boolean z10) {
        this.zzc.zzj(this.zza, z10);
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zzd(zzbng zzbngVar) {
        Object[] objArr = {this.zza.zzc(), zzbtr.zzM(zzbngVar)};
        zzbtr zzbtrVar = this.zzc;
        zzbtrVar.zzo().zzb(2, "{0} SHUTDOWN with {1}", objArr);
        this.zzb = true;
        zzbtn zzbtnVar = new zzbtn(this, zzbngVar);
        zzbno zzbnoVarZzq = zzbtrVar.zzq();
        zzbnoVarZzq.zzb(zzbtnVar);
        zzbnoVarZzq.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbvt
    public final void zze() {
        j0.h0(this.zzb, "transportShutdown() must be called before transportTerminated().");
        zzbpr zzbprVar = this.zza;
        Object[] objArr = {zzbprVar.zzc()};
        zzbtr zzbtrVar = this.zzc;
        zzbtrVar.zzo().zzb(2, "{0} Terminated", objArr);
        zzbtrVar.zzn().zzg(zzbprVar);
        zzbtrVar.zzj(zzbprVar, false);
        Iterator it = zzbtrVar.zzp().iterator();
        if (it.hasNext()) {
            zzbprVar.zzf();
            throw null;
        }
        zzbno zzbnoVarZzq = zzbtrVar.zzq();
        zzbnoVarZzq.zzb(new zzbto(this));
        zzbnoVarZzq.zza();
    }
}