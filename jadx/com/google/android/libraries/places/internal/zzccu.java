package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccu implements zzccm {
    final zzccp zza;
    private final zzcew zzb;
    private final zzccs zzc;

    zzccu(zzcew zzcewVar, int i10, boolean z10) {
        this.zzb = zzcewVar;
        zzccs zzccsVar = new zzccs(zzcewVar);
        this.zzc = zzccsVar;
        this.zza = new zzccp(4096, 4096, zzccsVar);
    }

    private final List zzb(int i10, short s10, byte b10, int i11) throws IOException {
        zzccs zzccsVar = this.zzc;
        zzccsVar.zzd = i10;
        zzccsVar.zza = i10;
        zzccsVar.zze = s10;
        zzccsVar.zzb = b10;
        zzccsVar.zzc = i11;
        zzccp zzccpVar = this.zza;
        zzccpVar.zzb();
        return zzccpVar.zzc();
    }

    private final void zzc(zzccl zzcclVar, int i10) throws IOException {
        zzcew zzcewVar = this.zzb;
        zzcewVar.zzm();
        zzcewVar.zzj();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.zzb.close();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.libraries.places.internal.zzccm
    public final boolean zza(zzccl zzcclVar) throws IOException {
        try {
            this.zzb.zzg(9L);
            zzcew zzcewVar = this.zzb;
            int iZzf = zzccw.zzf(zzcewVar);
            if (iZzf > 16384) {
                throw zzccw.zzi("FRAME_SIZE_ERROR: %s", Integer.valueOf(iZzf));
            }
            byte bZzj = (byte) (zzcewVar.zzj() & 255);
            byte bZzj2 = (byte) (zzcewVar.zzj() & 255);
            int iZzm = zzcewVar.zzm() & Integer.MAX_VALUE;
            Logger logger = zzccw.zza;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                zzccw.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Reader", "nextFrame", zzcct.zza(true, iZzm, iZzf, bZzj, bZzj2));
            }
            switch (bZzj) {
                case 0:
                    boolean z10 = bZzj2 & 1;
                    if ((bZzj2 & 32) != 0) {
                        throw zzccw.zzi("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                    }
                    int iZzj = (bZzj2 & 8) != 0 ? zzcewVar.zzj() & 255 : 0;
                    zzcclVar.zza(1 == z10, iZzm, zzcewVar, zzccw.zze(iZzf, bZzj2, (short) iZzj), iZzf);
                    zzcewVar.zzt(iZzj);
                    return true;
                case 1:
                    if (iZzm == 0) {
                        throw zzccw.zzi("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                    }
                    boolean z11 = bZzj2 & 32;
                    boolean z12 = bZzj2 & 1;
                    int iZzj2 = (bZzj2 & 8) != 0 ? zzcewVar.zzj() & 255 : 0;
                    if (z11 != 0) {
                        zzc(zzcclVar, iZzm);
                        iZzf -= 5;
                    }
                    short s10 = (short) iZzj2;
                    zzcclVar.zzh(false, 1 == z12, iZzm, -1, zzb(zzccw.zze(iZzf, bZzj2, s10), s10, bZzj2, iZzm), 4);
                    return true;
                case 2:
                    if (iZzf != 5) {
                        throw zzccw.zzi("TYPE_PRIORITY length: %d != 5", Integer.valueOf(iZzf));
                    }
                    if (iZzm == 0) {
                        throw zzccw.zzi("TYPE_PRIORITY streamId == 0", new Object[0]);
                    }
                    zzc(zzcclVar, iZzm);
                    return true;
                case 3:
                    if (iZzf != 4) {
                        throw zzccw.zzi("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(iZzf));
                    }
                    if (iZzm == 0) {
                        throw zzccw.zzi("TYPE_RST_STREAM streamId == 0", new Object[0]);
                    }
                    int iZzm2 = zzcewVar.zzm();
                    zzcck zzcckVarZza = zzcck.zza(iZzm2);
                    if (zzcckVarZza == null) {
                        throw zzccw.zzi("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(iZzm2));
                    }
                    zzcclVar.zzb(iZzm, zzcckVarZza);
                    return true;
                case 4:
                    if (iZzm != 0) {
                        throw zzccw.zzi("TYPE_SETTINGS streamId != 0", new Object[0]);
                    }
                    if ((bZzj2 & 1) == 0) {
                        if (iZzf % 6 != 0) {
                            throw zzccw.zzi("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(iZzf));
                        }
                        zzccz zzcczVar = new zzccz();
                        for (int i10 = 0; i10 < iZzf; i10 += 6) {
                            short sZzl = zzcewVar.zzl();
                            int iZzm3 = zzcewVar.zzm();
                            switch (sZzl) {
                                case 1:
                                case 6:
                                    zzcczVar.zza(sZzl, 0, iZzm3);
                                    break;
                                case 2:
                                    if (iZzm3 != 0 && iZzm3 != 1) {
                                        throw zzccw.zzi("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                                    }
                                    zzcczVar.zza(sZzl, 0, iZzm3);
                                    break;
                                case 3:
                                    sZzl = 4;
                                    zzcczVar.zza(sZzl, 0, iZzm3);
                                    break;
                                case 4:
                                    if (iZzm3 < 0) {
                                        throw zzccw.zzi("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                    }
                                    sZzl = 7;
                                    zzcczVar.zza(sZzl, 0, iZzm3);
                                    break;
                                    break;
                                case 5:
                                    if (iZzm3 < 16384 || iZzm3 > 16777215) {
                                        throw zzccw.zzi("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(iZzm3));
                                    }
                                    zzcczVar.zza(sZzl, 0, iZzm3);
                                    break;
                                default:
                                    break;
                            }
                        }
                        zzcclVar.zzc(false, zzcczVar);
                        if (zzcczVar.zze() >= 0) {
                            this.zza.zza(zzcczVar.zze());
                        }
                    } else if (iZzf != 0) {
                        throw zzccw.zzi("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    }
                    return true;
                case 5:
                    if (iZzm == 0) {
                        throw zzccw.zzi("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                    }
                    short sZzj = (short) ((bZzj2 & 8) != 0 ? zzcewVar.zzj() & 255 : 0);
                    zzcclVar.zzf(iZzm, zzcewVar.zzm() & Integer.MAX_VALUE, zzb(zzccw.zze(iZzf - 4, bZzj2, sZzj), sZzj, bZzj2, iZzm));
                    return true;
                case 6:
                    if (iZzf != 8) {
                        throw zzccw.zzi("TYPE_PING length != 8: %s", Integer.valueOf(iZzf));
                    }
                    if (iZzm != 0) {
                        throw zzccw.zzi("TYPE_PING streamId != 0", new Object[0]);
                    }
                    zzcclVar.zzd(1 == (bZzj2 & 1), zzcewVar.zzm(), zzcewVar.zzm());
                    return true;
                case 7:
                    if (iZzf < 8) {
                        throw zzccw.zzi("TYPE_GOAWAY length < 8: %s", Integer.valueOf(iZzf));
                    }
                    if (iZzm != 0) {
                        throw zzccw.zzi("TYPE_GOAWAY streamId != 0", new Object[0]);
                    }
                    int i11 = iZzf - 8;
                    int iZzm4 = zzcewVar.zzm();
                    int iZzm5 = zzcewVar.zzm();
                    zzcck zzcckVarZza2 = zzcck.zza(iZzm5);
                    if (zzcckVarZza2 == null) {
                        throw zzccw.zzi("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(iZzm5));
                    }
                    zzcey zzceyVarZzn = zzcey.zza;
                    if (i11 > 0) {
                        zzceyVarZzn = zzcewVar.zzn(i11);
                    }
                    zzcclVar.zze(iZzm4, zzcckVarZza2, zzceyVarZzn);
                    return true;
                case 8:
                    if (iZzf != 4) {
                        throw zzccw.zzi("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(iZzf));
                    }
                    long jZzm = ((long) zzcewVar.zzm()) & 2147483647L;
                    if (jZzm == 0) {
                        throw zzccw.zzi("windowSizeIncrement was 0", new Object[0]);
                    }
                    zzcclVar.zzg(iZzm, jZzm);
                    return true;
                default:
                    zzcewVar.zzt(iZzf);
                    return true;
            }
        } catch (IOException unused) {
            return false;
        }
    }
}