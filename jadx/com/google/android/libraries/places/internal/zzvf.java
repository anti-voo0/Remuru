package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvf extends zzvg {
    private final Map zza;

    /* synthetic */ zzvf(zzup zzupVar, zzup zzupVar2, byte[] bArr) {
        super(null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        zzd(linkedHashMap, zzupVar);
        zzd(linkedHashMap, zzupVar2);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((zztr) entry.getKey()).zzf()) {
                entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
            }
        }
        this.zza = Collections.unmodifiableMap(linkedHashMap);
    }

    private static void zzd(Map map, zzup zzupVar) {
        for (int i10 = 0; i10 < zzupVar.zza(); i10++) {
            zztr zztrVarZzb = zzupVar.zzb(i10);
            Object obj = map.get(zztrVarZzb);
            if (zztrVarZzb.zzf()) {
                List arrayList = (List) obj;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(zztrVarZzb, arrayList);
                }
                arrayList.add(zztrVarZzb.zze(zzupVar.zzc(i10)));
            } else {
                map.put(zztrVarZzb, zztrVarZzb.zze(zzupVar.zzc(i10)));
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvg
    public final void zza(zzuw zzuwVar, Object obj) {
        for (Map.Entry entry : this.zza.entrySet()) {
            zztr zztrVar = (zztr) entry.getKey();
            Object value = entry.getValue();
            if (zztrVar.zzf()) {
                zzuwVar.zzb(zztrVar, ((List) value).iterator(), obj);
            } else {
                zzuwVar.zza(zztrVar, value, obj);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzvg
    public final int zzb() {
        return this.zza.size();
    }

    @Override // com.google.android.libraries.places.internal.zzvg
    public final Set zzc() {
        return this.zza.keySet();
    }
}