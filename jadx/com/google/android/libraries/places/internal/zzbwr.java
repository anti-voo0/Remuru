package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwr extends zzblj {
    final /* synthetic */ zzbwt zza;
    private final zzbwt zzb;
    private final AtomicBoolean zzc;

    zzbwr(zzbwt zzbwtVar, zzbwt zzbwtVar2) {
        Objects.requireNonNull(zzbwtVar);
        this.zza = zzbwtVar;
        this.zzc = new AtomicBoolean(false);
        j0.F(zzbwtVar2, "pickFirstLeafLoadBalancer");
        this.zzb = zzbwtVar2;
    }

    @Override // com.google.android.libraries.places.internal.zzblj
    public final zzble zza(zzblf zzblfVar) {
        if (this.zzc.compareAndSet(false, true)) {
            zzbwt zzbwtVar = this.zza;
            final zzbwt zzbwtVar2 = this.zzb;
            zzbno zzbnoVarZzd = zzbwtVar.zzi().zzd();
            Objects.requireNonNull(zzbwtVar2);
            zzbnoVarZzd.zzb(new Runnable() { // from class: com.google.android.libraries.places.internal.zzbwq
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzbwtVar2.zzd();
                }
            });
            zzbnoVarZzd.zza();
        }
        return zzble.zzd();
    }
}