package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzblp {
    private static final Logger zza = Logger.getLogger(zzblp.class.getName());
    private static zzblp zzb;
    private static final Iterable zzc;
    private final LinkedHashSet zzd = new LinkedHashSet();
    private final LinkedHashMap zze = new LinkedHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.add(Class.forName("com.google.android.libraries.places.internal.zzbxa"));
        } catch (ClassNotFoundException e10) {
            zza.logp(Level.WARNING, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find pick-first LoadBalancer", (Throwable) e10);
        }
        try {
            arrayList.add(Class.forName("com.google.android.libraries.places.internal.zzcei"));
        } catch (ClassNotFoundException e11) {
            zza.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getHardCodedClasses", "Unable to find round-robin LoadBalancer", (Throwable) e11);
        }
        zzc = Collections.unmodifiableList(arrayList);
    }

    public static synchronized zzblp zza() {
        try {
            if (zzb == null) {
                List<zzbln> listZza = zzbnc.zza(zzbln.class, zzc, zzbln.class.getClassLoader(), new zzblo());
                zzb = new zzblp();
                for (zzbln zzblnVar : listZza) {
                    zza.logp(Level.FINE, "io.grpc.LoadBalancerRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzblnVar)));
                    zzb.zzc(zzblnVar);
                }
                zzb.zzd();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    private final synchronized void zzc(zzbln zzblnVar) {
        zzblnVar.zzb();
        this.zzd.add(zzblnVar);
    }

    private final synchronized void zzd() {
        try {
            LinkedHashMap linkedHashMap = this.zze;
            linkedHashMap.clear();
            for (zzbln zzblnVar : this.zzd) {
                String strZzd = zzblnVar.zzd();
                if (((zzbln) linkedHashMap.get(strZzd)) != null) {
                    zzblnVar.zzc();
                } else {
                    linkedHashMap.put(strZzd, zzblnVar);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @h
    public final synchronized zzbln zzb(String str) {
        LinkedHashMap linkedHashMap;
        linkedHashMap = this.zze;
        j0.F(str, "policy");
        return (zzbln) linkedHashMap.get(str);
    }
}