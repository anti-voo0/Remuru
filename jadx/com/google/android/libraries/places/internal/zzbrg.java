package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbrg implements Runnable {
    final /* synthetic */ zzbrj zza;

    zzbrg(zzbrj zzbrjVar) {
        Objects.requireNonNull(zzbrjVar);
        this.zza = zzbrjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzf().zzd();
    }
}