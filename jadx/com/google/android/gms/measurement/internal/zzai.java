package com.google.android.gms.measurement.internal;

import com.google.android.gms.measurement.internal.zzjc;
import java.util.EnumMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzai {
    private final EnumMap<zzjc.zza, zzal> zza;

    zzai() {
        this.zza = new EnumMap<>(zzjc.zza.class);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("1");
        for (zzjc.zza zzaVar : zzjc.zza.values()) {
            zzal zzalVar = this.zza.get(zzaVar);
            if (zzalVar == null) {
                zzalVar = zzal.UNSET;
            }
            sb2.append(zzalVar.zzl);
        }
        return sb2.toString();
    }

    public final zzal zza(zzjc.zza zzaVar) {
        zzal zzalVar = this.zza.get(zzaVar);
        return zzalVar == null ? zzal.UNSET : zzalVar;
    }

    private zzai(EnumMap<zzjc.zza, zzal> enumMap) {
        EnumMap<zzjc.zza, zzal> enumMap2 = new EnumMap<>(zzjc.zza.class);
        this.zza = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public static zzai zza(String str) {
        EnumMap enumMap = new EnumMap(zzjc.zza.class);
        if (str.length() >= zzjc.zza.values().length) {
            int i10 = 0;
            if (str.charAt(0) == '1') {
                zzjc.zza[] zzaVarArrValues = zzjc.zza.values();
                int length = zzaVarArrValues.length;
                int i11 = 1;
                while (i10 < length) {
                    enumMap.put(zzaVarArrValues[i10], zzal.zza(str.charAt(i11)));
                    i10++;
                    i11++;
                }
                return new zzai(enumMap);
            }
        }
        return new zzai();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(zzjc.zza zzaVar, int i10) {
        zzal zzalVar = zzal.UNSET;
        if (i10 == -30) {
            zzalVar = zzal.TCF;
        } else if (i10 == -20) {
            zzalVar = zzal.API;
        } else if (i10 == -10) {
            zzalVar = zzal.MANIFEST;
        } else if (i10 != 0) {
            if (i10 == 30) {
                zzalVar = zzal.INITIALIZATION;
            }
        }
        this.zza.put(zzaVar, zzalVar);
    }

    public final void zza(zzjc.zza zzaVar, zzal zzalVar) {
        this.zza.put(zzaVar, zzalVar);
    }
}