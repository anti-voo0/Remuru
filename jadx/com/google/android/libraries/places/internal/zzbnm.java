package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbnm implements Runnable {
    final Runnable zza;
    boolean zzb;
    boolean zzc;

    zzbnm(Runnable runnable) {
        j0.F(runnable, "task");
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzb) {
            return;
        }
        this.zzc = true;
        this.zza.run();
    }
}