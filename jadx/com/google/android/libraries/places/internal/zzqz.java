package com.google.android.libraries.places.internal;

import com.google.common.collect.k6;
import com.google.common.collect.w7;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzqz {
    private static final WeakHashMap zza = new WeakHashMap();
    private static final WeakHashMap zzb = new WeakHashMap();

    public static void zza(Throwable th) {
        Throwable cause;
        zzsb zzsbVar;
        zzrr zzrrVar;
        WeakHashMap weakHashMap = zzb;
        synchronized (weakHashMap) {
            cause = th;
            while (cause != null) {
                try {
                    if (weakHashMap.containsKey(cause)) {
                        break;
                    } else {
                        cause = cause.getCause();
                    }
                } finally {
                }
            }
            weakHashMap.put(th, Boolean.valueOf(cause != null));
        }
        if (cause != null) {
            return;
        }
        WeakHashMap weakHashMap2 = zza;
        synchronized (weakHashMap2) {
            Throwable cause2 = th;
            while (cause2 != null) {
                try {
                    if (weakHashMap2.containsKey(cause2)) {
                        break;
                    } else {
                        cause2 = cause2.getCause();
                    }
                } finally {
                }
            }
            if (cause2 == null) {
                zzsbVar = null;
            } else {
                zzrv zzrvVar = (zzrv) weakHashMap2.get(cause2);
                weakHashMap2.put(th, zzrvVar);
                zzsbVar = new zzsb(cause2, zzrvVar);
            }
        }
        if (zzsbVar != null || (zzrrVar = zzrd.zzd().zzb) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (zzrrVar = zzrd.zzd().zzb; zzrrVar != null; zzrrVar = null) {
            arrayList.add(zzrrVar);
        }
        zzqu zzquVar = new zzqu();
        zzquVar.zzc(((zzrr) arrayList.get(0)).zzc());
        ((zzrr) arrayList.get(0)).zzi();
        zzquVar.zzd(-1L);
        k6.a aVarT = k6.t(arrayList.size());
        k6.a aVarT2 = k6.t(arrayList.size());
        for (zzrr zzrrVar2 : w7.B(arrayList)) {
            aVarT2.j(zzrrVar2.zze());
            aVarT.j(zzrrVar2.zzg());
        }
        synchronized (weakHashMap2) {
            zzquVar.zza(aVarT2.e());
            zzquVar.zzb(aVarT.e());
            weakHashMap2.put(th, zzquVar.zze());
        }
    }
}