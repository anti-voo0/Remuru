package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzack extends zzbdm implements zzbeu {
    private static final zzack zzv;
    private static volatile zzbfb zzw;
    private int zzb;
    private Object zzf;
    private zzacd zzg;
    private zzaca zzh;
    private zzach zzi;
    private int zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private int zzn;
    private long zzo;
    private int zzp;
    private long zzq;
    private long zzr;
    private int zze = 0;
    private zzbdv zzs = zzbdm.zzbD();
    private zzbdv zzt = zzbdm.zzbD();
    private zzbdw zzu = zzbdm.zzbE();

    static {
        zzack zzackVar = new zzack();
        zzv = zzackVar;
        zzbdm.zzbx(zzack.class, zzackVar);
    }

    private zzack() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzaco.zza;
            zzbds zzbdsVar2 = zzacn.zza;
            return zzbdm.zzby(zzv, "\u0001\u0012\u0001\u0001\u0001\u0012\u0012\u0000\u0003\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u00035\u0000\u0004᠌\u0003\u0005᠌\u0004\u0006\u083f\u0000\u00077\u0000\bဂ\u0005\t᠌\u0006\n᠌\u0007\u000bဂ\b\fင\t\rဂ\n\u000eဂ\u000b\u000f%\u0010%\u0011\u001b\u0012ဉ\u0002", new Object[]{"zzf", "zze", "zzb", "zzg", "zzh", "zzj", zzbdsVar, "zzk", zzbdsVar2, zzb.zza(), "zzl", "zzm", zzbdsVar, "zzn", zzbdsVar2, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", zzacj.class, "zzi"});
        }
        if (i11 == 3) {
            return new zzack();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaby(bArr);
        }
        if (i11 == 5) {
            return zzv;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzw;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzack.class) {
            try {
                zzbdhVar = zzw;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzv);
                    zzw = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}