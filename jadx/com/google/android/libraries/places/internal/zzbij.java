package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzbij {
    private final String zza;

    private zzbij(String str) {
        this.zza = str;
    }

    public static zzbij zza(String str) {
        return new zzbij(str);
    }

    public final String toString() {
        return this.zza;
    }
}