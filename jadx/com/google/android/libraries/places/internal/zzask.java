package com.google.android.libraries.places.internal;

import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzask implements zzbiu {
    private final zzceo zza;
    private final Class zzb;
    private final Class zzc;

    zzask(zzceo zzceoVar, int i10, Class cls, Class cls2) {
        this.zza = zzceoVar;
        this.zzb = cls;
        this.zzc = cls2;
    }

    @Override // com.google.android.libraries.places.internal.zzbiu
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar, zzbip zzbipVar) {
        try {
            k6 k6Var = (k6) this.zza.zzb();
            zzasl.zzb(zzbmfVar, this.zzb, true);
            zzasl.zzb(zzbmfVar, this.zzc, false);
            return new zzatl(new zzatg(zzbipVar, zzbmfVar, zzbioVar, 2, k6Var));
        } catch (zzbnh e10) {
            return new zzatu(zzbng.zzb(e10));
        }
    }
}