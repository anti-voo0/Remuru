package com.google.android.libraries.places.internal;

import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyg {
    final Object zza;
    Future zzb;
    boolean zzc;

    zzbyg(Object obj) {
        this.zza = obj;
    }

    final void zza(Future future) {
        boolean z10;
        synchronized (this.zza) {
            try {
                z10 = this.zzc;
                if (!z10) {
                    this.zzb = future;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            future.cancel(false);
        }
    }

    @tb.a
    final Future zzb() {
        this.zzc = true;
        return this.zzb;
    }
}