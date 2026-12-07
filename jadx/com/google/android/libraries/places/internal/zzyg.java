package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyg extends zzbdm implements zzbeu {
    private static final zzyg zzt;
    private static volatile zzbfb zzu;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;

    static {
        zzyg zzygVar = new zzyg();
        zzt = zzygVar;
        zzbdm.zzbx(zzyg.class, zzygVar);
    }

    private zzyg() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဋ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rဋ\f\u000eဋ\r\u000fဋ\u000e", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i11 == 3) {
            return new zzyg();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzyf(bArr);
        }
        if (i11 == 5) {
            return zzt;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzu;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzyg.class) {
            try {
                zzbdhVar = zzu;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzt);
                    zzu = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}