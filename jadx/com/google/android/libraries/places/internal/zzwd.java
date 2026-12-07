package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzwd implements Comparator {
    zzwd() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzwj zzwjVarZza = zzwj.zza(obj);
        zzwj zzwjVarZza2 = zzwj.zza(obj2);
        if (zzwjVarZza != zzwjVarZza2) {
            return zzwjVarZza.compareTo(zzwjVarZza2);
        }
        int iOrdinal = zzwjVarZza.ordinal();
        if (iOrdinal == 0) {
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        if (iOrdinal == 1) {
            return ((String) obj).compareTo((String) obj2);
        }
        if (iOrdinal == 2) {
            return ((Long) obj).compareTo((Long) obj2);
        }
        if (iOrdinal == 3) {
            return ((Double) obj).compareTo((Double) obj2);
        }
        throw null;
    }
}