package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.base.j0;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbus extends zzbmm {
    final zzbuq zza;
    final zzbmq zzb;
    final /* synthetic */ zzbvi zzc;

    zzbus(zzbvi zzbviVar, zzbuq zzbuqVar, zzbmq zzbmqVar) {
        Objects.requireNonNull(zzbviVar);
        this.zzc = zzbviVar;
        j0.F(zzbuqVar, "helperImpl");
        this.zza = zzbuqVar;
        j0.F(zzbmqVar, "resolver");
        this.zzb = zzbmqVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzbng zzbngVar) {
        Logger logger = zzbvi.zza;
        Level level = Level.WARNING;
        zzbvi zzbviVar = this.zzc;
        logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "handleErrorInSyncContext", "[{0}] Failed to resolve name. status={1}", new Object[]{zzbviVar.zzc(), zzbngVar});
        zzbviVar.zzX().zzd();
        if (zzbviVar.zzaj() != 3) {
            zzbviVar.zzV().zzb(3, "Failed to resolve name: {0}", zzbngVar);
            zzbviVar.zzak(3);
        }
        zzbuq zzbuqVar = this.zza;
        if (zzbuqVar != zzbviVar.zzE()) {
            return;
        }
        zzbuqVar.zza.zzc().zzb(zzbngVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbmm
    public final zzbng zza(zzbmo zzbmoVar) {
        zzbvs zzbvsVar;
        zzbvi zzbviVar = this.zzc;
        zzbno zzbnoVar = zzbviVar.zze;
        zzbnoVar.zzc();
        if (zzbviVar.zzD() != this.zzb) {
            return zzbng.zza;
        }
        zzbni zzbniVarZzb = zzbmoVar.zzb();
        if (!zzbniVarZzb.zzc()) {
            zzb(zzbniVarZzb.zze());
            return zzbniVarZzb.zze();
        }
        List list = (List) zzbniVarZzb.zzd();
        zzbviVar.zzV().zzb(1, "Resolved address: {0}, config={1}", list, zzbmoVar.zzc());
        if (zzbviVar.zzaj() != 2) {
            zzbviVar.zzV().zzb(2, "Address resolved: {0}", list);
            zzbviVar.zzak(2);
        }
        zzbmk zzbmkVarZzd = zzbmoVar.zzd();
        zzbkm zzbkmVar = (zzbkm) zzbmoVar.zzc().zza(zzbkm.zza);
        zzbvs zzbvsVarZzY = (zzbmkVarZzd == null || zzbmkVarZzd.zzc() == null) ? null : (zzbvs) zzbmkVarZzd.zzc();
        zzbng zzbngVarZzd = zzbmkVarZzd != null ? zzbmkVarZzd.zzd() : null;
        if (zzbviVar.zzac()) {
            if (zzbvsVarZzY != null) {
                if (zzbkmVar != null) {
                    zzbviVar.zzX().zzc(zzbkmVar);
                    if (zzbvsVarZzY.zzb() != null) {
                        zzbviVar.zzV().zza(1, "Method configs in service config will be discarded due to presence ofconfig-selector");
                    }
                } else {
                    zzbviVar.zzX().zzc(zzbvsVarZzY.zzb());
                }
            } else if (zzbngVarZzd == null) {
                zzbviVar.zzX().zzc(null);
                zzbvsVarZzY = zzbvi.zzg;
            } else {
                if (!zzbviVar.zzaa()) {
                    zzbviVar.zzV().zza(2, "Fallback to error due to invalid first service config without default config");
                    zzbng zzbngVarZzd2 = zzbmkVarZzd.zzd();
                    j0.e(!zzbngVarZzd2.zzj(), "the error status must not be OK");
                    zzbnoVar.zzb(new zzbur(this, zzbngVarZzd2));
                    zzbnoVar.zza();
                    return zzbmkVarZzd.zzd();
                }
                zzbvsVarZzY = zzbviVar.zzY();
            }
            if (!zzbvsVarZzY.equals(zzbviVar.zzY())) {
                zzbviVar.zzV().zzb(2, "Service config changed{0}", zzbvsVarZzY == zzbvi.zzg ? " to empty" : "");
                zzbviVar.zzZ(zzbvsVarZzY);
                zzbviVar.zzah().zza = zzbvsVarZzY.zzd();
            }
            try {
                zzbviVar.zzab(true);
            } catch (RuntimeException e10) {
                zzbvi zzbviVar2 = this.zzc;
                Logger logger = zzbvi.zza;
                Level level = Level.WARNING;
                String strValueOf = String.valueOf(zzbviVar2.zzc());
                logger.logp(level, "io.grpc.internal.ManagedChannelImpl$NameResolverListener", "onResult2", v0.a(new StringBuilder(strValueOf.length() + 51), "[", strValueOf, "] Unexpected exception from parsing service config"), (Throwable) e10);
            }
            zzbvsVar = zzbvsVarZzY;
        } else {
            if (zzbvsVarZzY != null) {
                zzbviVar.zzV().zza(2, "Service config from name resolver discarded by channel settings");
            }
            if (zzbkmVar != null) {
                zzbviVar.zzV().zza(2, "Config selector from name resolver discarded by channel settings");
            }
            zzbvc zzbvcVarZzX = zzbviVar.zzX();
            zzbvsVar = zzbvi.zzg;
            zzbvcVarZzX.zzc(zzbvsVar.zzb());
        }
        zzbik zzbikVarZzc = zzbmoVar.zzc();
        zzbuq zzbuqVar = this.zza;
        if (zzbuqVar != this.zzc.zzE()) {
            return zzbng.zza;
        }
        zzbii zzbiiVarZzc = zzbikVarZzc.zzc();
        zzbiiVarZzc.zzb(zzbkm.zza);
        Map mapZza = zzbvsVar.zza();
        if (mapZza != null) {
            zzbiiVarZzc.zza(zzbll.zza, mapZza);
            zzbiiVarZzc.zzc();
        }
        zzbik zzbikVarZzc2 = zzbiiVarZzc.zzc();
        zzblg zzblgVarZza = zzblh.zza();
        zzblgVarZza.zza((List) zzbniVarZzb.zzd());
        zzblgVarZza.zzb(zzbikVarZzc2);
        zzblgVarZza.zzc(zzbvsVar.zzc());
        return zzbuqVar.zza.zza(zzblgVarZza.zzd());
    }
}