package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvf implements Runnable {
    final /* synthetic */ zzbvg zza;

    zzbvf(zzbvg zzbvgVar) {
        Objects.requireNonNull(zzbvgVar);
        this.zza = zzbvgVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf.zzd(zzbvi.zzd);
    }
}