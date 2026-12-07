package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import java.lang.Thread;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbuf implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ zzbvi zza;

    zzbuf(zzbvi zzbviVar) {
        Objects.requireNonNull(zzbviVar);
        this.zza = zzbviVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        zzbvi zzbviVar = this.zza;
        Logger logger = zzbvi.zza;
        Level level = Level.SEVERE;
        String strValueOf = String.valueOf(zzbviVar.zzc());
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", v0.a(new StringBuilder(strValueOf.length() + 59), "[", strValueOf, "] Uncaught exception in the SynchronizationContext. Panic!"), th);
        try {
            zzbviVar.zzh(th);
        } catch (Throwable th2) {
            zzbvi zzbviVar2 = this.zza;
            Logger logger2 = zzbvi.zza;
            Level level2 = Level.SEVERE;
            String strValueOf2 = String.valueOf(zzbviVar2.zzc());
            logger2.logp(level2, "io.grpc.internal.ManagedChannelImpl$3", "uncaughtException", v0.a(new StringBuilder(strValueOf2.length() + 37), "[", strValueOf2, "] Uncaught exception while panicking"), th2);
        }
    }
}