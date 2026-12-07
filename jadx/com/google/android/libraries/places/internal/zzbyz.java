package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbyz implements Runnable {
    final /* synthetic */ zzbzb zza;

    zzbyz(zzbzb zzbzbVar) {
        Objects.requireNonNull(zzbzbVar);
        this.zza = zzbzbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd();
    }
}