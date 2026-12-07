package com.google.android.libraries.places.internal;

import androidx.media3.exoplayer.audio.t0;
import com.google.common.annotations.d;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbgm {
    public static final /* synthetic */ int zza = 0;

    @com.google.common.annotations.c("Date formatting is not supported in non JVM java.time")
    @d
    private static final ThreadLocal zzb;

    static {
        zzbfr zzbfrVarZzf = zzbfs.zzf();
        zzbfrVarZzf.zza(-62135596800L);
        zzbfrVarZzf.zzb(0);
        zzbfr zzbfrVarZzf2 = zzbfs.zzf();
        zzbfrVarZzf2.zza(253402300799L);
        zzbfrVarZzf2.zzb(999999999);
        zzbfr zzbfrVarZzf3 = zzbfs.zzf();
        zzbfrVarZzf3.zza(0L);
        zzbfrVarZzf3.zzb(0);
        zzb = new zzbgl();
        zzb("now");
        zzb("getEpochSecond");
        zzb("getNano");
    }

    @com.google.common.annotations.c("Depends on String.format which is not supported in Xplat.")
    @d
    public static String zza(zzbfs zzbfsVar) {
        long jZzc = zzbfsVar.zzc();
        int iZze = zzbfsVar.zze();
        if (jZzc < -62135596800L || jZzc > 253402300799L || iZze < 0 || iZze >= 1000000000) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(iZze).length() + String.valueOf(jZzc).length() + 135 + 37);
            t0.a(sb2, "Timestamp is not valid. See proto definition for valid values. Seconds (", jZzc, ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (");
            throw new IllegalArgumentException(android.support.v4.media.b.a(sb2, iZze, ") must be in range [0, +999,999,999]."));
        }
        long jZzc2 = zzbfsVar.zzc();
        int iZze2 = zzbfsVar.zze();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((SimpleDateFormat) zzb.get()).format(new Date(jZzc2 * 1000)));
        if (iZze2 != 0) {
            sb3.append(".");
            sb3.append(iZze2 % 1000000 == 0 ? String.format(Locale.ENGLISH, "%1$03d", Integer.valueOf(iZze2 / 1000000)) : iZze2 % 1000 == 0 ? String.format(Locale.ENGLISH, "%1$06d", Integer.valueOf(iZze2 / 1000)) : String.format(Locale.ENGLISH, "%1$09d", Integer.valueOf(iZze2)));
        }
        sb3.append("Z");
        return sb3.toString();
    }

    @com.google.common.annotations.c("Uses reflection to access methods of java.time.Instant")
    @h
    @d
    private static Method zzb(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, null);
        } catch (Exception unused) {
            return null;
        }
    }
}