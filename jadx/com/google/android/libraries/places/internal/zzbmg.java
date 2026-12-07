package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.util.HashSet;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbmg {
    private static zzbmg zza;

    @e
    zzbmg() {
        new HashSet();
    }

    public static synchronized zzbmg zza() {
        try {
            if (zza == null) {
                zza = new zzbmg();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zza;
    }
}