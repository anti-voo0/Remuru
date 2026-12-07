package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcaq implements Runnable {
    final /* synthetic */ zzboe zza;

    zzcaq(zzcar zzcarVar, zzboe zzboeVar) {
        this.zza = zzboeVar;
        Objects.requireNonNull(zzcarVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza();
    }
}