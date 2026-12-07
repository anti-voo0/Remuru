package com.google.android.libraries.places.internal;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzut extends zzuw {
    private final Map zza;
    private final Map zzb;
    private final zzuv zzc;
    private final zzuu zzd;

    /* synthetic */ zzut(zzus zzusVar, byte[] bArr) {
        HashMap map = new HashMap();
        this.zza = map;
        HashMap map2 = new HashMap();
        this.zzb = map2;
        map.putAll(zzusVar.zzd());
        map2.putAll(zzusVar.zze());
        this.zzc = zzusVar.zzf();
        this.zzd = zzusVar.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzuw
    protected final void zza(zztr zztrVar, Object obj, Object obj2) {
        zzuv zzuvVar = (zzuv) this.zza.get(zztrVar);
        if (zzuvVar != null) {
            zzuvVar.zza(zztrVar, obj, obj2);
        } else {
            this.zzc.zza(zztrVar, obj, obj2);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzuw
    protected final void zzb(zztr zztrVar, Iterator it, Object obj) {
        zzuu zzuuVar = (zzuu) this.zzb.get(zztrVar);
        if (zzuuVar != null) {
            zzuuVar.zza(zztrVar, it, obj);
            return;
        }
        zzuu zzuuVar2 = this.zzd;
        if (zzuuVar2 != null && !this.zza.containsKey(zztrVar)) {
            zzuuVar2.zza(zztrVar, it, obj);
        } else {
            while (it.hasNext()) {
                zza(zztrVar, it.next(), obj);
            }
        }
    }
}