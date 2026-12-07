package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbdf implements zzber {
    private static final zzbdf zza = new zzbdf();

    private zzbdf() {
    }

    public static zzbdf zza() {
        return zza;
    }

    @Override // com.google.android.libraries.places.internal.zzber
    public final boolean zzb(Class cls) {
        return zzbdm.class.isAssignableFrom(cls);
    }

    @Override // com.google.android.libraries.places.internal.zzber
    public final zzbeq zzc(Class cls) {
        if (!zzbdm.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (zzbeq) zzbdm.zzbw(cls.asSubclass(zzbdm.class)).zzb(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }
}