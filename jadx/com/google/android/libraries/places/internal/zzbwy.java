package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwy extends zzblj {
    final /* synthetic */ zzbwz zza;
    private final AtomicBoolean zzb;

    /* synthetic */ zzbwy(zzbwz zzbwzVar, byte[] bArr) {
        Objects.requireNonNull(zzbwzVar);
        this.zza = zzbwzVar;
        this.zzb = new AtomicBoolean(false);
    }

    @Override // com.google.android.libraries.places.internal.zzblj
    public final zzble zza(zzblf zzblfVar) {
        if (this.zzb.compareAndSet(false, true)) {
            final zzbwz zzbwzVar = this.zza;
            zzbno zzbnoVarZzd = zzbwzVar.zzf().zzd();
            zzbnoVarZzd.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbwx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzbwzVar.zzd();
                }
            });
            zzbnoVarZzd.zza();
        }
        return zzble.zzd();
    }
}