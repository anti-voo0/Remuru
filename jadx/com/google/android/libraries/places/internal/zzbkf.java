package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkf {
    private String zza;
    private zzbkg zzb;
    private Long zzc;
    private zzbkv zzd;

    public final zzbkf zza(String str) {
        this.zza = str;
        return this;
    }

    public final zzbkf zzb(long j10) {
        this.zzc = Long.valueOf(j10);
        return this;
    }

    public final zzbkf zzc(zzbkg zzbkgVar) {
        this.zzb = zzbkgVar;
        return this;
    }

    public final zzbkf zzd(zzbkv zzbkvVar) {
        this.zzd = zzbkvVar;
        return this;
    }

    public final zzbkh zze() {
        j0.F(this.zza, "description");
        j0.F(this.zzb, "severity");
        j0.F(this.zzc, "timestampNanos");
        return new zzbkh(this.zza, this.zzb, this.zzc.longValue(), null, this.zzd, null);
    }
}