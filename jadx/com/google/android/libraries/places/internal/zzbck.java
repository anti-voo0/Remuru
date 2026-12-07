package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzbck {
    public static final /* synthetic */ int zzf = 0;
    private static volatile int zzg = 100;
    int zza;
    int zzb;
    final int zzc = zzg;
    int zzd = Integer.MAX_VALUE;
    Object zze;

    private zzbck() {
    }

    public static zzbck zzF(InputStream inputStream, int i10) {
        return new zzbcj(inputStream, 4096, null);
    }

    public static zzbck zzG(byte[] bArr, int i10, int i11) {
        return zzH(bArr, 0, i11, false);
    }

    static zzbck zzH(byte[] bArr, int i10, int i11, boolean z10) {
        zzbci zzbciVar = new zzbci(bArr, 0, i11, z10, null);
        try {
            zzbciVar.zzz(i11);
            return zzbciVar;
        } catch (zzbdz e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int zzM(int i10) {
        return (i10 >>> 1) ^ (-(i10 & 1));
    }

    public static long zzN(long j10) {
        return (j10 >>> 1) ^ (-(1 & j10));
    }

    public abstract void zzA(int i10);

    public abstract boolean zzB() throws IOException;

    public abstract int zzC();

    public final void zzI() throws zzbdz {
        if (this.zza + this.zzb >= this.zzc) {
            throw new zzbdz("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public final void zzJ() throws zzbdz {
        if (this.zzb == 0) {
            zzb(0);
        }
    }

    public final void zzK() throws IOException {
        int iZza;
        do {
            iZza = zza();
            if (iZza == 0) {
                return;
            }
            zzI();
            this.zzb++;
            this.zzb--;
        } while (zzc(iZza));
    }

    public final int zzL(int i10) {
        int i11 = this.zzd;
        this.zzd = Integer.MAX_VALUE;
        return i11;
    }

    public abstract int zza() throws IOException;

    public abstract void zzb(int i10) throws zzbdz;

    public abstract boolean zzc(int i10) throws IOException;

    public abstract double zzd() throws IOException;

    public abstract float zze() throws IOException;

    public abstract long zzf() throws IOException;

    public abstract long zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract long zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract boolean zzk() throws IOException;

    public abstract String zzl() throws IOException;

    public abstract String zzm() throws IOException;

    public abstract zzbch zzn() throws IOException;

    public abstract int zzo() throws IOException;

    public abstract int zzp() throws IOException;

    public abstract int zzq() throws IOException;

    public abstract long zzr() throws IOException;

    public abstract int zzs() throws IOException;

    public abstract long zzt() throws IOException;

    public abstract int zzz(int i10) throws zzbdz;

    /* synthetic */ zzbck(byte[] bArr) {
    }
}