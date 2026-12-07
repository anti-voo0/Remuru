package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbln extends zzbla {
    static {
        zzbmk.zza(new zzblm());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("policy", zzd());
        bVarC.d("priority", 5);
        bVarC.g("available", true);
        return bVarC.toString();
    }

    public abstract boolean zzb();

    public abstract int zzc();

    public abstract String zzd();

    public zzbmk zze(Map map) {
        throw null;
    }
}