package com.google.android.libraries.places.internal;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzem {
    private static final zzsy zza = zzsy.zzf("com/google/android/libraries/mapsplatform/common/api/configs/AuxLibConfigs");
    private static final Set zzb = new HashSet();

    public static void zza(String str) {
        if (str.length() > 50) {
            ((zzsv) ((zzsv) zza.zzb()).zzn("com/google/android/libraries/mapsplatform/common/api/configs/AuxLibConfigs", "addInternalUsageAttributionId", 25, "AuxLibConfigs.java")).zzp("Internal Usage Attribution Id is too long: %s", str);
            return;
        }
        Set set = zzb;
        if (set.size() >= 10) {
            ((zzsv) ((zzsv) zza.zzb()).zzn("com/google/android/libraries/mapsplatform/common/api/configs/AuxLibConfigs", "addInternalUsageAttributionId", 31, "AuxLibConfigs.java")).zzo("Internal Usage Attribution Ids list is full.");
        } else {
            set.add(str);
        }
    }

    public static Set zzb() {
        return zzb;
    }
}