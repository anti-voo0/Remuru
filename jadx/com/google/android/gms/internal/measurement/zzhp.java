package com.google.android.gms.internal.measurement;

import androidx.annotation.b0;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzhp {

    @q0
    @b0("GservicesDelegateSupplier.class")
    private static zzhs zza;

    public static synchronized zzhs zza() {
        try {
            if (zza == null) {
                zza(new zzhr());
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    private static synchronized void zza(zzhs zzhsVar) {
        if (zza == null) {
            zza = zzhsVar;
        } else {
            throw new IllegalStateException("init() already called");
        }
    }
}