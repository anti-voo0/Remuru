package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbcz extends zzbcy {
    zzbcz() {
    }

    @Override // com.google.android.libraries.places.internal.zzbcy
    final zzbdc zza(Object obj) {
        zzbdj zzbdjVar = (zzbdj) obj;
        zzbdc zzbdcVar = zzbdjVar.zzb;
        if (zzbdcVar.zzb) {
            zzbdjVar.zzb = zzbdcVar.clone();
        }
        return zzbdjVar.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbcy
    final void zzb(Object obj) {
        ((zzbdj) obj).zzb.zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbcy
    final void zzc(zzbgh zzbghVar, Map.Entry entry) throws IOException {
        zzbdk zzbdkVar = (zzbdk) entry.getKey();
        zzbgf zzbgfVar = zzbgf.zza;
        switch (zzbdkVar.zzb.ordinal()) {
            case 0:
                zzbghVar.zzf(525004180, ((Double) entry.getValue()).doubleValue());
                break;
            case 1:
                zzbghVar.zze(525004180, ((Float) entry.getValue()).floatValue());
                break;
            case 2:
                zzbghVar.zzc(525004180, ((Long) entry.getValue()).longValue());
                break;
            case 3:
                zzbghVar.zzh(525004180, ((Long) entry.getValue()).longValue());
                break;
            case 4:
                zzbghVar.zzi(525004180, ((Integer) entry.getValue()).intValue());
                break;
            case 5:
                zzbghVar.zzj(525004180, ((Long) entry.getValue()).longValue());
                break;
            case 6:
                zzbghVar.zzk(525004180, ((Integer) entry.getValue()).intValue());
                break;
            case 7:
                zzbghVar.zzl(525004180, ((Boolean) entry.getValue()).booleanValue());
                break;
            case 8:
                zzbghVar.zzm(525004180, (String) entry.getValue());
                break;
            case 9:
                zzbghVar.zzs(525004180, entry.getValue(), zzbfd.zza().zzb(entry.getValue().getClass()));
                break;
            case 10:
                zzbghVar.zzr(525004180, entry.getValue(), zzbfd.zza().zzb(entry.getValue().getClass()));
                break;
            case 11:
                zzbghVar.zzn(525004180, (zzbch) entry.getValue());
                break;
            case 12:
                zzbghVar.zzo(525004180, ((Integer) entry.getValue()).intValue());
                break;
            case 13:
                zzbghVar.zzi(525004180, ((Integer) entry.getValue()).intValue());
                break;
            case 14:
                zzbghVar.zzb(525004180, ((Integer) entry.getValue()).intValue());
                break;
            case 15:
                zzbghVar.zzd(525004180, ((Long) entry.getValue()).longValue());
                break;
            case 16:
                zzbghVar.zzp(525004180, ((Integer) entry.getValue()).intValue());
                break;
            case 17:
                zzbghVar.zzq(525004180, ((Long) entry.getValue()).longValue());
                break;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbcy
    final void zzd(zzbfg zzbfgVar, Object obj, zzbcx zzbcxVar, zzbdc zzbdcVar) throws IOException {
        zzbdl zzbdlVar = (zzbdl) obj;
        zzbdcVar.zzf(zzbdlVar.zzb, zzbfgVar.zzo(zzbdlVar.zza.getClass(), zzbcxVar));
    }
}