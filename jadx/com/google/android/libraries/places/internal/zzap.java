package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzap extends zzbdm implements zzbeu {
    private static final zzap zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private long zzi;
    private long zzj;
    private int zzk;

    static {
        zzap zzapVar = new zzap();
        zzl = zzapVar;
        zzbdm.zzbx(zzap.class, zzapVar);
    }

    private zzap() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004᠌\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzan.zza, "zzi", "zzj", "zzk", zzao.zza});
        }
        if (i11 == 3) {
            return new zzap();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzam(bArr);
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
        synchronized (zzap.class) {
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