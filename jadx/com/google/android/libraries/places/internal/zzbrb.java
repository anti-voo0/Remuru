package com.google.android.libraries.places.internal;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbrb implements Runnable {
    final /* synthetic */ InputStream zza;
    final /* synthetic */ zzbrk zzb;

    zzbrb(zzbrk zzbrkVar, InputStream inputStream) {
        this.zza = inputStream;
        Objects.requireNonNull(zzbrkVar);
        this.zzb = zzbrkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzq().zzt(this.zza);
    }
}