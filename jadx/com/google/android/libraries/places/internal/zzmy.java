package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.e1;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzmy implements e1 {
    final /* synthetic */ zzany zza;
    final /* synthetic */ zzna zzb;

    zzmy(zzna zznaVar, zzany zzanyVar) {
        this.zza = zzanyVar;
        Objects.requireNonNull(zznaVar);
        this.zzb = zznaVar;
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable th) {
        this.zzb.zzc(this.zza);
    }

    @Override // com.google.common.util.concurrent.e1
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String str = (String) obj;
        if (!str.isEmpty()) {
            zzany zzanyVar = this.zza;
            zzbhg zzbhgVarZzc = zzbhh.zzc();
            zzbhgVarZzc.zza(str);
            zzanyVar.zzk(zzbhgVarZzc);
        }
        this.zzb.zzc(this.zza);
    }
}