package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import com.google.common.base.r0;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@e
public final class zzbzc extends zzbmp {
    private final boolean zza;
    private final zzbom zzb;

    public zzbzc(boolean z10, int i10, int i11, zzbom zzbomVar) {
        this.zza = z10;
        j0.F(zzbomVar, "autoLoadBalancerFactory");
        this.zzb = zzbomVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbmp
    public final zzbmk zza(Map map) {
        Object objZzc;
        zzbyv zzbyvVar;
        zzbvs zzbvsVar;
        Map mapZzd;
        try {
            zzbmk zzbmkVarZza = this.zzb.zza(map);
            zzbvq zzbvqVar = null;
            if (zzbmkVarZza == null) {
                objZzc = null;
            } else {
                if (zzbmkVarZza.zzd() != null) {
                    return zzbmk.zzb(zzbmkVarZza.zzd());
                }
                objZzc = zzbmkVarZza.zzc();
            }
            boolean z10 = this.zza;
            if (!z10 || map == null || (mapZzd = zzbtu.zzd(map, "retryThrottling")) == null) {
                zzbyvVar = null;
            } else {
                float fFloatValue = zzbtu.zze(mapZzd, "maxTokens").floatValue();
                float fFloatValue2 = zzbtu.zze(mapZzd, "tokenRatio").floatValue();
                j0.h0(fFloatValue > 0.0f, "maxToken should be greater than zero");
                j0.h0(fFloatValue2 > 0.0f, "tokenRatio should be greater than zero");
                zzbyvVar = new zzbyv(fFloatValue, fFloatValue2);
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            Map mapZzd2 = map == null ? null : zzbtu.zzd(map, "healthCheckConfig");
            List<Map> listZzb = zzbtu.zzb(map, "methodConfig");
            if (listZzb == null) {
                zzbvsVar = new zzbvs(null, map2, map3, zzbyvVar, objZzc, mapZzd2);
            } else {
                for (Map map4 : listZzb) {
                    zzbvq zzbvqVar2 = new zzbvq(map4, z10, 5, 5);
                    List<Map> listZzb2 = zzbtu.zzb(map4, "name");
                    if (listZzb2 != null && !listZzb2.isEmpty()) {
                        for (Map map5 : listZzb2) {
                            String strZzg = zzbtu.zzg(map5, "service");
                            String strZzg2 = zzbtu.zzg(map5, "method");
                            if (r0.d(strZzg)) {
                                j0.u(r0.d(strZzg2), "missing service name for method %s", strZzg2);
                                j0.u(zzbvqVar == null, "Duplicate default method config in service config %s", map);
                                zzbvqVar = zzbvqVar2;
                            } else if (r0.d(strZzg2)) {
                                j0.u(!map3.containsKey(strZzg), "Duplicate service %s", strZzg);
                                map3.put(strZzg, zzbvqVar2);
                            } else {
                                String strZzh = zzbmf.zzh(strZzg, strZzg2);
                                j0.u(!map2.containsKey(strZzh), "Duplicate method name %s", strZzh);
                                map2.put(strZzh, zzbvqVar2);
                            }
                        }
                    }
                }
                zzbvsVar = new zzbvs(zzbvqVar, map2, map3, zzbyvVar, objZzc, mapZzd2);
            }
            return zzbmk.zza(zzbvsVar);
        } catch (RuntimeException e10) {
            return zzbmk.zzb(zzbng.zzc.zze("failed to parse service config").zzd(e10));
        }
    }
}