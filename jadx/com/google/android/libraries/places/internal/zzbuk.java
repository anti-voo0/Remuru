package com.google.android.libraries.places.internal;

import java.util.concurrent.Executor;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuk extends zzbjz {
    private final zzbkm zza;
    private final zzbip zzb;
    private final Executor zzc;
    private final zzbmf zzd;
    private final zzbjo zze;
    private zzbio zzf;
    private zzbit zzg;

    zzbuk(zzbkm zzbkmVar, zzbip zzbipVar, Executor executor, zzbmf zzbmfVar, zzbio zzbioVar) {
        this.zza = zzbkmVar;
        this.zzb = zzbipVar;
        this.zzd = zzbmfVar;
        executor = zzbioVar.zzj() != null ? zzbioVar.zzj() : executor;
        this.zzc = executor;
        this.zzf = zzbioVar.zze(executor);
        this.zze = zzbjo.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzbjz, com.google.android.libraries.places.internal.zzbit
    public final void zza(zzbis zzbisVar, zzbma zzbmaVar) {
        zzbio zzbioVar = this.zzf;
        zzbld zzbldVar = zzbvi.zzi;
        zzbmf zzbmfVar = this.zzd;
        zzbkl zzbklVarZza = this.zza.zza(new zzbxb(zzbmfVar, zzbmaVar, zzbioVar, zzbldVar));
        zzbng zzbngVarZza = zzbklVarZza.zza();
        if (!zzbngVarZza.zzj()) {
            this.zzc.execute(new zzbuj(this, zzbisVar, zzbsq.zzi(zzbngVarZza)));
            this.zzg = zzbvi.zzaj;
        } else {
            zzbvq zzbvqVarZze = ((zzbvs) zzbklVarZza.zzb()).zze(zzbmfVar);
            if (zzbvqVarZze != null) {
                this.zzf = this.zzf.zzh(zzbvq.zza, zzbvqVarZze);
            }
            zzbit zzbitVarZza = this.zzb.zza(zzbmfVar, this.zzf);
            this.zzg = zzbitVarZza;
            zzbitVarZza.zza(zzbisVar, zzbmaVar);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmv, com.google.android.libraries.places.internal.zzbit
    public final void zze(@h String str, @h Throwable th) {
        zzbit zzbitVar = this.zzg;
        if (zzbitVar != null) {
            zzbitVar.zze(str, th);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz, com.google.android.libraries.places.internal.zzbmv
    protected final zzbit zzf() {
        return this.zzg;
    }

    final /* synthetic */ zzbjo zzg() {
        return this.zze;
    }
}