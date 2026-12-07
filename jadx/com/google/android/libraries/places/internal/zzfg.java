package com.google.android.libraries.places.internal;

import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzfg {
    private final String zza;

    private zzfg(String str) {
        this.zza = str;
    }

    public static zzfg zza(String str) {
        str.getClass();
        return new zzfg(str);
    }

    public static zzfg zzb(zzfg zzfgVar, zzfg zzfgVar2) {
        return new zzfg(String.valueOf(zzfgVar.zza).concat(String.valueOf(zzfgVar2.zza)));
    }

    public final boolean equals(@q0 Object obj) {
        if (obj instanceof zzfg) {
            return this.zza.equals(((zzfg) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final String toString() {
        return this.zza;
    }
}