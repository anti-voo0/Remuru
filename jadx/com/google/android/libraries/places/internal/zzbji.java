package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbji {
    private static zzbji zza;
    private final List zzb = Collections.EMPTY_LIST;
    private int zzc = 0;

    zzbji() {
    }

    public static synchronized zzbji zza() {
        try {
            if (zza == null) {
                zza = new zzbji();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }

    public final synchronized List zzb() {
        this.zzc++;
        return this.zzb;
    }

    public final synchronized boolean zzc() {
        return false;
    }
}