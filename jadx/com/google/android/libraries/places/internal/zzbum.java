package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
final class zzbum implements Executor {
    private final zzbwf zza;
    private Executor zzb;

    zzbum(zzbwf zzbwfVar) {
        j0.F(zzbwfVar, "executorPool");
        this.zza = zzbwfVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        zza().execute(runnable);
    }

    final synchronized Executor zza() {
        try {
            if (this.zzb == null) {
                Executor executor = (Executor) this.zza.zza();
                j0.V(executor, "%s.getObject()", this.zzb);
                this.zzb = executor;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzb;
    }

    final synchronized void zzb() {
        Executor executor = this.zzb;
        if (executor != null) {
            this.zza.zzb(executor);
            this.zzb = null;
        }
    }
}