package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzzp extends zzbdm implements zzbeu {
    private static final zzzp zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private boolean zzg;

    static {
        zzzp zzzpVar = new zzzp();
        zzh = zzzpVar;
        zzbdm.zzbx(zzzp.class, zzzpVar);
    }

    private zzzp() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzzp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzzo(bArr);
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
        synchronized (zzzp.class) {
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