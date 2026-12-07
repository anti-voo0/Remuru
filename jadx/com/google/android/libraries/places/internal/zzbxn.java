package com.google.android.libraries.places.internal;

import java.lang.Thread;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbxn implements Thread.UncaughtExceptionHandler {
    zzbxn(zzbyw zzbywVar) {
        Objects.requireNonNull(zzbywVar);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        throw new zzbnj(zzbng.zzb(th).zze("Uncaught exception in the SynchronizationContext. Re-thrown."), null);
    }
}