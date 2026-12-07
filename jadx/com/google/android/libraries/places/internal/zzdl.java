package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdl extends zzbdm implements zzbeu {
    private static final zzdl zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private float zzf;
    private float zzg;

    static {
        zzdl zzdlVar = new zzdl();
        zzh = zzdlVar;
        zzbdm.zzbx(zzdl.class, zzdlVar);
    }

    private zzdl() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ခ\u0000\u0003ခ\u0001", new Object[]{"zzb", "zze", zzdt.class, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzdl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzdk(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzi;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzdl.class) {
            try {
                zzbdhVar = zzi;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzh);
                    zzi = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}