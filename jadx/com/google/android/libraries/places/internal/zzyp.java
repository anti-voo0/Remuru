package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzyp extends zzbdm implements zzbeu {
    private static final zzyp zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private int zzf;

    static {
        zzyp zzypVar = new zzyp();
        zzg = zzypVar;
        zzbdm.zzbx(zzyp.class, zzypVar);
    }

    private zzyp() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဋ\u0000", new Object[]{"zzb", "zze", zzyn.class, "zzf"});
        }
        if (i11 == 3) {
            return new zzyp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzyo(bArr);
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
        synchronized (zzyp.class) {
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