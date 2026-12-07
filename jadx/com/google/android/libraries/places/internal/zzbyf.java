package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbyf {
    private final AtomicLong zza = new AtomicLong();

    zzbyf() {
    }

    @e
    final long zza(long j10) {
        return this.zza.addAndGet(j10);
    }
}