package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzccv implements zzccn {
    private final zzcev zza;
    private final zzceu zzb;
    private final zzccq zzc;
    private int zzd;
    private boolean zze;

    zzccv(zzcev zzcevVar, boolean z10) {
        this.zza = zzcevVar;
        zzceu zzceuVar = new zzceu();
        this.zzb = zzceuVar;
        this.zzc = new zzccq(4096, false, zzceuVar);
        this.zzd = 16384;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        this.zze = true;
        this.zza.close();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zza(zzccz zzcczVar) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        this.zzd = zzcczVar.zzf(this.zzd);
        zzl(0, 0, (byte) 4, (byte) 1);
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzb(int i10, zzcck zzcckVar) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        int i11 = zzcckVar.zzs;
        if (i11 == -1) {
            throw new IllegalArgumentException();
        }
        zzl(i10, 4, (byte) 3, (byte) 0);
        zzcev zzcevVar = this.zza;
        zzcevVar.zzL(i11);
        zzcevVar.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzc(boolean z10, int i10, int i11) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        zzl(0, 8, (byte) 6, z10 ? (byte) 1 : (byte) 0);
        zzcev zzcevVar = this.zza;
        zzcevVar.zzL(i10);
        zzcevVar.zzL(i11);
        zzcevVar.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzd() throws IOException {
        try {
            if (this.zze) {
                throw new IOException("closed");
            }
            Logger logger = zzccw.zza;
            Level level = Level.FINE;
            if (logger.isLoggable(level)) {
                zzccw.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Writer", "connectionPreface", String.format(">> CONNECTION %s", zzccw.zzb.zzg()));
            }
            zzcev zzcevVar = this.zza;
            zzcevVar.zzI(zzccw.zzb.zzk());
            zzcevVar.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zze() throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        this.zza.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzf(boolean z10, boolean z11, int i10, int i11, List list) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        this.zzc.zza(list);
        zzceu zzceuVar = this.zzb;
        long jZzb = zzceuVar.zzb();
        int iMin = (int) Math.min(this.zzd, jZzb);
        long j10 = iMin;
        zzl(i10, iMin, (byte) 1, jZzb == j10 ? (byte) 4 : (byte) 0);
        zzcev zzcevVar = this.zza;
        zzcevVar.zzc(zzceuVar, j10);
        if (jZzb > j10) {
            long j11 = jZzb - j10;
            while (j11 > 0) {
                int iMin2 = (int) Math.min(this.zzd, j11);
                long j12 = iMin2;
                j11 -= j12;
                zzl(i10, iMin2, (byte) 9, j11 == 0 ? (byte) 4 : (byte) 0);
                zzcevVar.zzc(zzceuVar, j12);
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final int zzg() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzh(boolean z10, int i10, zzceu zzceuVar, int i11) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        zzl(i10, i11, (byte) 0, z10 ? (byte) 1 : (byte) 0);
        if (i11 > 0) {
            this.zza.zzc(zzceuVar, i11);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzi(zzccz zzcczVar) throws IOException {
        int i10;
        try {
            if (this.zze) {
                throw new IOException("closed");
            }
            int i11 = 0;
            zzl(0, zzcczVar.zzd() * 6, (byte) 4, (byte) 0);
            while (i11 < 10) {
                if (zzcczVar.zzb(i11)) {
                    if (i11 == 4) {
                        int i12 = i11;
                        i11 = 3;
                        i10 = i12;
                    } else {
                        i10 = 7;
                        if (i11 == 7) {
                            i11 = 4;
                        } else {
                            i10 = i11;
                        }
                    }
                    zzcev zzcevVar = this.zza;
                    zzcevVar.zzK(i11);
                    zzcevVar.zzL(zzcczVar.zzc(i10));
                    i11 = i10;
                }
                i11++;
            }
            this.zza.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzj(int i10, zzcck zzcckVar, byte[] bArr) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        int i11 = zzcckVar.zzs;
        if (i11 == -1) {
            throw zzccw.zzc("errorCode.httpCode == -1", new Object[0]);
        }
        zzl(0, 8, (byte) 7, (byte) 0);
        zzcev zzcevVar = this.zza;
        zzcevVar.zzL(0);
        zzcevVar.zzL(i11);
        zzcevVar.flush();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final synchronized void zzk(int i10, long j10) throws IOException {
        if (this.zze) {
            throw new IOException("closed");
        }
        if (j10 == 0) {
            throw zzccw.zzc("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{0L});
        }
        zzl(i10, 4, (byte) 8, (byte) 0);
        zzcev zzcevVar = this.zza;
        zzcevVar.zzL((int) j10);
        zzcevVar.flush();
    }

    final void zzl(int i10, int i11, byte b10, byte b11) throws IOException {
        Logger logger = zzccw.zza;
        Level level = Level.FINE;
        if (logger.isLoggable(level)) {
            zzccw.zza.logp(level, "io.grpc.okhttp.internal.framed.Http2$Writer", "frameHeader", zzcct.zza(false, i10, i11, b10, b11));
        }
        int i12 = this.zzd;
        if (i11 > i12) {
            throw zzccw.zzc("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(i12), Integer.valueOf(i11)});
        }
        if ((Integer.MIN_VALUE & i10) != 0) {
            throw zzccw.zzc("reserved bit set: %s", new Object[]{Integer.valueOf(i10)});
        }
        zzcev zzcevVar = this.zza;
        zzcevVar.zzJ((i11 >>> 16) & 255);
        zzcevVar.zzJ((i11 >>> 8) & 255);
        zzcevVar.zzJ(i11 & 255);
        zzcevVar.zzJ(b10);
        zzcevVar.zzJ(b11);
        zzcevVar.zzL(i10 & Integer.MAX_VALUE);
    }
}