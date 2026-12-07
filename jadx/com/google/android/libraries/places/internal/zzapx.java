package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzapx extends zzbdm implements zzbeu {
    private static final zzapx zzf;
    private static volatile zzbfb zzg;
    private zzbdw zzb = zzbdm.zzbE();
    private zzbdw zze = zzbdm.zzbE();

    static {
        zzapx zzapxVar = new zzapx();
        zzf = zzapxVar;
        zzbdm.zzbx(zzapx.class, zzapxVar);
    }

    private zzapx() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0001\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001a\u0002\u001b", new Object[]{"zzb", "zze", zzaku.class});
        }
        if (i11 == 3) {
            return new zzapx();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapw(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzapx.class) {
            try {
                zzbdhVar = zzg;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzf);
                    zzg = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}