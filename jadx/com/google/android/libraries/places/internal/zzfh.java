package com.google.android.libraries.places.internal;

import android.os.SystemClock;
import java.time.Duration;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfh {
    static {
        new zzfh();
    }

    private zzfh() {
        SystemClock.elapsedRealtime();
        Duration.ofMillis(SystemClock.uptimeMillis()).toMillis();
    }

    public static zzfh zza() {
        return new zzfh();
    }
}