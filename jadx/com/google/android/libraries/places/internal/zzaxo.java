package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaxo extends zzbdm implements zzbeu {
    private static final zzaxo zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzg = zzbdm.zzbE();
    private zzaxd zzh;

    static {
        zzaxo zzaxoVar = new zzaxo();
        zzi = zzaxoVar;
        zzbdm.zzbx(zzaxo.class, zzaxoVar);
    }

    private zzaxo() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004ဉ\u0000", new Object[]{"zzb", "zze", zzbaq.class, "zzf", zzayi.class, "zzg", zzaxn.class, "zzh"});
        }
        if (i11 == 3) {
            return new zzaxo();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaxb(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzj;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaxo.class) {
            try {
                zzbdhVar = zzj;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzi);
                    zzj = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}