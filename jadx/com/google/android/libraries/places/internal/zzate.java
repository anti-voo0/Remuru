package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.a2;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzate implements Executor {
    private volatile Executor zza;

    public zzate(Executor executor) {
        this.zza = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.execute(runnable);
    }

    public final void zza() {
        this.zza = a2.c();
    }
}