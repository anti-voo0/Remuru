package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzarp extends zzbdm implements zzbeu {
    private static final zzarp zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbch zze;
    private zzbch zzf;

    static {
        zzarp zzarpVar = new zzarp();
        zzg = zzarpVar;
        zzbdm.zzbx(zzarp.class, zzarpVar);
    }

    private zzarp() {
        zzbch zzbchVar = zzbch.zzb;
        this.zze = zzbchVar;
        this.zzf = zzbchVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzarp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaro(bArr);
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
        synchronized (zzarp.class) {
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