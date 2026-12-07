package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcl extends zzbdm implements zzbeu {
    private static final zzcl zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzg = zzbdm.zzbE();
    private int zzh;
    private int zzi;
    private int zzj;
    private long zzk;

    static {
        zzcl zzclVar = new zzcl();
        zzl = zzclVar;
        zzbdm.zzbx(zzcl.class, zzclVar);
    }

    private zzcl() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0001\u0007\u0000\u0001\u0002\b\u0007\u0000\u0003\u0000\u0002\u001b\u0003\u001b\u0004င\u0000\u0005င\u0001\u0006င\u0002\u0007ဂ\u0003\b\u001b", new Object[]{"zzb", "zzf", zzck.class, "zzg", zzci.class, "zzh", "zzi", "zzj", "zzk", "zze", zzbw.class});
        }
        if (i11 == 3) {
            return new zzcl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzcg(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzm;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzcl.class) {
            try {
                zzbdhVar = zzm;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzl);
                    zzm = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}