package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdr extends zzcdq {
    private final zzcdy zza;
    private final zzcdo zzb;
    private boolean zzc;

    zzcdr(zzcdy zzcdyVar, zzcdo zzcdoVar) {
        super(null);
        this.zza = zzcdyVar;
        this.zzb = zzcdoVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zza(zzbma zzbmaVar) {
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzb(Object obj) {
        if (this.zzc) {
            throw new zzbnj(zzbng.zzh.zze("More than one responses received for unary or client-streaming call"), null);
        }
        this.zzc = true;
        this.zza.zzc(obj);
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzc(zzbng zzbngVar, zzbma zzbmaVar) {
        if (zzbngVar.zzj()) {
            this.zza.zzb();
        } else {
            this.zza.zza(new zzbnj(zzbngVar, zzbmaVar));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzd() {
    }

    @Override // com.google.android.libraries.places.internal.zzcdq
    final void zze() {
        this.zzb.zzd(1);
    }
}