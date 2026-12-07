package com.google.android.libraries.places.internal;

import com.google.common.annotations.GoogleInternal;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzvj {

    @GoogleInternal
    private static String zza = "com.google.android.libraries.places.internal.zzvp";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";

    @GoogleInternal
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static final String[] zzd = {"com.google.android.libraries.places.internal.zzvp", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int zza() {
        return zzwz.zza();
    }

    public static zzvi zzb() {
        return zzvh.zza.zzc();
    }

    public static zzul zzd(String str) {
        return zzvh.zza.zze(str);
    }

    public static zzvz zzf() {
        return zzvh.zza.zzg();
    }

    public static boolean zzh(String str, Level level, boolean z10) {
        zzf().zzb(str, level, z10);
        return false;
    }

    public static zzwk zzi() {
        return zzf().zzc();
    }

    public static zzup zzj() {
        return zzf().zzd();
    }

    public static long zzk() {
        return zzvh.zza.zzl();
    }

    public static String zzm() {
        return zzvh.zza.zzn();
    }

    protected abstract zzvi zzc();

    protected abstract zzul zze(String str);

    protected zzvz zzg() {
        return zzvz.zze();
    }

    protected long zzl() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    protected abstract String zzn();
}