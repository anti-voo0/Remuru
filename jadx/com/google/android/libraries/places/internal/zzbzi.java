package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbzi {
    private final String zza;
    private final Map zzb;

    public zzbzi(String str, Map map) {
        j0.F(str, "policyName");
        this.zza = str;
        j0.F(map, "rawConfigValue");
        this.zzb = map;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzbzi) {
            zzbzi zzbziVar = (zzbzi) obj;
            if (this.zza.equals(zzbziVar.zza) && this.zzb.equals(zzbziVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, this.zzb});
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("policyName", this.zza);
        bVarC.f("rawConfigValue", this.zzb);
        return bVarC.toString();
    }

    public final String zza() {
        return this.zza;
    }

    public final Map zzb() {
        return this.zzb;
    }
}