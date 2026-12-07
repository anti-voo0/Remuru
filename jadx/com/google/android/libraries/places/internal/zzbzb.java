package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzb extends zzbsg {
    private final zzbyy zza;

    zzbzb(zzbmq zzbmqVar, zzbyy zzbyyVar, zzbno zzbnoVar) {
        super(zzbmqVar);
        this.zza = zzbyyVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbsg, com.google.android.libraries.places.internal.zzbmq
    public final void zzb(zzbmm zzbmmVar) {
        super.zzb(new zzbza(this, zzbmmVar));
    }

    @Override // com.google.android.libraries.places.internal.zzbsg, com.google.android.libraries.places.internal.zzbmq
    public final void zzc() {
        super.zzc();
        this.zza.zzb();
    }

    final /* synthetic */ zzbyy zze() {
        return this.zza;
    }
}