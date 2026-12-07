package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbeg {
    zzbeg() {
    }

    public static final List zza(Object obj, long j10) {
        zzbdw zzbdwVar = (zzbdw) zzbgb.zzn(obj, j10);
        if (zzbdwVar.zza()) {
            return zzbdwVar;
        }
        int size = zzbdwVar.size();
        zzbdw zzbdwVarZzg = zzbdwVar.zzg(size == 0 ? 10 : size + size);
        zzbgb.zzo(obj, j10, zzbdwVarZzg);
        return zzbdwVarZzg;
    }
}