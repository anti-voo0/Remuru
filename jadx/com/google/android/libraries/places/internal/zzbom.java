package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.annotations.e;
import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbom {
    private final zzblp zza;
    private final String zzb;

    @e
    zzbom(zzblp zzblpVar, String str) {
        j0.F(zzblpVar, "registry");
        this.zza = zzblpVar;
        this.zzb = "pick_first";
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    @h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final zzbmk zza(Map map) {
        List<zzbzi> listUnmodifiableList;
        String strZzg;
        if (map != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (map.containsKey("loadBalancingConfig")) {
                    arrayList.addAll(zzbtu.zzb(map, "loadBalancingConfig"));
                }
                if (arrayList.isEmpty() && (strZzg = zzbtu.zzg(map, "loadBalancingPolicy")) != null) {
                    arrayList.add(Collections.singletonMap(strZzg.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
                }
                List<Map> listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
                if (listUnmodifiableList2 == null) {
                    listUnmodifiableList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map map2 : listUnmodifiableList2) {
                        if (map2.size() != 1) {
                            int size = map2.size();
                            String strValueOf = String.valueOf(map2);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(size).length() + 83 + strValueOf.length());
                            sb2.append("There are ");
                            sb2.append(size);
                            sb2.append(" fields in a LoadBalancingConfig object. Exactly one is expected. Config=");
                            sb2.append(strValueOf);
                            throw new RuntimeException(sb2.toString());
                        }
                        String str = (String) ((Map.Entry) map2.entrySet().iterator().next()).getKey();
                        arrayList2.add(new zzbzi(str, zzbtu.zzd(map2, str)));
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                }
            } catch (RuntimeException e10) {
                return zzbmk.zzb(zzbng.zzc.zze("can't parse load balancer configuration").zzd(e10));
            }
        }
        if (listUnmodifiableList == null || listUnmodifiableList.isEmpty()) {
            return null;
        }
        zzblp zzblpVar = this.zza;
        ArrayList arrayList3 = new ArrayList();
        for (zzbzi zzbziVar : listUnmodifiableList) {
            String strZza = zzbziVar.zza();
            zzbln zzblnVarZzb = zzblpVar.zzb(strZza);
            if (zzblnVarZzb != null) {
                if (!arrayList3.isEmpty()) {
                    Logger.getLogger(zzbzk.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList3);
                }
                zzbmk zzbmkVarZze = zzblnVarZzb.zze(zzbziVar.zzb());
                return zzbmkVarZze.zzd() == null ? zzbmk.zza(new zzbzj(zzblnVarZzb, zzbmkVarZze.zzc())) : zzbmkVarZze;
            }
            arrayList3.add(strZza);
        }
        zzbng zzbngVar = zzbng.zzc;
        String string = arrayList3.toString();
        StringBuilder sb3 = new StringBuilder(string.length() + 51);
        sb3.append("None of ");
        sb3.append(string);
        sb3.append(" specified by Service Config are available.");
        return zzbmk.zzb(zzbngVar.zze(sb3.toString()));
    }

    final /* synthetic */ zzbln zzb(String str, String str2) throws zzbol {
        zzbln zzblnVarZzb = this.zza.zzb(str);
        if (zzblnVarZzb != null) {
            return zzblnVarZzb;
        }
        throw new zzbol(v0.a(new StringBuilder(String.valueOf(str).length() + 68), "Trying to load '", str, "' because using default policy, but it's unavailable"), null);
    }

    final /* synthetic */ zzblp zzc() {
        return this.zza;
    }

    final /* synthetic */ String zzd() {
        return this.zzb;
    }
}