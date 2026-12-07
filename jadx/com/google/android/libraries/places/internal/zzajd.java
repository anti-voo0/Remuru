package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajd extends zzbdm implements zzbeu {
    private static final zzajd zzn;
    private static volatile zzbfb zzo;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private zzakb zzi;
    private zzajl zzj;
    private zzajz zzk;
    private int zzl;
    private int zzm;

    static {
        zzajd zzajdVar = new zzajd();
        zzn = zzajdVar;
        zzbdm.zzbx(zzajd.class, zzajdVar);
    }

    private zzajd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\b᠌\u0007\t᠌\b", new Object[]{"zzb", "zze", zzaja.zza, "zzf", zzajc.zza, "zzg", "zzh", zzaiz.zza, "zzi", "zzj", "zzk", "zzl", zzaix.zza, "zzm", zzajb.zza});
        }
        if (i11 == 3) {
            return new zzajd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaiy(bArr);
        }
        if (i11 == 5) {
            return zzn;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzo;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzajd.class) {
            try {
                zzbdhVar = zzo;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzn);
                    zzo = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}