package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbh extends zzfz {
    private Money zza;
    private Money zzb;

    zzbh() {
    }

    @Override // com.google.android.libraries.places.api.model.zzfz
    public final zzfz zza(@q0 Money money) {
        this.zza = money;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzfz
    public final zzfz zzb(@q0 Money money) {
        this.zzb = money;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzfz
    public final zzga zzc() {
        return new zzer(this.zza, this.zzb);
    }
}