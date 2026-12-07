package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbwc implements zzbsh {
    private final zzbwb zza;
    private zzcab zzc;
    private int zzd;
    private final zzcac zzh;
    private final zzbzr zzi;
    private boolean zzj;
    private int zzk;
    private long zzm;
    private int zzb = -1;
    private zzbjf zze = zzbjd.zza;
    private final zzbwa zzf = new zzbwa(this, null);
    private final ByteBuffer zzg = ByteBuffer.allocate(5);
    private int zzl = -1;

    public zzbwc(zzbwb zzbwbVar, zzcac zzcacVar, zzbzr zzbzrVar) {
        j0.F(zzbwbVar, "sink");
        this.zza = zzbwbVar;
        j0.F(zzcacVar, "bufferAllocator");
        this.zzh = zzcacVar;
        j0.F(zzbzrVar, "statsTraceCtx");
        this.zzi = zzbzrVar;
    }

    private final void zzi(zzbvz zzbvzVar, boolean z10) {
        int iZza = zzbvzVar.zza();
        int i10 = this.zzb;
        if (i10 >= 0 && iZza > i10) {
            throw new zzbnj(zzbng.zzf.zze(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iZza), Integer.valueOf(this.zzb))), null);
        }
        ByteBuffer byteBuffer = this.zzg;
        byteBuffer.clear();
        byteBuffer.put(z10 ? (byte) 1 : (byte) 0).putInt(iZza);
        zzcab zzcabVarZza = this.zzh.zza(5);
        zzcabVarZza.zza(byteBuffer.array(), 0, byteBuffer.position());
        if (iZza == 0) {
            this.zzc = zzcabVarZza;
            return;
        }
        zzbwb zzbwbVar = this.zza;
        zzbwbVar.zzj(zzcabVarZza, false, false, this.zzk - 1);
        this.zzk = 1;
        List listZzb = zzbvzVar.zzb();
        for (int i11 = 0; i11 < listZzb.size() - 1; i11++) {
            zzbwbVar.zzj((zzcab) listZzb.get(i11), false, false, 0);
        }
        this.zzc = (zzcab) listZzb.get(listZzb.size() - 1);
        this.zzm = iZza;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int zzj(InputStream inputStream, OutputStream outputStream) throws IOException {
        return ((zzbjv) inputStream).zza(outputStream);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzk, reason: merged with bridge method [inline-methods] */
    public final void zzg(byte[] bArr, int i10, int i11) {
        while (i11 > 0) {
            zzcab zzcabVar = this.zzc;
            if (zzcabVar != null && zzcabVar.zzc() == 0) {
                zzl(false, false);
            }
            if (this.zzc == null) {
                j0.h0(this.zzd > 0, "knownLengthPendingAllocation reached 0");
                zzcab zzcabVarZza = this.zzh.zza(this.zzd);
                this.zzc = zzcabVarZza;
                int i12 = this.zzd;
                this.zzd = i12 - Math.min(i12, zzcabVarZza.zzc());
            }
            int iMin = Math.min(i11, this.zzc.zzc());
            this.zzc.zza(bArr, i10, iMin);
            i10 += iMin;
            i11 -= iMin;
        }
    }

    private final void zzl(boolean z10, boolean z11) {
        zzcab zzcabVar = this.zzc;
        this.zzc = null;
        this.zza.zzj(zzcabVar, z10, z11, this.zzk);
        this.zzk = 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbsh
    public final void zza(InputStream inputStream) {
        int iZzj;
        if (this.zzj) {
            throw new IllegalStateException("Framer already closed");
        }
        this.zzk++;
        int i10 = this.zzl + 1;
        this.zzl = i10;
        this.zzm = 0L;
        this.zzi.zzf(i10);
        zzbjf zzbjfVar = this.zze;
        zzbje zzbjeVar = zzbjd.zza;
        byte[] bArr = null;
        try {
            int iAvailable = inputStream.available();
            if (iAvailable != 0 && zzbjfVar != zzbjeVar) {
                zzbvz zzbvzVar = new zzbvz(this, bArr);
                OutputStream outputStreamZzb = this.zze.zzb(zzbvzVar);
                try {
                    iZzj = zzj(inputStream, outputStreamZzb);
                    outputStreamZzb.close();
                    int i11 = this.zzb;
                    if (i11 >= 0 && iZzj > i11) {
                        throw new zzbnj(zzbng.zzf.zze(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iZzj), Integer.valueOf(this.zzb))), null);
                    }
                    zzi(zzbvzVar, true);
                } catch (Throwable th) {
                    outputStreamZzb.close();
                    throw th;
                }
            } else if (iAvailable != -1) {
                this.zzm = iAvailable;
                int i12 = this.zzb;
                if (i12 >= 0 && iAvailable > i12) {
                    throw new zzbnj(zzbng.zzf.zze(String.format(Locale.US, "message too large %d > %d", Integer.valueOf(iAvailable), Integer.valueOf(this.zzb))), null);
                }
                ByteBuffer byteBuffer = this.zzg;
                byteBuffer.clear();
                byteBuffer.put((byte) 0).putInt(iAvailable);
                this.zzd = iAvailable + 5;
                zzg(byteBuffer.array(), 0, byteBuffer.position());
                iZzj = zzj(inputStream, this.zzf);
            } else {
                zzbvz zzbvzVar2 = new zzbvz(this, bArr);
                iZzj = zzj(inputStream, zzbvzVar2);
                zzi(zzbvzVar2, false);
            }
            if (iAvailable != -1 && iZzj != iAvailable) {
                throw new zzbnj(zzbng.zzh.zze(String.format("Message length inaccurate %s != %s", Integer.valueOf(iZzj), Integer.valueOf(iAvailable))), null);
            }
            zzbzr zzbzrVar = this.zzi;
            long j10 = iZzj;
            zzbzrVar.zzj(j10);
            zzbzrVar.zzk(this.zzm);
            zzbzrVar.zzh(this.zzl, this.zzm, j10);
        } catch (zzbnj e10) {
            throw e10;
        } catch (IOException e11) {
            throw new zzbnj(zzbng.zzh.zze("Failed to frame message").zzd(e11), null);
        } catch (RuntimeException e12) {
            throw new zzbnj(zzbng.zzh.zze("Failed to frame message").zzd(e12), null);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbsh
    public final void zzb() {
        zzcab zzcabVar = this.zzc;
        if (zzcabVar == null || zzcabVar.zzd() <= 0) {
            return;
        }
        zzl(false, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbsh
    public final boolean zzc() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzbsh
    public final void zzd() {
        if (this.zzj) {
            return;
        }
        this.zzj = true;
        zzcab zzcabVar = this.zzc;
        if (zzcabVar != null && zzcabVar.zzd() == 0) {
            this.zzc = null;
        }
        zzl(true, true);
    }

    @Override // com.google.android.libraries.places.internal.zzbsh
    public final /* bridge */ /* synthetic */ zzbsh zze(zzbjf zzbjfVar) {
        j0.F(zzbjfVar, "Can't pass an empty compressor");
        this.zze = zzbjfVar;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbsh
    public final void zzf(int i10) {
        j0.h0(this.zzb == -1, "max size already set");
        this.zzb = i10;
    }

    final /* synthetic */ zzcac zzh() {
        return this.zzh;
    }
}