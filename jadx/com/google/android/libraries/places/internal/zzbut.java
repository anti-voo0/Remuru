package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbut extends zzbip {
    final /* synthetic */ zzbvc zza;

    zzbut(zzbvc zzbvcVar) {
        Objects.requireNonNull(zzbvcVar);
        this.zza = zzbvcVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final zzbit zza(zzbmf zzbmfVar, zzbio zzbioVar) {
        zzbvi zzbviVar = this.zza.zza;
        zzbpb zzbpbVar = new zzbpb(zzbmfVar, zzbviVar.zzp(zzbioVar), zzbioVar, zzbviVar.zzah(), zzbviVar.zzR() ? null : zzbviVar.zzu().zzb(), zzbviVar.zzT(), null);
        zzbpbVar.zzf(zzbviVar.zzy());
        return zzbpbVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbip
    public final String zzb() {
        return this.zza.zzg();
    }
}