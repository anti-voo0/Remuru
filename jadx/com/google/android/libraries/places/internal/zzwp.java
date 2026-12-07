package com.google.android.libraries.places.internal;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwp extends zzwn {
    private static final Map zza;
    private final zzuf zzb;

    static {
        EnumMap enumMap = new EnumMap(zzuf.class);
        for (zzuf zzufVar : zzuf.values()) {
            zzwp[] zzwpVarArr = new zzwp[10];
            for (int i10 = 0; i10 < 10; i10++) {
                zzwpVarArr[i10] = new zzwp(i10, zzufVar, zzug.zza());
            }
            enumMap.put(zzufVar, zzwpVarArr);
        }
        zza = Collections.unmodifiableMap(enumMap);
    }

    private zzwp(int i10, zzuf zzufVar, zzug zzugVar) {
        super(zzugVar, i10);
        zzwx.zza(zzufVar, "format char");
        this.zzb = zzufVar;
        if (zzugVar.zze()) {
            zzufVar.zze();
            return;
        }
        int iZzb = zzufVar.zzb();
        iZzb = zzugVar.zzk() ? iZzb & 65503 : iZzb;
        StringBuilder sb2 = new StringBuilder("%");
        zzugVar.zzl(sb2);
        sb2.append((char) iZzb);
    }

    public static zzwp zza(int i10, zzuf zzufVar, zzug zzugVar) {
        if (i10 >= 10 || !zzugVar.zze()) {
            return new zzwp(i10, zzufVar, zzugVar);
        }
        zzwp[] zzwpVarArr = (zzwp[]) zza.get(zzufVar);
        zzwx.zza(zzwpVarArr, "default parameter");
        return zzwpVarArr[i10];
    }

    @Override // com.google.android.libraries.places.internal.zzwn
    protected final void zzb(zzwo zzwoVar, Object obj) {
        zzwoVar.zzc(obj, this.zzb, zzd());
    }
}