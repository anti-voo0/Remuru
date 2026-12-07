package com.google.android.libraries.places.internal;

import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzatu extends zzbit {

    @l
    private final zzbng zza;

    public zzatu(@l zzbng error) {
        Intrinsics.p(error, "error");
        this.zza = error;
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zza(@l zzbis listener, @l zzbma headers) {
        Intrinsics.p(listener, "listener");
        Intrinsics.p(headers, "headers");
        listener.zzc(this.zza, new zzbma());
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzb(Object obj) {
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzc(int i10) {
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zzd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbit
    public final void zze(@m String str, @m Throwable th) {
    }
}