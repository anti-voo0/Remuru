package com.google.android.libraries.places.internal;

import java.util.Objects;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwk implements zzblk {
    final /* synthetic */ zzbwt zza;
    private zzbws zzb;

    /* synthetic */ zzbwk(zzbwt zzbwtVar, byte[] bArr) {
        Objects.requireNonNull(zzbwtVar);
        this.zza = zzbwtVar;
    }

    @Override // com.google.android.libraries.places.internal.zzblk
    public final void zza(zzbjk zzbjkVar) {
        zzbwt zzbwtVar = this.zza;
        if (zzbwtVar.zzm()) {
            zzbwt.zzf.logp(Level.WARNING, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Ignoring health status {0} for subchannel {1} as this is not under a petiole policy", new Object[]{zzbjkVar, this.zzb.zzf()});
            return;
        }
        zzbwt.zzf.logp(Level.FINE, "io.grpc.internal.PickFirstLeafLoadBalancer$HealthListener", "onSubchannelState", "Received health status {0} for subchannel {1}", new Object[]{zzbjkVar, this.zzb.zzf()});
        this.zzb.zzi(zzbjkVar);
        if (zzbwtVar.zzk().zza()) {
            if (this.zzb == zzbwtVar.zzj().get(zzbwtVar.zzk().zzd())) {
                zzbwtVar.zzg(this.zzb);
            }
        }
    }

    final /* synthetic */ void zzb(zzbws zzbwsVar) {
        this.zzb = zzbwsVar;
    }
}