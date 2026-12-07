package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbog implements zzbtx {
    private final AtomicLong zza = new AtomicLong();

    zzbog() {
    }

    @Override // com.google.android.libraries.places.internal.zzbtx
    public final void zza(long j10) {
        this.zza.getAndAdd(1L);
    }
}