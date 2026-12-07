package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.e1;
import com.google.common.util.concurrent.m2;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzia implements e1 {
    final /* synthetic */ m2 zza;

    zzia(zziw zziwVar, m2 m2Var) {
        this.zza = m2Var;
        Objects.requireNonNull(zziwVar);
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable th) {
        com.google.android.libraries.places.api.auth.zza zzaVarZzd = com.google.android.libraries.places.api.auth.zzb.zzd();
        zzaVarZzd.zza(true);
        zzaVarZzd.zzb("eyJlcnJvciI6IlVOS05PV05fRVJST1IifQ==");
        zzaVarZzd.zzc(th.getMessage());
        this.zza.set(zzaVarZzd.zzd());
    }

    @Override // com.google.common.util.concurrent.e1
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        com.google.android.libraries.places.api.auth.zza zzaVarZzd = com.google.android.libraries.places.api.auth.zzb.zzd();
        zzaVarZzd.zza(true);
        zzaVarZzd.zzb((String) obj);
        zzaVarZzd.zzc(null);
        this.zza.set(zzaVarZzd.zzd());
    }
}