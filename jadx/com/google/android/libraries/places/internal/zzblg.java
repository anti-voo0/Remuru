package com.google.android.libraries.places.internal;

import java.util.List;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzblg {
    private List zza;
    private zzbik zzb = zzbik.zza;

    @h
    private Object zzc;

    zzblg() {
    }

    public final zzblg zza(List list) {
        this.zza = list;
        return this;
    }

    public final zzblg zzb(zzbik zzbikVar) {
        this.zzb = zzbikVar;
        return this;
    }

    public final zzblg zzc(@h Object obj) {
        this.zzc = obj;
        return this;
    }

    public final zzblh zzd() {
        return new zzblh(this.zza, this.zzb, this.zzc, null);
    }
}