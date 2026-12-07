package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkj {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = Logger.getLogger(zzbkj.class.getName());
    private static final zzbkj zzc = new zzbkj();
    private final ConcurrentNavigableMap zzd;
    private final ConcurrentMap zze;
    private final ConcurrentMap zzf;

    @e
    public zzbkj() {
        new ConcurrentSkipListMap();
        this.zzd = new ConcurrentSkipListMap();
        this.zze = new ConcurrentHashMap();
        this.zzf = new ConcurrentHashMap();
        new ConcurrentHashMap();
    }

    public static zzbkj zza() {
        return zzc;
    }

    private static void zzi(Map map, zzbkp zzbkpVar) {
    }

    private static void zzj(Map map, zzbkp zzbkpVar) {
    }

    public final void zzb(zzbkp zzbkpVar) {
        zzi(this.zze, zzbkpVar);
    }

    public final void zzc(zzbkp zzbkpVar) {
        zzi(this.zzd, zzbkpVar);
    }

    public final void zzd(zzbkp zzbkpVar) {
        zzi(this.zzf, zzbkpVar);
    }

    public final void zze(zzbkp zzbkpVar) {
        zzj(this.zze, zzbkpVar);
    }

    public final void zzf(zzbkp zzbkpVar) {
        zzj(this.zzd, zzbkpVar);
    }

    public final void zzg(zzbkp zzbkpVar) {
        zzj(this.zzf, zzbkpVar);
    }
}