package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzcdz extends zzblc {
    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("delegate", zzf());
        return bVarC.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final zzbli zza(zzbkz zzbkzVar) {
        return zzf().zza(zzbkzVar);
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public void zzb(zzbjj zzbjjVar, zzblj zzbljVar) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final void zzc() {
        zzf().zzc();
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final zzbno zzd() {
        return zzf().zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzblc
    public final ScheduledExecutorService zze() {
        return zzf().zze();
    }

    protected abstract zzblc zzf();
}