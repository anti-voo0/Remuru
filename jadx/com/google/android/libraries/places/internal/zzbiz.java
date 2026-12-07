package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbiz {
    private final zzbio zza;
    private final int zzb;
    private final boolean zzc;

    zzbiz(zzbio zzbioVar, int i10, boolean z10) {
        j0.F(zzbioVar, "callOptions");
        this.zza = zzbioVar;
        this.zzb = i10;
        this.zzc = z10;
    }

    public static zzbiy zza() {
        return new zzbiy();
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("callOptions", this.zza);
        bVarC.d("previousAttempts", this.zzb);
        bVarC.g("isTransparentRetry", this.zzc);
        return bVarC.toString();
    }
}