package com.google.android.libraries.places.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbxa extends zzbln {
    static final boolean zza = zzbsq.zzj("GRPC_EXPERIMENTAL_ENABLE_NEW_PICK_FIRST", false);
    public static final /* synthetic */ int zzb = 0;

    @Override // com.google.android.libraries.places.internal.zzbla
    public final zzbll zza(zzblc zzblcVar) {
        return zza ? new zzbwt(zzblcVar) : new zzbwz(zzblcVar);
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
        return "pick_first";
    }

    @Override // com.google.android.libraries.places.internal.zzbln
    public final zzbmk zze(Map map) {
        try {
            Boolean boolZzi = zzbtu.zzi(map, "shuffleAddressList");
            return zzbmk.zza(zza ? new zzbwo(boolZzi, null) : new zzbwv(boolZzi, null));
        } catch (RuntimeException e10) {
            return zzbmk.zzb(zzbng.zzi.zzd(e10).zze("Failed parsing configuration for pick_first"));
        }
    }
}