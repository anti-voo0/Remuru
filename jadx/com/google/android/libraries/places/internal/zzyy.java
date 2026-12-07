package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyy extends zzbdm implements zzbeu {
    private static final zzyy zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private zzyk zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    static {
        zzyy zzyyVar = new zzyy();
        zzl = zzyyVar;
        zzbdm.zzbx(zzyy.class, zzyyVar);
    }

    private zzyy() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzyy();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzyx(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzm;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzyy.class) {
            try {
                zzbdhVar = zzm;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzl);
                    zzm = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}