package com.google.android.gms.internal.stats;

import androidx.annotation.q0;
import java.io.Closeable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-stats@@17.0.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzb implements Closeable, AutoCloseable {
    private static final zzb zza = new zzb(false, null);

    private zzb(boolean z10, @q0 zzd zzdVar) {
    }

    public static zzb zza(boolean z10, @q0 zzc zzcVar) {
        return zza;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}