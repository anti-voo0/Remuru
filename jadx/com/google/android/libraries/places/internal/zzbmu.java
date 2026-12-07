package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.collect.m6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import ub.d;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@d
public final class zzbmu {
    private static final Logger zza = Logger.getLogger(zzbmu.class.getName());
    private static zzbmu zzb;
    private String zzc;
    private final LinkedHashSet zzd;
    private m6 zze;

    public zzbmu() {
        new zzbms(this, null);
        this.zzc = "unknown";
        this.zzd = new LinkedHashSet();
        this.zze = m6.r();
    }

    public static synchronized zzbmu zzc() {
        if (zzb == null) {
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.add(Class.forName("com.google.android.libraries.places.internal.zzbrw"));
            } catch (ClassNotFoundException e10) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find DNS NameResolver", (Throwable) e10);
            }
            try {
                arrayList.add(Class.forName("io.grpc.binder.internal.IntentNameResolverProvider"));
            } catch (ClassNotFoundException e11) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getHardCodedClasses", "Unable to find IntentNameResolverProvider", (Throwable) e11);
            }
            List<zzbmr> listZza = zzbnc.zza(zzbmr.class, Collections.unmodifiableList(arrayList), zzbmr.class.getClassLoader(), new zzbmt(null));
            if (listZza.isEmpty()) {
                zza.logp(Level.WARNING, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
            }
            zzb = new zzbmu();
            for (zzbmr zzbmrVar : listZza) {
                zza.logp(Level.FINE, "io.grpc.NameResolverRegistry", "getDefaultRegistry", "Service loader found ".concat(String.valueOf(zzbmrVar)));
                zzb.zze(zzbmrVar);
            }
            zzb.zzf();
        }
        return zzb;
    }

    private final synchronized void zze(zzbmr zzbmrVar) {
        zzbmrVar.zzc();
        this.zzd.add(zzbmrVar);
    }

    private final synchronized void zzf() {
        try {
            HashMap map = new HashMap();
            String strZzb = "unknown";
            byte b10 = -2147483648;
            for (zzbmr zzbmrVar : this.zzd) {
                String strZzb2 = zzbmrVar.zzb();
                if (((zzbmr) map.get(strZzb2)) != null) {
                    zzbmrVar.zzd();
                } else {
                    map.put(strZzb2, zzbmrVar);
                }
                zzbmrVar.zzd();
                if (b10 < 5) {
                    zzbmrVar.zzd();
                    strZzb = zzbmrVar.zzb();
                }
                b10 = 5;
            }
            this.zze = m6.h(map);
            this.zzc = strZzb;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized String zza() {
        return this.zzc;
    }

    public final zzbmr zzb(String str) {
        if (str == null) {
            return null;
        }
        return (zzbmr) zzd().get(str.toLowerCase(Locale.US));
    }

    @e
    final synchronized Map zzd() {
        return this.zze;
    }
}