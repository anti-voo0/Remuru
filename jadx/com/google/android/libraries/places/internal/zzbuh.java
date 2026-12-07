package com.google.android.libraries.places.internal;

import java.util.HashSet;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuh extends zzbyw {
    final /* synthetic */ zzbmf zza;
    final /* synthetic */ zzbio zzb;
    final /* synthetic */ zzbjo zzc;
    final /* synthetic */ zzbui zzd;

    /* JADX WARN: Illegal instructions before constructor call */
    zzbuh(zzbui zzbuiVar, zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbyx zzbyxVar, zzbsr zzbsrVar, zzbjo zzbjoVar) {
        this.zza = zzbmfVar;
        this.zzb = zzbioVar;
        this.zzc = zzbjoVar;
        Objects.requireNonNull(zzbuiVar);
        this.zzd = zzbuiVar;
        zzbvi zzbviVar = zzbuiVar.zzb;
        super(zzbmfVar, zzbmaVar, zzbviVar.zzad(), zzbviVar.zzae(), zzbviVar.zzaf(), zzbviVar.zzp(zzbioVar), zzbuiVar.zzb.zzu().zzb(), zzbyxVar, zzbsrVar, zzbuiVar.zza);
    }

    @Override // com.google.android.libraries.places.internal.zzbyw
    final zzbng zze() {
        zzbvh zzbvhVarZzL = this.zzd.zzb.zzL();
        synchronized (zzbvhVarZzL.zza) {
            try {
                zzbng zzbngVar = zzbvhVarZzL.zzc;
                if (zzbngVar != null) {
                    return zzbngVar;
                }
                zzbvhVarZzL.zzb.add(this);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbyw
    final void zzg() {
        zzbng zzbngVar;
        zzbvh zzbvhVarZzL = this.zzd.zzb.zzL();
        synchronized (zzbvhVarZzL.zza) {
            try {
                zzbvhVarZzL.zzb.remove(this);
                if (zzbvhVarZzL.zzb.isEmpty()) {
                    zzbngVar = zzbvhVarZzL.zzc;
                    zzbvhVarZzL.zzb = new HashSet();
                } else {
                    zzbngVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zzbngVar != null) {
            zzbvhVarZzL.zzd.zzK().zzd(zzbngVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbyw
    final zzbpc zzh(zzbma zzbmaVar, zzbix zzbixVar, int i10, boolean z10) {
        zzbio zzbioVarZzf = this.zzb.zzf(zzbixVar);
        zzbja[] zzbjaVarArrZzf = zzbsq.zzf(zzbioVarZzf, zzbmaVar, i10, z10);
        zzbjo zzbjoVarZzb = this.zzc.zzb();
        try {
            return this.zzd.zzb.zzK().zzb(this.zza, zzbmaVar, zzbioVarZzf, zzbjaVarArrZzf);
        } finally {
            this.zzc.zzc(zzbjoVarZzb);
        }
    }
}