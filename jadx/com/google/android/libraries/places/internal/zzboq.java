package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.net.SocketAddress;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzboq implements zzbph {
    private final zzbph zza;

    zzboq(zzbph zzbphVar, zzbil zzbilVar, Executor executor) {
        j0.F(zzbphVar, "delegate");
        this.zza = zzbphVar;
        j0.F(executor, "appExecutor");
    }

    @Override // com.google.android.libraries.places.internal.zzbph, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzbph
    public final zzbpr zza(SocketAddress socketAddress, zzbpg zzbpgVar, zzbir zzbirVar) {
        return new zzbop(this, this.zza.zza(socketAddress, zzbpgVar, zzbirVar), zzbpgVar.zza());
    }

    @Override // com.google.android.libraries.places.internal.zzbph
    public final ScheduledExecutorService zzb() {
        return this.zza.zzb();
    }
}