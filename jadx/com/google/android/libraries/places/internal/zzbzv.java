package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface zzbzv {
    public static final zzbzv zza;

    static {
        zzbzv zzbpqVar;
        try {
            Class.forName("java.time.Instant");
            zzbpqVar = new zzbsx();
        } catch (ClassNotFoundException unused) {
            zzbpqVar = new zzbpq();
        }
        zza = zzbpqVar;
    }

    long zza();
}