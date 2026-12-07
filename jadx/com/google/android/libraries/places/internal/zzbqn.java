package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqn implements Runnable {
    final /* synthetic */ zzbvt zza;

    zzbqn(zzbqs zzbqsVar, zzbvt zzbvtVar) {
        this.zza = zzbvtVar;
        Objects.requireNonNull(zzbqsVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzc(false);
    }
}