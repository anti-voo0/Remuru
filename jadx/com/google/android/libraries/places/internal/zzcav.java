package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcav extends zzbnx {
    private static final zzceu zzb = new zzceu();
    private final zzbmf zzc;
    private final String zzd;
    private final zzbzr zze;
    private final String zzf;
    private final zzcau zzg;
    private final zzcat zzh;
    private final zzbik zzi;
    private final boolean zzj;

    zzcav(zzbmf zzbmfVar, zzbma zzbmaVar, zzcak zzcakVar, zzcbe zzcbeVar, zzcbs zzcbsVar, Object obj, int i10, int i11, String str, String str2, zzbzr zzbzrVar, zzcaa zzcaaVar, zzbio zzbioVar, boolean z10) {
        super(new zzcbn(), zzbzrVar, zzcaaVar, zzbmaVar, zzbioVar, false);
        this.zzh = new zzcat(this);
        this.zzj = false;
        j0.F(zzbzrVar, "statsTraceCtx");
        this.zze = zzbzrVar;
        this.zzc = zzbmfVar;
        this.zzf = str;
        this.zzd = str2;
        this.zzi = zzcbeVar.zzf();
        this.zzg = new zzcau(this, i10, zzbzrVar, obj, zzcakVar, zzcbsVar, zzcbeVar, i11, zzbmfVar.zzb(), zzbioVar);
    }

    final boolean zzA() {
        return false;
    }

    final /* synthetic */ zzbmf zzF() {
        return this.zzc;
    }

    final /* synthetic */ String zzG() {
        return this.zzd;
    }

    final /* synthetic */ zzbzr zzH() {
        return this.zze;
    }

    final /* synthetic */ String zzI() {
        return this.zzf;
    }

    final /* synthetic */ zzcau zzJ() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzbpc
    public final zzbik zzam() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzbnx
    protected final /* synthetic */ zzbnw zze() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzbnx
    protected final /* synthetic */ zzbnu zzg() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzbnx, com.google.android.libraries.places.internal.zzbob
    protected final /* synthetic */ zzboa zzp() {
        return this.zzg;
    }

    protected final zzcau zzy() {
        return this.zzg;
    }

    public final zzbmd zzz() {
        return this.zzc.zza();
    }
}