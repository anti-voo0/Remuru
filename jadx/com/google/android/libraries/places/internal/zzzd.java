package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzd extends zzbdm implements zzbeu {
    private static final zzzd zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private int zze;
    private zzzf zzf;
    private zzzn zzg;
    private zzzi zzh;
    private zzzl zzi;

    static {
        zzzd zzzdVar = new zzzd();
        zzj = zzzdVar;
        zzbdm.zzbx(zzzd.class, zzzdVar);
    }

    private zzzd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"zzb", "zze", zzzc.zza, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzzd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzzb(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzzd.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}