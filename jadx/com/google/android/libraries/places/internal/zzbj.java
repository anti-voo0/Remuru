package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbj extends zzbdm implements zzbeu {
    private static final zzbj zzn;
    private static volatile zzbfb zzo;
    private int zzb;
    private zzbdu zze = zzbdm.zzbB();
    private int zzf;
    private int zzg;
    private int zzh;
    private long zzi;
    private float zzj;
    private float zzk;
    private int zzl;
    private zzbf zzm;

    static {
        zzbj zzbjVar = new zzbj();
        zzn = zzbjVar;
        zzbdm.zzbx(zzbj.class, zzbjVar);
    }

    private zzbj() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzat.zza;
            zzbds zzbdsVar2 = zzbd.zza;
            return zzbdm.zzby(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001ࠬ\u0002᠌\u0000\u0003᠌\u0001\u0004င\u0002\u0005ဂ\u0003\u0006ခ\u0004\u0007ခ\u0005\b᠌\u0006\tဉ\u0007", new Object[]{"zzb", "zze", zzbdsVar, "zzf", zzbdsVar2, "zzg", zzbdsVar2, "zzh", "zzi", "zzj", "zzk", "zzl", zzbdsVar, "zzm"});
        }
        if (i11 == 3) {
            return new zzbj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbi(bArr);
        }
        if (i11 == 5) {
            return zzn;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzo;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbj.class) {
            try {
                zzbdhVar = zzo;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzn);
                    zzo = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}