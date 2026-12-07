package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import md.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
class zziy implements zzja {
    protected final zzhw zzu;

    zziy(zzhw zzhwVar) {
        Preconditions.checkNotNull(zzhwVar);
        this.zzu = zzhwVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public Context zza() {
        return this.zzu.zza();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public Clock zzb() {
        return this.zzu.zzb();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public zzac zzd() {
        return this.zzu.zzd();
    }

    @d
    public zzah zze() {
        return this.zzu.zzf();
    }

    @d
    public zzbb zzf() {
        return this.zzu.zzg();
    }

    @d
    public zzgh zzi() {
        return this.zzu.zzk();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public zzgi zzj() {
        return this.zzu.zzj();
    }

    @d
    public zzgu zzk() {
        return this.zzu.zzn();
    }

    @Override // com.google.android.gms.measurement.internal.zzja
    @d
    public zzhp zzl() {
        return this.zzu.zzl();
    }

    @d
    public zzop zzq() {
        return this.zzu.zzt();
    }

    public void zzr() {
        this.zzu.zzl().zzr();
    }

    public void zzs() {
        this.zzu.zzy();
    }

    public void zzt() {
        this.zzu.zzl().zzt();
    }
}