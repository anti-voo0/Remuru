package com.google.android.libraries.places.internal;

import java.io.InputStream;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbox extends zzbpu {
    final /* synthetic */ zzbzt zza;
    final /* synthetic */ zzbpa zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbox(zzbpa zzbpaVar, zzcek zzcekVar, zzbzt zzbztVar) {
        super(zzbpaVar.zza.zzl());
        this.zza = zzbztVar;
        Objects.requireNonNull(zzbpaVar);
        this.zzb = zzbpaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbpu
    public final void zza() {
        int i10 = zzcel.zza;
        zzbpa zzbpaVar = this.zzb;
        zzbpb zzbpbVar = zzbpaVar.zza;
        if (zzbpaVar.zzg() != null) {
            zzbsq.zzg(this.zza);
            return;
        }
        while (true) {
            try {
                InputStream inputStreamZza = this.zza.zza();
                if (inputStreamZza == null) {
                    return;
                }
                try {
                    zzbpaVar.zzf().zzb(zzbpbVar.zzi().zzd(inputStreamZza));
                    inputStreamZza.close();
                } catch (Throwable th) {
                    zzbsq.zzh(inputStreamZza);
                    throw th;
                }
            } catch (Throwable th2) {
                zzbsq.zzg(this.zza);
                this.zzb.zze(zzbng.zzb.zzd(th2).zze("Failed to read message."));
                return;
            }
        }
    }
}