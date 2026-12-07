package com.google.android.libraries.places.internal;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbqu implements Runnable {
    final /* synthetic */ zzbrk zza;

    zzbqu(zzbrk zzbrkVar) {
        Objects.requireNonNull(zzbrkVar);
        this.zza = zzbrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzq().zzr();
    }
}