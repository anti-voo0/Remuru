package com.google.android.libraries.places.internal;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbzf extends zzbze {
    private final AtomicIntegerFieldUpdater zza;

    /* synthetic */ zzbzf(AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, byte[] bArr) {
        super(null);
        this.zza = atomicIntegerFieldUpdater;
    }

    @Override // com.google.android.libraries.places.internal.zzbze
    public final boolean zza(zzbzh zzbzhVar, int i10, int i11) {
        return this.zza.compareAndSet(zzbzhVar, 0, -1);
    }

    @Override // com.google.android.libraries.places.internal.zzbze
    public final void zzb(zzbzh zzbzhVar, int i10) {
        this.zza.set(zzbzhVar, 0);
    }
}