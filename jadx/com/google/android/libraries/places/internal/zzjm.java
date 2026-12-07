package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzjm implements zzbia {
    private final zzbid zza;
    private final zzbid zzb;

    private zzjm(zzbid zzbidVar, zzbid zzbidVar2) {
        this.zza = zzbidVar;
        this.zzb = zzbidVar2;
    }

    public static zzjm zza(zzbid zzbidVar, zzbid zzbidVar2) {
        return new zzjm(zzbidVar, zzbidVar2);
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzjl(((zzmo) this.zza).zzb(), (zzblq) this.zzb.zzb());
    }
}