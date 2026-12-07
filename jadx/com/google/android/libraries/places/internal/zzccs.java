package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccs implements zzcfk {
    int zza;
    byte zzb;
    int zzc;
    int zzd;
    short zze;
    private final zzcew zzf;

    public zzccs(zzcew zzcewVar) {
        this.zzf = zzcewVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcfk, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.libraries.places.internal.zzcfk
    public final long zza(zzceu zzceuVar, long j10) throws IOException {
        int i10;
        int iZzm;
        do {
            int i11 = this.zzd;
            if (i11 == 0) {
                zzcew zzcewVar = this.zzf;
                zzcewVar.zzt(this.zze);
                this.zze = (short) 0;
                if ((this.zzb & 4) == 0) {
                    i10 = this.zzc;
                    int iZzf = zzccw.zzf(zzcewVar);
                    this.zzd = iZzf;
                    this.zza = iZzf;
                    int iZzj = zzcewVar.zzj() & 255;
                    this.zzb = (byte) (zzcewVar.zzj() & 255);
                    Logger logger = zzccw.zza;
                    Level level = Level.FINE;
                    byte b10 = (byte) iZzj;
                    if (logger.isLoggable(level)) {
                        zzccw.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$ContinuationSource", "readContinuationHeader", zzcct.zza(true, this.zzc, this.zza, b10, this.zzb));
                    }
                    iZzm = zzcewVar.zzm() & Integer.MAX_VALUE;
                    this.zzc = iZzm;
                    if (b10 != 9) {
                        throw zzccw.zzi("%s != TYPE_CONTINUATION", Byte.valueOf(b10));
                    }
                }
            } else {
                long jZza = this.zzf.zza(zzceuVar, Math.min(j10, i11));
                if (jZza != -1) {
                    this.zzd -= (int) jZza;
                    return jZza;
                }
            }
            return -1L;
        } while (iZzm == i10);
        throw zzccw.zzi("TYPE_CONTINUATION streamId changed", new Object[0]);
    }
}