package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcw {
    private final Object zza;
    private final int zzb;

    zzbcw(Object obj, int i10) {
        this.zza = obj;
        this.zzb = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbcw)) {
            return false;
        }
        zzbcw zzbcwVar = (zzbcw) obj;
        return this.zza == zzbcwVar.zza && this.zzb == zzbcwVar.zzb;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.zza) * 65535) + this.zzb;
    }
}