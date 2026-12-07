package com.google.android.libraries.places.internal;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzvg {
    private static final zzvg zza = new zzva();

    /* synthetic */ zzvg(byte[] bArr) {
    }

    public static zzvg zzh(zzup zzupVar, zzup zzupVar2) {
        int iZza = zzupVar2.zza();
        if (iZza == 0) {
            return zza;
        }
        byte[] bArr = null;
        return iZza <= 28 ? new zzve(zzupVar, zzupVar2, bArr) : new zzvf(zzupVar, zzupVar2, bArr);
    }

    public abstract void zza(zzuw zzuwVar, Object obj);

    public abstract int zzb();

    public abstract Set zzc();
}