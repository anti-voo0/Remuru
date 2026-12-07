package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbib implements zzbia {
    private final Object zza;

    private zzbib(Object obj) {
        this.zza = obj;
    }

    public static zzbia zza(Object obj) {
        if (obj != null) {
            return new zzbib(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final Object zzb() {
        return this.zza;
    }
}