package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbq extends zzbdm implements zzbeu {
    private static final zzbq zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private int zze = 1;
    private zzbs zzf;
    private zzbl zzg;
    private zzcw zzh;
    private zzbn zzi;
    private zzbu zzj;

    static {
        zzbq zzbqVar = new zzbq();
        zzk = zzbqVar;
        zzbdm.zzbx(zzbq.class, zzbqVar);
    }

    private zzbq() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zzb", "zze", zzbp.zza, "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzbq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbo(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzl;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbq.class) {
            try {
                zzbdhVar = zzl;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzk);
                    zzl = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}