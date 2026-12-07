package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaxd extends zzbdm implements zzbeu {
    private static final zzaxd zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbhr zze;
    private zzbdw zzf = zzbdm.zzbE();

    static {
        zzaxd zzaxdVar = new zzaxd();
        zzg = zzaxdVar;
        zzbdm.zzbx(zzaxd.class, zzaxdVar);
    }

    private zzaxd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002\u001b", new Object[]{"zzb", "zze", "zzf", zzbaq.class});
        }
        if (i11 == 3) {
            return new zzaxd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaxc(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaxd.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}