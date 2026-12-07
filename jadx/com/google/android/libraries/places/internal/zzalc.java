package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalc extends zzbdm implements zzbeu {
    private static final zzalc zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbdu zze = zzbdm.zzbB();
    private int zzf;

    static {
        zzalc zzalcVar = new zzalc();
        zzg = zzalcVar;
        zzbdm.zzbx(zzalc.class, zzalcVar);
    }

    private zzalc() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ࠞ\u0002င\u0000", new Object[]{"zzb", "zze", zzala.zza, "zzf"});
        }
        if (i11 == 3) {
            return new zzalc();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzalb(bArr);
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
        synchronized (zzalc.class) {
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