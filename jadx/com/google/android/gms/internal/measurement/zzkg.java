package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzkg {
    private static volatile int zzd = 100;
    int zza;
    int zzb;
    zzkk zzc;

    public static long zza(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static int zze(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public abstract double zza() throws IOException;

    public abstract int zza(int i10) throws zzlk;

    public abstract float zzb() throws IOException;

    public abstract void zzb(int i10) throws zzlk;

    public abstract int zzc();

    public abstract void zzc(int i10);

    public abstract int zzd() throws IOException;

    public abstract boolean zzd(int i10) throws IOException;

    public abstract int zze() throws IOException;

    public abstract int zzf() throws IOException;

    public abstract int zzg() throws IOException;

    public abstract int zzh() throws IOException;

    public abstract int zzi() throws IOException;

    public abstract int zzj() throws IOException;

    public abstract long zzk() throws IOException;

    public abstract long zzl() throws IOException;

    abstract long zzm() throws IOException;

    public abstract long zzn() throws IOException;

    public abstract long zzo() throws IOException;

    public abstract long zzp() throws IOException;

    public abstract zzjs zzq() throws IOException;

    public abstract String zzr() throws IOException;

    public abstract String zzs() throws IOException;

    public abstract boolean zzt() throws IOException;

    public abstract boolean zzu() throws IOException;

    private zzkg() {
        this.zzb = zzd;
    }

    static zzkg zza(byte[] bArr, int i10, int i11, boolean z10) {
        zzkf zzkfVar = new zzkf(bArr, 0, i11, false, null);
        try {
            zzkfVar.zza(i11);
            return zzkfVar;
        } catch (zzlk e10) {
            throw new IllegalArgumentException(e10);
        }
    }
}