package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbb extends zzbdm implements zzbeu {
    private static final zzbbb zze;
    private static volatile zzbfb zzf;
    private zzbdv zzb = zzbdm.zzbD();

    static {
        zzbbb zzbbbVar = new zzbbb();
        zze = zzbbbVar;
        zzbdm.zzbx(zzbbb.class, zzbbbVar);
    }

    private zzbbb() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001&", new Object[]{"zzb"});
        }
        if (i11 == 3) {
            return new zzbbb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbba(bArr);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzf;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbbb.class) {
            try {
                zzbdhVar = zzf;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zze);
                    zzf = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}