package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzagw extends zzbdm implements zzbeu {
    private static final zzagw zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private long zzf;
    private zzbdw zze = zzbdm.zzbE();
    private zzbdu zzg = zzbdm.zzbB();
    private zzbdu zzh = zzbdm.zzbB();

    static {
        zzagw zzagwVar = new zzagw();
        zzi = zzagwVar;
        zzbdm.zzbx(zzagw.class, zzagwVar);
    }

    private zzagw() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzzx.zza;
            return zzbdm.zzby(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0003\u0000\u0001\u001b\u0002ဂ\u0000\u0003ࠬ\u0004ࠬ", new Object[]{"zzb", "zze", zzagv.class, "zzf", "zzg", zzbdsVar, "zzh", zzbdsVar});
        }
        if (i11 == 3) {
            return new zzagw();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzagt(bArr);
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
        synchronized (zzagw.class) {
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