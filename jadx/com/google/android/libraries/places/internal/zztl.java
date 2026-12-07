package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zztl {
    private final ConcurrentHashMap zza = new ConcurrentHashMap();

    protected zztl() {
    }

    protected abstract Object zza();

    public final Object zzb(zztj zztjVar, zzup zzupVar) {
        ConcurrentHashMap concurrentHashMap = this.zza;
        Object obj = concurrentHashMap.get(zztjVar);
        if (obj != null) {
            return obj;
        }
        Object objZza = zza();
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(zztjVar, objZza);
        if (objPutIfAbsent != null) {
            return objPutIfAbsent;
        }
        int iZza = zzupVar.zza();
        zztk zztkVar = null;
        for (int i10 = 0; i10 < iZza; i10++) {
            if (zztd.zzf.equals(zzupVar.zzb(i10))) {
                Object objZzc = zzupVar.zzc(i10);
                if (objZzc instanceof zztp) {
                    if (zztkVar == null) {
                        zztkVar = new zztk(this, zztjVar);
                    }
                    ((zztp) objZzc).zza();
                }
            }
        }
        return objZza;
    }

    final /* synthetic */ ConcurrentHashMap zzc() {
        return this.zza;
    }
}