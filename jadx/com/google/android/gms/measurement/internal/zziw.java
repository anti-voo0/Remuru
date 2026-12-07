package com.google.android.gms.measurement.internal;

import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzrl;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zziw implements Callable<List<zznk>> {
    private final /* synthetic */ zzp zza;
    private final /* synthetic */ Bundle zzb;
    private final /* synthetic */ zzia zzc;

    zziw(zzia zziaVar, zzp zzpVar, Bundle bundle) {
        this.zza = zzpVar;
        this.zzb = bundle;
        this.zzc = zziaVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ List<zznk> call() throws Exception {
        zzia.zza(this.zzc).zzr();
        zznv zznvVarZza = zzia.zza(this.zzc);
        zzp zzpVar = this.zza;
        Bundle bundle = this.zzb;
        zznvVarZza.zzl().zzt();
        if (!zzrl.zza() || !zznvVarZza.zze().zze(zzpVar.zza, zzbj.zzcg) || zzpVar.zza == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray != null) {
                if (longArray == null || longArray.length != intArray.length) {
                    zznvVarZza.zzj().zzg().zza("Uri sources and timestamps do not match");
                } else {
                    for (int i10 = 0; i10 < intArray.length; i10++) {
                        zzam zzamVarZzf = zznvVarZza.zzf();
                        String str = zzpVar.zza;
                        int i11 = intArray[i10];
                        long j10 = longArray[i10];
                        Preconditions.checkNotEmpty(str);
                        zzamVarZzf.zzt();
                        zzamVarZzf.zzal();
                        try {
                            int iDelete = zzamVarZzf.e_().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i11), String.valueOf(j10)});
                            zzamVarZzf.zzj().zzp().zza("Pruned " + iDelete + " trigger URIs. appId, source, timestamp", str, Integer.valueOf(i11), Long.valueOf(j10));
                        } catch (SQLiteException e10) {
                            zzamVarZzf.zzj().zzg().zza("Error pruning trigger URIs. appId", zzgi.zza(str), e10);
                        }
                    }
                }
            }
        }
        return zznvVarZza.zzf().zzk(zzpVar.zza);
    }
}