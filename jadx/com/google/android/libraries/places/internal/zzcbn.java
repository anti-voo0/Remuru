package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbn implements zzcac {
    zzcbn() {
    }

    @Override // com.google.android.libraries.places.internal.zzcac
    public final zzcab zza(int i10) {
        return new zzcbm(new zzceu(), Math.min(1048576, ((i10 + 8191) / 8192) * 8192));
    }
}