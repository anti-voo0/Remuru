package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqj implements Runnable {
    final /* synthetic */ zzbqk zza;

    zzbqj(zzbqk zzbqkVar) {
        Objects.requireNonNull(zzbqkVar);
        this.zza = zzbqkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf().zzd();
    }
}