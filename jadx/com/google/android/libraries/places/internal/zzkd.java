package com.google.android.libraries.places.internal;

import androidx.annotation.m1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkd {
    zzkd() {
    }

    @m1
    static final List zza(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzaws zzawsVar = (zzaws) it.next();
            int iZza = zzawsVar.zza();
            int iZzc = zzawsVar.zzc() - zzawsVar.zza();
            com.google.android.libraries.places.api.model.zzfm zzfmVarZzc = com.google.android.libraries.places.api.model.zzfn.zzc();
            zzfmVarZzc.zza(iZza);
            zzfmVarZzc.zzb(iZzc);
            arrayList.add(zzfmVarZzc.zzc());
        }
        return arrayList;
    }
}