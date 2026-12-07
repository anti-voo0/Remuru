package com.google.android.libraries.places.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcei extends zzbln {
    @Override // com.google.android.libraries.places.internal.zzbla
    public final zzbll zza(zzblc zzblcVar) {
        return new zzceh(zzblcVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbln
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbln
    public final int zzc() {
        return 5;
    }

    @Override // com.google.android.libraries.places.internal.zzbln
    public final String zzd() {
        return "round_robin";
    }

    @Override // com.google.android.libraries.places.internal.zzbln
    public final zzbmk zze(Map map) {
        return zzbmk.zza("no service config");
    }
}