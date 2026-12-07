package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcak implements zzccn {
    private static final Logger zza = Logger.getLogger(zzcbe.class.getName());
    private final zzcaj zzb;
    private final zzccn zzc;
    private final zzcbh zzd = new zzcbh(Level.FINE, zzcbe.class);

    zzcak(zzcaj zzcajVar, zzccn zzccnVar) {
        j0.F(zzcajVar, "transportExceptionHandler");
        this.zzb = zzcajVar;
        j0.F(zzccnVar, "frameWriter");
        this.zzc = zzccnVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zzc.close();
        } catch (IOException e10) {
            zza.logp(e10.getClass().equals(IOException.class) ? Level.FINE : Level.INFO, "io.grpc.okhttp.ExceptionHandlingFrameWriter", "close", "Failed closing connection", (Throwable) e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zza(zzccz zzcczVar) {
        this.zzd.zzd(2);
        try {
            this.zzc.zza(zzcczVar);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzb(int i10, zzcck zzcckVar) {
        this.zzd.zzc(2, i10, zzcckVar);
        try {
            this.zzc.zzb(i10, zzcckVar);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzc(boolean z10, int i10, int i11) {
        long j10 = (((long) i10) << 32) | (((long) i11) & 4294967295L);
        if (z10) {
            this.zzd.zzg(2, j10);
        } else {
            this.zzd.zzf(2, j10);
        }
        try {
            this.zzc.zzc(z10, i10, i11);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzd() {
        try {
            this.zzc.zzd();
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zze() {
        try {
            this.zzc.zze();
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzf(boolean z10, boolean z11, int i10, int i11, List list) {
        try {
            this.zzc.zzf(false, false, i10, 0, list);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final int zzg() {
        return this.zzc.zzg();
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzh(boolean z10, int i10, zzceu zzceuVar, int i11) {
        this.zzd.zza(2, i10, zzceuVar, i11, z10);
        try {
            this.zzc.zzh(z10, i10, zzceuVar, i11);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzi(zzccz zzcczVar) {
        this.zzd.zze(2, zzcczVar);
        try {
            this.zzc.zzi(zzcczVar);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzj(int i10, zzcck zzcckVar, byte[] bArr) {
        zzcey zzceyVar = zzcey.zza;
        this.zzd.zzi(2, 0, zzcckVar, zzcex.zzb(bArr));
        try {
            zzccn zzccnVar = this.zzc;
            zzccnVar.zzj(0, zzcckVar, bArr);
            zzccnVar.zze();
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzccn
    public final void zzk(int i10, long j10) {
        this.zzd.zzj(2, i10, j10);
        try {
            this.zzc.zzk(i10, j10);
        } catch (IOException e10) {
            this.zzb.zzg(e10);
        }
    }
}