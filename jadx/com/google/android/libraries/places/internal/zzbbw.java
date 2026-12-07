package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbbw implements zzbfb {
    static {
        int i10 = zzbcx.zzb;
        int i11 = zzbby.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbfb
    public final /* bridge */ /* synthetic */ Object zza(zzbck zzbckVar, zzbcx zzbcxVar) throws zzbdz {
        zzbft zzbftVar;
        zzbet zzbetVar = (zzbet) zzb(zzbckVar, zzbcxVar);
        if (zzbetVar == null || zzbetVar.zzbK()) {
            return zzbetVar;
        }
        if (zzbetVar instanceof zzbbu) {
            zzbftVar = new zzbft((zzbbu) zzbetVar);
        } else {
            if (zzbetVar instanceof zzbbv) {
                throw null;
            }
            zzbftVar = new zzbft(zzbetVar);
        }
        throw zzbftVar.zza();
    }
}