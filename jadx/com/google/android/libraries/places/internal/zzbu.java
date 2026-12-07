package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbu extends zzbdm implements zzbeu {
    private static final zzbu zzm;
    private static volatile zzbfb zzn;
    private int zzb;
    private zzcn zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;

    static {
        zzbu zzbuVar = new zzbu();
        zzm = zzbuVar;
        zzbdm.zzbx(zzbu.class, zzbuVar);
    }

    private zzbu() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဇ\u0003\u0005င\u0004\u0006ဇ\u0005\u0007င\u0007\bင\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzl", "zzk"});
        }
        if (i11 == 3) {
            return new zzbu();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbt(bArr);
        }
        if (i11 == 5) {
            return zzm;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzn;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbu.class) {
            try {
                zzbdhVar = zzn;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzm);
                    zzn = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}