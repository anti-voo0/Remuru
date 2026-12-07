package com.google.android.libraries.places.internal;

import com.google.common.base.d0;
import com.google.common.base.j0;
import java.util.Arrays;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbpg {
    private String zza = "unknown-authority";
    private zzbik zzb = zzbik.zza;

    @h
    private String zzc;

    @h
    private zzbke zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzbpg)) {
            return false;
        }
        zzbpg zzbpgVar = (zzbpg) obj;
        return this.zza.equals(zzbpgVar.zza) && this.zzb.equals(zzbpgVar.zzb) && d0.a(this.zzc, zzbpgVar.zzc) && d0.a(this.zzd, zzbpgVar.zzd);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb, this.zzc, this.zzd});
    }

    public final String zza() {
        return this.zza;
    }

    public final zzbpg zzb(String str) {
        j0.F(str, "authority");
        this.zza = str;
        return this;
    }

    public final zzbik zzc() {
        return this.zzb;
    }

    public final zzbpg zzd(zzbik zzbikVar) {
        j0.F(zzbikVar, "eagAttributes");
        this.zzb = zzbikVar;
        return this;
    }

    @h
    public final String zze() {
        return this.zzc;
    }

    public final zzbpg zzf(@h String str) {
        this.zzc = str;
        return this;
    }

    @h
    public final zzbke zzg() {
        return this.zzd;
    }

    public final zzbpg zzh(@h zzbke zzbkeVar) {
        this.zzd = zzbkeVar;
        return this;
    }
}