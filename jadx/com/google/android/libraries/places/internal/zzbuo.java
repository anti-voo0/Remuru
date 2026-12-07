package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuo implements Runnable {
    final /* synthetic */ zzbvi zza;

    /* synthetic */ zzbuo(zzbvi zzbviVar, byte[] bArr) {
        Objects.requireNonNull(zzbviVar);
        this.zza = zzbviVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbvi zzbviVar = this.zza;
        if (zzbviVar.zzE() == null) {
            return;
        }
        zzbviVar.zzk();
    }
}