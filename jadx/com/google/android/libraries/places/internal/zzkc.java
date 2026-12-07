package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzkc implements zzbia {
    private final zzbid zza;
    private final zzbid zzb;

    private zzkc(zzbid zzbidVar, zzbid zzbidVar2) {
        this.zza = zzbidVar;
        this.zzb = zzbidVar2;
    }

    public static zzkc zza(zzbid zzbidVar, zzbid zzbidVar2) {
        return new zzkc(zzbidVar, zzbidVar2);
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzbid zzbidVar = this.zzb;
        return new zzkb((zzhm) this.zza.zzb(), (zzju) zzbidVar.zzb());
    }
}