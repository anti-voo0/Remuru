package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxq extends zzbdm implements zzbeu {
    private static final zzxq zzm;
    private static volatile zzbfb zzn;
    private int zzb;
    private boolean zzg;
    private boolean zzh;
    private long zzi;
    private float zzj;
    private int zzl;
    private zzbdu zze = zzbdm.zzbB();
    private String zzf = "";
    private zzbch zzk = zzbch.zzb;

    static {
        zzxq zzxqVar = new zzxq();
        zzm = zzxqVar;
        zzbdm.zzbx(zzxq.class, zzxqVar);
    }

    private zzxq() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001ࠬ\u0002ဈ\u0000\u0003ဇ\u0001\u0004ဇ\u0002\u0005ဂ\u0003\u0006ခ\u0004\u0007ည\u0005\bင\u0006", new Object[]{"zzb", "zze", zzxp.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzxq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzxo(bArr);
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
        synchronized (zzxq.class) {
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