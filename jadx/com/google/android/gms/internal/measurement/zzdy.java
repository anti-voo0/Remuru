package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.measurement.zzdv;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzdy extends zzdv.zzb {
    private final /* synthetic */ String zzc;
    private final /* synthetic */ String zzd;
    private final /* synthetic */ Context zze;
    private final /* synthetic */ Bundle zzf;
    private final /* synthetic */ zzdv zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdy(zzdv zzdvVar, String str, String str2, Context context, Bundle bundle) {
        super(zzdvVar);
        this.zzc = str;
        this.zzd = str2;
        this.zze = context;
        this.zzf = bundle;
        this.zzg = zzdvVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzdv.zzb
    public final void zza() {
        String strZzb;
        String str;
        String str2;
        try {
            if (zzdv.zza(this.zzg, this.zzc, this.zzd)) {
                str2 = this.zzd;
                str = this.zzc;
                strZzb = zzdv.zzb(this.zzg);
            } else {
                strZzb = null;
                str = null;
                str2 = null;
            }
            Preconditions.checkNotNull(this.zze);
            zzdv zzdvVar = this.zzg;
            zzdv.zza(zzdvVar, zzdvVar.zza(this.zze, true));
            if (zzdv.zza(this.zzg) == null) {
                zzdv.zzb(this.zzg);
                return;
            }
            int localVersion = DynamiteModule.getLocalVersion(this.zze, "com.google.android.gms.measurement.dynamite");
            ((zzdk) Preconditions.checkNotNull(zzdv.zza(this.zzg))).initialize(ObjectWrapper.wrap(this.zze), new zzdt(102001L, Math.max(localVersion, r0), DynamiteModule.getRemoteVersion(this.zze, "com.google.android.gms.measurement.dynamite") < localVersion, strZzb, str, str2, this.zzf, com.google.android.gms.measurement.internal.zzhq.zza(this.zze)), this.zza);
        } catch (Exception e10) {
            zzdv.zza(this.zzg, e10, true, false);
        }
    }
}