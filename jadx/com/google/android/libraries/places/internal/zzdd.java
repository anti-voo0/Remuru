package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdd extends zzbdm implements zzbeu {
    private static final zzdd zzm;
    private static volatile zzbfb zzn;
    private int zzb;
    private int zze;
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzh = zzbdm.zzbE();
    private zzbdw zzi = zzbdm.zzbE();
    private zzbdw zzj = zzbdm.zzbE();
    private zzbdw zzk = zzbdm.zzbE();
    private zzbdw zzl = zzbdm.zzbE();

    static {
        zzdd zzddVar = new zzdd();
        zzm = zzddVar;
        zzbdm.zzbx(zzdd.class, zzddVar);
    }

    private zzdd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzm, "\u0001\b\u0000\u0001\u0001✐\b\u0000\u0007\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b✐᠌\u0000", new Object[]{"zzb", "zzf", zzdh.class, "zzg", zzdj.class, "zzh", zzea.class, "zzi", zzdr.class, "zzj", zzec.class, "zzk", zzdp.class, "zzl", zzdn.class, "zze", zzdc.zza});
        }
        if (i11 == 3) {
            return new zzdd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzdb(bArr);
        }
        if (i11 == 5) {
            return zzm;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzn;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzdd.class) {
            try {
                zzbdhVar = zzn;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzm);
                    zzn = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}