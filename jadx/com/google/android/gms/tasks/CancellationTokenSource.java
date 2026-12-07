package com.google.android.gms.tasks;

import androidx.annotation.o0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public class CancellationTokenSource {
    private final zzb zza = new zzb();

    public void cancel() {
        this.zza.zza();
    }

    @o0
    public CancellationToken getToken() {
        return this.zza;
    }
}