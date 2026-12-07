package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbjx extends zzbls {
    protected zzbjx() {
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zza());
        return bVarC.toString();
    }

    protected abstract zzbls zza();

    public final zzbls zzb(zzbiu... zzbiuVarArr) {
        ((zzbvn) zza()).zza(Arrays.asList(zzbiuVarArr));
        return this;
    }

    public final zzbls zzc(String str) {
        ((zzbvn) zza()).zzb(str);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbls
    public final zzblq zzd() {
        return zza().zzd();
    }
}