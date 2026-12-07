package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcdt extends zzcdq {
    private final zzcdp zza;
    private Object zzb;
    private boolean zzc;

    zzcdt(zzcdp zzcdpVar) {
        super(null);
        this.zzc = false;
        this.zza = zzcdpVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zza(zzbma zzbmaVar) {
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzb(Object obj) {
        if (this.zzc) {
            throw new zzbnj(zzbng.zzh.zze("More than one value received for unary call"), null);
        }
        this.zzb = obj;
        this.zzc = true;
    }

    @Override // com.google.android.libraries.places.internal.zzbis
    public final void zzc(zzbng zzbngVar, zzbma zzbmaVar) {
        if (!zzbngVar.zzj()) {
            this.zza.setException(new zzbnj(zzbngVar, zzbmaVar));
            return;
        }
        if (!this.zzc) {
            this.zza.setException(new zzbnj(zzbng.zzh.zze("No value received for unary call"), zzbmaVar));
        }
        this.zza.set(this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzcdq
    final void zze() {
        this.zza.zza().zzc(2);
    }
}