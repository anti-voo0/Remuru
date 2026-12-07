package com.google.android.libraries.places.internal;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbfd {
    private static final zzbfd zza = new zzbfd();
    private final ConcurrentMap zzc = new ConcurrentHashMap();
    private final zzbfi zzb = new zzbel();

    private zzbfd() {
    }

    public static zzbfd zza() {
        return zza;
    }

    public final zzbfh zzb(Class cls) {
        zzbdx.zza(cls, "messageType");
        ConcurrentMap concurrentMap = this.zzc;
        zzbfh zzbfhVarZza = (zzbfh) concurrentMap.get(cls);
        if (zzbfhVarZza == null) {
            zzbfhVarZza = this.zzb.zza(cls);
            zzbdx.zza(cls, "messageType");
            zzbfh zzbfhVar = (zzbfh) concurrentMap.putIfAbsent(cls, zzbfhVarZza);
            if (zzbfhVar != null) {
                return zzbfhVar;
            }
        }
        return zzbfhVarZza;
    }
}