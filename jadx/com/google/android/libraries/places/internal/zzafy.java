package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzafy extends zzbdm implements zzbeu {
    private static final zzafy zzB;
    private static volatile zzbfb zzC;
    private boolean zzA;
    private int zzb;
    private int zze;
    private boolean zzf;
    private boolean zzg;
    private float zzh;
    private float zzi;
    private boolean zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private float zzr;
    private int zzs;
    private int zzt;
    private int zzu;
    private int zzv;
    private int zzw;
    private zzbdw zzx = zzbdm.zzbE();
    private int zzy;
    private float zzz;

    static {
        zzafy zzafyVar = new zzafy();
        zzB = zzafyVar;
        zzbdm.zzbx(zzafy.class, zzafyVar);
    }

    private zzafy() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzafx.zza;
            zzbds zzbdsVar2 = zzzw.zza;
            return zzbdm.zzby(zzB, "\u0001\u0017\u0000\u0001\u0001\u0017\u0017\u0000\u0001\u0000\u0001င\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\tဇ\b\nင\t\u000bင\n\fဇ\u000b\r᠌\f\u000eခ\r\u000f᠌\u000e\u0010᠌\u000f\u0011᠌\u0010\u0012᠌\u0011\u0013᠌\u0012\u0014\u001b\u0015င\u0013\u0016ခ\u0014\u0017ဇ\u0015", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", zzbdsVar, "zzr", "zzs", zzbdsVar2, "zzt", zzbdsVar2, "zzu", zzbdsVar2, "zzv", zzbdsVar2, "zzw", zzzx.zza, "zzx", zzafr.class, "zzy", "zzz", "zzA"});
        }
        if (i11 == 3) {
            return new zzafy();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzafw(bArr);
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
        synchronized (zzafy.class) {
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