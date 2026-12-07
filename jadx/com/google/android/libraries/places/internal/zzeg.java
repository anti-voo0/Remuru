package com.google.android.libraries.places.internal;

import android.os.SystemClock;
import java.time.Instant;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeg implements zzed {
    @Override // com.google.android.libraries.places.internal.zzed
    public final Instant zza() {
        return Instant.now();
    }

    @Override // com.google.android.libraries.places.internal.zzed
    public final long zzb() {
        return SystemClock.elapsedRealtime();
    }
}