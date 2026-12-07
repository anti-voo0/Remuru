package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcu extends zzbdm implements zzbeu {
    private static volatile zzbfb zzA;
    private static final zzcu zzz;
    private int zzb;
    private int zze;
    private int zzf;
    private float zzg;
    private int zzh;
    private int zzi;
    private float zzj;
    private int zzk;
    private int zzl;
    private float zzm;
    private int zzn;
    private int zzo;
    private float zzp;
    private int zzq;
    private float zzr;
    private float zzs;
    private double zzt;
    private int zzu;
    private boolean zzv;
    private int zzw;
    private boolean zzx;
    private int zzy;

    static {
        zzcu zzcuVar = new zzcu();
        zzz = zzcuVar;
        zzbdm.zzbx(zzcu.class, zzcuVar);
    }

    private zzcu() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzz, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003ခ\u0002\u0004င\u0003\u0005င\u0004\u0006ခ\u0005\u0007င\u0006\bင\u0007\tခ\b\nင\t\u000bင\n\fခ\u000b\rင\f\u000eခ\r\u000fခ\u000e\u0010က\u000f\u0011᠌\u0010\u0012ဇ\u0011\u0013᠌\u0012\u0014ဇ\u0013\u0015᠌\u0014", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", zzct.zza, "zzv", "zzw", zzcr.zza, "zzx", "zzy", zzcs.zza});
        }
        if (i11 == 3) {
            return new zzcu();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzcq(bArr);
        }
        if (i11 == 5) {
            return zzz;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzA;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzcu.class) {
            try {
                zzbdhVar = zzA;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzz);
                    zzA = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}