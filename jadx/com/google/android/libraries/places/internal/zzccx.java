package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccx {
    private final zzccx[] zza;
    private final int zzb;
    private final int zzc;

    zzccx() {
        this.zza = new zzccx[256];
        this.zzb = 0;
        this.zzc = 0;
    }

    final /* synthetic */ zzccx[] zza() {
        return this.zza;
    }

    final /* synthetic */ int zzb() {
        return this.zzb;
    }

    final /* synthetic */ int zzc() {
        return this.zzc;
    }

    zzccx(int i10, int i11) {
        this.zza = null;
        this.zzb = i10;
        int i12 = i11 & 7;
        this.zzc = i12 == 0 ? 8 : i12;
    }
}