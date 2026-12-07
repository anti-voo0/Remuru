package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.e1;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzji implements e1 {
    final /* synthetic */ zzjl zza;

    zzji(zzjl zzjlVar) {
        Objects.requireNonNull(zzjlVar);
        this.zza = zzjlVar;
    }

    @Override // com.google.common.util.concurrent.e1
    public final void onFailure(Throwable th) {
        zzjl zzjlVar = this.zza;
        zzjlVar.zzd = null;
        zzjlVar.zze = null;
        zzjlVar.zzf = null;
    }

    @Override // com.google.common.util.concurrent.e1
    public final /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        zzbgw zzbgwVar = (zzbgw) obj;
        long jZzc = ((long) zzbgwVar.zzc()) & 4294967295L;
        final zzjl zzjlVar = this.zza;
        zzjlVar.zzd = Long.valueOf(jZzc);
        zzjlVar.zze = zzbgwVar.zze();
        Long l10 = zzjlVar.zzd;
        if (l10 != null) {
            zzjlVar.zzf = zzjlVar.zzc(l10.longValue());
        }
        if (zzjlVar.zze != null) {
            long jZzc2 = (r6.zzc() - 3600) - Instant.now().getEpochSecond();
            if (jZzc2 <= 0) {
                return;
            }
            zzjlVar.zzb.schedule(new Callable() { // from class: com.google.android.libraries.places.internal.zzjj
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzjlVar.zzb();
                }
            }, jZzc2, TimeUnit.SECONDS);
        }
    }
}