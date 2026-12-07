package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadj extends zzbdm implements zzbeu {
    private static final zzadj zzB;
    private static volatile zzbfb zzC;
    private int zzA;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private zzadq zzt;
    private zzads zzu;
    private zzadg zzv;
    private zzadl zzw;
    private zzadn zzx;
    private int zzy;
    private int zzz;

    static {
        zzadj zzadjVar = new zzadj();
        zzB = zzadjVar;
        zzbdm.zzbx(zzadj.class, zzadjVar);
    }

    private zzadj() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzB, "\u0001\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0000\u0000\u0001ဋ\u0001\u0002ဋ\u0002\u0003ဋ\u0003\u0004ဋ\u0004\u0005ဋ\u0005\u0006ဋ\u0006\u0007ဋ\u0007\bဋ\b\tဋ\t\nဋ\n\u000bဋ\u000b\fဋ\f\rဋ\r\u000eဋ\u000e\u000fဉ\u000f\u0010ဋ\u0000\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012\u0014ဉ\u0013\u0015᠌\u0014\u0016ဋ\u0015\u0017ဋ\u0016", new Object[]{"zzb", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zze", "zzu", "zzv", "zzw", "zzx", "zzy", zzadi.zza, "zzz", "zzA"});
        }
        if (i11 == 3) {
            return new zzadj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzadh(bArr);
        }
        if (i11 == 5) {
            return zzB;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzC;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzadj.class) {
            try {
                zzbdhVar = zzC;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzB);
                    zzC = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}