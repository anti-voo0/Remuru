package com.google.android.libraries.places.internal;

import java.util.LinkedHashMap;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzatd {
    final /* synthetic */ zzatg zza;
    private final Object zzb;
    private final LinkedHashMap zzc;
    private int zzd;

    /* synthetic */ zzatd(zzatg zzatgVar, Object obj, byte[] bArr) {
        Objects.requireNonNull(zzatgVar);
        this.zza = zzatgVar;
        this.zzc = new LinkedHashMap();
        this.zzb = obj;
    }

    final boolean zza() {
        return this.zzc.isEmpty() && this.zzd == this.zza.zzr().zzd();
    }

    final boolean zzb() {
        return this.zzc.isEmpty() && this.zzd == this.zza.zzr().zzf() + 1;
    }

    final /* synthetic */ Object zzc() {
        return this.zzb;
    }

    final /* synthetic */ LinkedHashMap zzd() {
        return this.zzc;
    }

    final /* synthetic */ int zze() {
        return this.zzd;
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzd = i10;
    }
}