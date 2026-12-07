package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbb implements Runnable {
    final /* synthetic */ zzcbe zza;

    zzcbb(zzcbe zzcbeVar) {
        Objects.requireNonNull(zzcbeVar);
        this.zza = zzcbeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcbe zzcbeVar = this.zza;
        zzcbeVar.zzI().execute(zzcbeVar.zzL());
        synchronized (zzcbeVar.zzG()) {
            zzcbeVar.zzW(Integer.MAX_VALUE);
            zzcbeVar.zzr();
        }
    }
}