package com.google.android.libraries.places.internal;

import com.google.common.math.h;
import java.time.Instant;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbsx implements zzbzv {
    zzbsx() {
    }

    @Override // com.google.android.libraries.places.internal.zzbzv
    public final long zza() {
        return h.x(TimeUnit.SECONDS.toNanos(Instant.now().getEpochSecond()), r0.getNano());
    }
}