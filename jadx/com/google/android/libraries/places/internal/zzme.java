package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzme implements zzbia {
    @Override // com.google.android.libraries.places.internal.zzceo
    public final Object zzb() {
        zzcas zzcasVarZze = zzcas.zze("gmpsdksbackend-pa.googleapis.com", 443);
        zzcasVarZze.zzf();
        String property = System.getProperty("http.agent");
        if (property == null) {
            property = "";
        }
        zzcasVarZze.zzc(property);
        return zzcasVarZze.zzd();
    }
}