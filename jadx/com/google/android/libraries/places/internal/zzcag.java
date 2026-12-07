package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcag extends zzcal {
    final /* synthetic */ zzcai zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcag(zzcai zzcaiVar, zzccn zzccnVar) {
        super(zzccnVar);
        Objects.requireNonNull(zzcaiVar);
        this.zza = zzcaiVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcal, com.google.android.libraries.places.internal.zzccn
    public final void zza(zzccz zzcczVar) throws IOException {
        zzcai zzcaiVar = this.zza;
        zzcaiVar.zzl(zzcaiVar.zzk() + 1);
        super.zza(zzcczVar);
    }

    @Override // com.google.android.libraries.places.internal.zzcal, com.google.android.libraries.places.internal.zzccn
    public final void zzb(int i10, zzcck zzcckVar) throws IOException {
        zzcai zzcaiVar = this.zza;
        zzcaiVar.zzl(zzcaiVar.zzk() + 1);
        super.zzb(i10, zzcckVar);
    }

    @Override // com.google.android.libraries.places.internal.zzcal, com.google.android.libraries.places.internal.zzccn
    public final void zzc(boolean z10, int i10, int i11) throws IOException {
        if (z10) {
            zzcai zzcaiVar = this.zza;
            zzcaiVar.zzl(zzcaiVar.zzk() + 1);
        }
        super.zzc(z10, i10, i11);
    }
}