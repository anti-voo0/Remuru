package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbex implements zzbfh {
    private final zzbet zza;
    private final zzbfu zzb;
    private final boolean zzc;
    private final zzbcy zzd;

    private zzbex(zzbfu zzbfuVar, zzbcy zzbcyVar, zzbet zzbetVar) {
        this.zzb = zzbfuVar;
        this.zzc = zzbetVar instanceof zzbdj;
        this.zzd = zzbcyVar;
        this.zza = zzbetVar;
    }

    static zzbex zzj(zzbfu zzbfuVar, zzbcy zzbcyVar, zzbet zzbetVar) {
        return new zzbex(zzbfuVar, zzbcyVar, zzbetVar);
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final Object zza() {
        zzbet zzbetVar = this.zza;
        return zzbetVar instanceof zzbdm ? ((zzbdm) zzbetVar).zzbq() : zzbetVar.zzbI().zzF();
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final boolean zzb(Object obj, Object obj2) {
        if (!((zzbdm) obj).zzc.equals(((zzbdm) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzbdj) obj).zzb.equals(((zzbdj) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final int zzc(Object obj) {
        int iHashCode = ((zzbdm) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzbdj) obj).zzb.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final void zzd(Object obj, Object obj2) {
        zzbfj.zzE(this.zzb, obj, obj2);
        if (this.zzc) {
            zzbfj.zzD(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final int zze(Object obj) {
        int iZzh = ((zzbdm) obj).zzc.zzh();
        return this.zzc ? iZzh + ((zzbdj) obj).zzb.zzi() : iZzh;
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final void zzf(Object obj, zzbgh zzbghVar) throws IOException {
        Iterator itZzd = ((zzbdj) obj).zzb.zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzbdb zzbdbVar = (zzbdb) entry.getKey();
            if (zzbdbVar.zzc() != zzbgg.MESSAGE) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            zzbdbVar.zzd();
            zzbdbVar.zze();
            if (entry instanceof zzbeb) {
                zzbdbVar.zza();
                zzbghVar.zzv(525004180, ((zzbeb) entry).zza().zzc());
            } else {
                zzbdbVar.zza();
                zzbghVar.zzv(525004180, entry.getValue());
            }
        }
        ((zzbdm) obj).zzc.zzf(zzbghVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        return;
     */
    @Override // com.google.android.libraries.places.internal.zzbfh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzg(Object obj, zzbfg zzbfgVar, zzbcx zzbcxVar) throws IOException {
        boolean zZzd;
        zzbcy zzbcyVar = this.zzd;
        zzbfu zzbfuVar = this.zzb;
        Object objZzh = zzbfuVar.zzh(obj);
        zzbdc zzbdcVarZza = zzbcyVar.zza(obj);
        while (true) {
            try {
                if (zzbfgVar.zzb() != Integer.MAX_VALUE) {
                    int iZzc = zzbfgVar.zzc();
                    if (iZzc != 11) {
                        if ((iZzc & 7) == 2) {
                            zzbdl zzbdlVarZzb = zzbcxVar.zzb(this.zza, iZzc >>> 3);
                            if (zzbdlVarZzb != null) {
                                zzbcyVar.zzd(zzbfgVar, zzbdlVarZzb, zzbcxVar, zzbdcVarZza);
                            } else {
                                zZzd = zzbfuVar.zzk(objZzh, zzbfgVar, 0);
                            }
                        } else {
                            zZzd = zzbfgVar.zzd();
                        }
                        if (!zZzd) {
                            break;
                        }
                    } else {
                        zzbdl zzbdlVarZzb2 = null;
                        zzbch zzbchVarZzs = null;
                        int iZzt = 0;
                        for (int i10 = Integer.MAX_VALUE; zzbfgVar.zzb() != i10; i10 = Integer.MAX_VALUE) {
                            int iZzc2 = zzbfgVar.zzc();
                            if (iZzc2 != 16) {
                                if (iZzc2 != 26) {
                                    if (iZzc2 == 12 || !zzbfgVar.zzd()) {
                                        break;
                                    }
                                } else if (zzbdlVarZzb2 != null) {
                                    zzbcyVar.zzd(zzbfgVar, zzbdlVarZzb2, zzbcxVar, zzbdcVarZza);
                                } else {
                                    zzbchVarZzs = zzbfgVar.zzs();
                                }
                            } else {
                                iZzt = zzbfgVar.zzt();
                                zzbdlVarZzb2 = zzbcxVar.zzb(this.zza, iZzt);
                            }
                        }
                        if (zzbfgVar.zzc() != 12) {
                            throw new zzbdz("Protocol message end-group tag did not match expected tag.");
                        }
                        if (zzbchVarZzs != null) {
                            if (zzbdlVarZzb2 != null) {
                                zzbdg zzbdgVar = (zzbdg) ((zzbdm) zzbdlVarZzb2.zza).zzb(5, null, null);
                                zzbck zzbckVarZzH = zzbck.zzH(((zzbcg) zzbchVarZzs).zza, 0, ((zzbcg) zzbchVarZzs).zzc(), true);
                                zzbdgVar.zzx(zzbckVarZzH, zzbcxVar);
                                zzbdcVarZza.zzf(zzbdlVarZzb2.zzb, zzbdgVar.zzF());
                                zzbckVarZzH.zzb(0);
                            } else {
                                zzbfuVar.zzd(objZzh, iZzt, zzbchVarZzs);
                            }
                        }
                    }
                }
            } finally {
                zzbfuVar.zzi(obj, objZzh);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final void zzh(Object obj) {
        this.zzb.zzj(obj);
        this.zzd.zzb(obj);
    }

    @Override // com.google.android.libraries.places.internal.zzbfh
    public final boolean zzi(Object obj) {
        return ((zzbdj) obj).zzb.zzg();
    }
}