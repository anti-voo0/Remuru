package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcef extends zzceb {
    final /* synthetic */ zzceh zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzcef(zzceh zzcehVar, Object obj, zzbla zzblaVar) {
        super(zzcehVar, obj, zzblaVar);
        Objects.requireNonNull(zzcehVar);
        this.zzb = zzcehVar;
    }

    @Override // com.google.android.libraries.places.internal.zzceb
    protected final zzcea zza() {
        return new zzcee(this);
    }
}