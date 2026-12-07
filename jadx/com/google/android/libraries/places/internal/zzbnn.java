package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbnn {
    private final zzbnm zza;
    private final ScheduledFuture zzb;

    /* synthetic */ zzbnn(zzbnm zzbnmVar, ScheduledFuture scheduledFuture, byte[] bArr) {
        j0.F(zzbnmVar, "runnable");
        this.zza = zzbnmVar;
        j0.F(scheduledFuture, "future");
        this.zzb = scheduledFuture;
    }

    public final void zza() {
        this.zza.zzb = true;
        this.zzb.cancel(false);
    }

    public final boolean zzb() {
        zzbnm zzbnmVar = this.zza;
        return (zzbnmVar.zzc || zzbnmVar.zzb) ? false : true;
    }
}