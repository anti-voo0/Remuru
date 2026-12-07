package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzny {
    private Task zza;

    /* synthetic */ zzny(byte[] bArr) {
    }

    public abstract CancellationTokenSource zza();

    @q0
    public final Task zzc() {
        return this.zza;
    }

    public final void zzd(Task task) {
        this.zza = task;
    }
}