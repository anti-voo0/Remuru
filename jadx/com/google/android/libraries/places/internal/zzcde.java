package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcde {
    private final zzcdc zza;
    private final zzcbz zzb;

    /* synthetic */ zzcde(zzcdd zzcddVar, byte[] bArr) {
        this.zza = zzcddVar.zzd();
        this.zzb = zzcddVar.zze().zzb();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        return v0.a(new StringBuilder(strValueOf.length() + 13), "Request{url=", strValueOf, "}");
    }

    public final zzcdc zza() {
        return this.zza;
    }

    public final zzcbz zzb() {
        return this.zzb;
    }
}