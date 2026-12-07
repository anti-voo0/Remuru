package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbin {
    private final String zza;

    private zzbin(String str, Object obj) {
        this.zza = str;
    }

    public static zzbin zza(String str) {
        j0.F(str, "debugString");
        return new zzbin(str, null);
    }

    public final String toString() {
        return this.zza;
    }
}