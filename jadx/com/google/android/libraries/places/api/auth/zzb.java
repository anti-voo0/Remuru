package com.google.android.libraries.places.api.auth;

import androidx.annotation.q0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class zzb {
    public static final zzb zza;

    static {
        zzc zzcVar = new zzc();
        zzcVar.zza(false);
        zza = zzcVar.zzd();
    }

    public static zza zzd() {
        return new zzc();
    }

    public abstract boolean zza();

    @q0
    public abstract String zzb();

    @q0
    public abstract String zzc();
}