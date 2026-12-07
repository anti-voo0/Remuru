package com.google.android.libraries.places.internal;

import java.util.IdentityHashMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbii {
    private zzbik zza;
    private IdentityHashMap zzb;

    /* synthetic */ zzbii(zzbik zzbikVar, byte[] bArr) {
        this.zza = zzbikVar;
    }

    private final IdentityHashMap zzd(int i10) {
        if (this.zzb == null) {
            IdentityHashMap identityHashMap = new IdentityHashMap(this.zza.zzd().size() + i10);
            this.zzb = identityHashMap;
            identityHashMap.putAll(this.zza.zzd());
            this.zza = null;
        }
        return this.zzb;
    }

    public final zzbii zza(zzbij zzbijVar, Object obj) {
        zzd(1).put(zzbijVar, obj);
        return this;
    }

    public final zzbii zzb(zzbij zzbijVar) {
        zzbik zzbikVar = this.zza;
        if (zzbikVar == null) {
            this.zzb.remove(zzbijVar);
            return this;
        }
        if (zzbikVar.zzd().containsKey(zzbijVar)) {
            zzd(0).remove(zzbijVar);
        }
        return this;
    }

    public final zzbik zzc() {
        if (this.zzb != null) {
            this.zza = new zzbik(this.zzb, null);
            this.zzb = null;
        }
        return this.zza;
    }
}