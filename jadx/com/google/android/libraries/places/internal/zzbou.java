package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbou {
    static final Logger zza = Logger.getLogger(zzbir.class.getName());
    private final Object zzb = new Object();
    private final zzbkq zzc;

    zzbou(zzbkq zzbkqVar, int i10, long j10, String str) {
        j0.F(str, "description");
        j0.F(zzbkqVar, "logId");
        this.zzc = zzbkqVar;
        zzbkf zzbkfVar = new zzbkf();
        zzbkfVar.zza(str.concat(" created"));
        zzbkfVar.zzc(zzbkg.CT_INFO);
        zzbkfVar.zzb(j10);
        zza(zzbkfVar.zze());
    }

    static void zzc(zzbkq zzbkqVar, Level level, String str) {
        Logger logger = zza;
        if (logger.isLoggable(level)) {
            String strValueOf = String.valueOf(zzbkqVar);
            LogRecord logRecord = new LogRecord(level, androidx.fragment.app.c.a(new StringBuilder(strValueOf.length() + 3 + String.valueOf(str).length()), "[", strValueOf, "] ", str));
            logRecord.setLoggerName(logger.getName());
            logRecord.setSourceClassName(logger.getName());
            logRecord.setSourceMethodName("log");
            logger.log(logRecord);
        }
    }

    final void zza(zzbkh zzbkhVar) {
        int iOrdinal = zzbkhVar.zzb.ordinal();
        Level level = iOrdinal != 2 ? iOrdinal != 3 ? Level.FINEST : Level.FINE : Level.FINER;
        synchronized (this.zzb) {
        }
        zzc(this.zzc, level, zzbkhVar.zza);
    }

    final boolean zzb() {
        synchronized (this.zzb) {
        }
        return false;
    }

    final zzbkq zzd() {
        return this.zzc;
    }
}