package com.google.android.libraries.places.internal;

import androidx.compose.runtime.composer.gapbuffer.changelist.l;
import androidx.fragment.app.v0;
import com.google.common.base.j0;
import java.util.EnumMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbh {
    private final Logger zza;
    private final Level zzb;

    zzcbh(Level level, Class cls) {
        Logger logger = Logger.getLogger(cls.getName());
        j0.F(level, "level");
        this.zzb = level;
        j0.F(logger, "logger");
        this.zza = logger;
    }

    private static String zzk(zzceu zzceuVar) {
        return zzceuVar.zzb() <= 64 ? zzceuVar.zzF().zzg() : String.valueOf(zzceuVar.zzG((int) Math.min(zzceuVar.zzb(), 64L)).zzg()).concat("...");
    }

    private final boolean zzl() {
        return this.zza.isLoggable(this.zzb);
    }

    final void zza(int i10, int i11, zzceu zzceuVar, int i12, boolean z10) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strZza = zzcbf.zza(i10);
            String strZzk = zzk(zzceuVar);
            String strValueOf = String.valueOf(i11);
            StringBuilder sb2 = new StringBuilder(strZza.length() + 16 + strValueOf.length() + 11 + String.valueOf(z10).length() + 8 + String.valueOf(i12).length() + 7 + String.valueOf(strZzk).length());
            l.a(sb2, strZza, " DATA: streamId=", i11, " endStream=");
            sb2.append(z10);
            sb2.append(" length=");
            sb2.append(i12);
            sb2.append(" bytes=");
            sb2.append(strZzk);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logData", sb2.toString());
        }
    }

    final void zzb(int i10, int i11, List list, boolean z10) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String string = list.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 35 + string.length() + 11 + String.valueOf(z10).length());
            sb2.append("INBOUND HEADERS: streamId=");
            sb2.append(i11);
            sb2.append(" headers=");
            sb2.append(string);
            sb2.append(" endStream=");
            sb2.append(z10);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logHeaders", sb2.toString());
        }
    }

    final void zzc(int i10, int i11, zzcck zzcckVar) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strZza = zzcbf.zza(i10);
            String strValueOf = String.valueOf(zzcckVar);
            StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(String.valueOf(i11), strZza.length() + 22, 11) + strValueOf.length());
            l.a(sb2, strZza, " RST_STREAM: streamId=", i11, " errorCode=");
            sb2.append(strValueOf);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logRstStream", sb2.toString());
        }
    }

    final void zzd(int i10) {
        if (zzl()) {
            this.zza.logp(this.zzb, "io.grpc.okhttp.OkHttpFrameLogger", "logSettingsAck", zzcbf.zza(2).concat(" SETTINGS: ack=true"));
        }
    }

    final void zze(int i10, zzccz zzcczVar) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strZza = zzcbf.zza(i10);
            EnumMap enumMap = new EnumMap(zzcbg.class);
            for (zzcbg zzcbgVar : zzcbg.values()) {
                if (zzcczVar.zzb(zzcbgVar.zza())) {
                    enumMap.put(zzcbgVar, Integer.valueOf(zzcczVar.zzc(zzcbgVar.zza())));
                }
            }
            String string = enumMap.toString();
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logSettings", v0.a(new StringBuilder(strZza.length() + 30 + String.valueOf(string).length()), strZza, " SETTINGS: ack=false settings=", string));
        }
    }

    final void zzf(int i10, long j10) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strZza = zzcbf.zza(i10);
            StringBuilder sb2 = new StringBuilder(strZza.length() + 23 + String.valueOf(j10).length());
            sb2.append(strZza);
            sb2.append(" PING: ack=false bytes=");
            sb2.append(j10);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logPing", sb2.toString());
        }
    }

    final void zzg(int i10, long j10) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strValueOf = String.valueOf(j10);
            String strZza = zzcbf.zza(2);
            StringBuilder sb2 = new StringBuilder(strZza.length() + 22 + strValueOf.length());
            sb2.append(strZza);
            sb2.append(" PING: ack=true bytes=");
            sb2.append(j10);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logPingAck", sb2.toString());
        }
    }

    final void zzh(int i10, int i11, int i12, List list) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String string = list.toString();
            StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(String.valueOf(i12), String.valueOf(i11).length() + 49, 9) + string.length());
            sb2.append("INBOUND PUSH_PROMISE: streamId=");
            sb2.append(i11);
            sb2.append(" promisedStreamId=");
            sb2.append(i12);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logPushPromise", android.support.v4.media.c.a(sb2, " headers=", string));
        }
    }

    final void zzi(int i10, int i11, zzcck zzcckVar, zzcey zzceyVar) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strZza = zzcbf.zza(i10);
            String strValueOf = String.valueOf(zzcckVar);
            int iZzj = zzceyVar.zzj();
            zzceu zzceuVar = new zzceu();
            zzceuVar.zzu(zzceyVar);
            String strZzk = zzk(zzceuVar);
            StringBuilder sb2 = new StringBuilder(androidx.media3.ui.a.a(String.valueOf(i11), strZza.length() + 23, 11) + strValueOf.length() + 8 + String.valueOf(iZzj).length() + 7 + String.valueOf(strZzk).length());
            l.a(sb2, strZza, " GO_AWAY: lastStreamId=", i11, " errorCode=");
            l.a(sb2, strValueOf, " length=", iZzj, " bytes=");
            sb2.append(strZzk);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logGoAway", sb2.toString());
        }
    }

    final void zzj(int i10, int i11, long j10) {
        if (zzl()) {
            Logger logger = this.zza;
            Level level = this.zzb;
            String strZza = zzcbf.zza(i10);
            String strValueOf = String.valueOf(i11);
            StringBuilder sb2 = new StringBuilder(strZza.length() + 25 + strValueOf.length() + 21 + String.valueOf(j10).length());
            l.a(sb2, strZza, " WINDOW_UPDATE: streamId=", i11, " windowSizeIncrement=");
            sb2.append(j10);
            logger.logp(level, "io.grpc.okhttp.OkHttpFrameLogger", "logWindowsUpdate", sb2.toString());
        }
    }
}