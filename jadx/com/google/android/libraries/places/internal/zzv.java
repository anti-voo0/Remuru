package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzv extends zzbdm implements zzbeu {
    private static final zzv zzx;
    private static volatile zzbfb zzy;
    private int zzb;
    private zzcn zze;
    private int zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private float zzm;
    private long zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private zzbdw zzr = zzbdm.zzbE();
    private zzbdw zzs = zzbdm.zzbE();
    private int zzt;
    private int zzu;
    private int zzv;
    private long zzw;

    static {
        zzv zzvVar = new zzv();
        zzx = zzvVar;
        zzbdm.zzbx(zzv.class, zzvVar);
    }

    private zzv() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzx, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0002\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003ဂ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tခ\b\nဂ\t\u000bင\n\fဇ\u000b\r᠌\f\u000e\u001b\u000f\u001b\u0010င\r\u0011င\u000e\u0012ဂ\u0010\u0013င\u000f", new Object[]{"zzb", "zze", "zzf", zzu.zza, "zzg", "zzh", zzat.zza, "zzi", zzn.zza, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", zzac.zza, "zzr", zzas.class, "zzs", zzas.class, "zzt", "zzu", "zzw", "zzv"});
        }
        if (i11 == 3) {
            return new zzv();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzt(bArr);
        }
        if (i11 == 5) {
            return zzx;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzy;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzv.class) {
            try {
                zzbdhVar = zzy;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzx);
                    zzy = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}