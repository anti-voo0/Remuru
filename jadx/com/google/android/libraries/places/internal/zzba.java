package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzba extends zzbdm implements zzbeu {
    private static final zzba zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private int zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private zzbdu zzj = zzbdm.zzbB();
    private int zzk;

    static {
        zzba zzbaVar = new zzba();
        zzl = zzbaVar;
        zzbdm.zzbx(zzba.class, zzbaVar);
    }

    private zzba() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzat.zza;
            zzbds zzbdsVar2 = zzaz.zza;
            return zzbdm.zzby(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0001\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004င\u0003\u0005င\u0004\u0006ࠞ\u0007᠌\u0005", new Object[]{"zzb", "zze", zzbdsVar, "zzf", "zzg", "zzh", "zzi", "zzj", zzbdsVar2, "zzk", zzbdsVar2});
        }
        if (i11 == 3) {
            return new zzba();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzay(bArr);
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
        synchronized (zzba.class) {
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