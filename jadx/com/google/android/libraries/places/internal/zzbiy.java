package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbiy {
    private zzbio zza = zzbio.zza;
    private int zzb;
    private boolean zzc;

    zzbiy() {
    }

    public final zzbiy zza(zzbio zzbioVar) {
        j0.F(zzbioVar, "callOptions cannot be null");
        this.zza = zzbioVar;
        return this;
    }

    public final zzbiy zzb(int i10) {
        this.zzb = i10;
        return this;
    }

    public final zzbiy zzc(boolean z10) {
        this.zzc = z10;
        return this;
    }

    public final zzbiz zzd() {
        return new zzbiz(this.zza, this.zzb, this.zzc);
    }
}