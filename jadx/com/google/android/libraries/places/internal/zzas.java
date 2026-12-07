package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzas extends zzbdm implements zzbeu {
    private static final zzas zzA;
    private static volatile zzbfb zzB;
    private int zzb;
    private boolean zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private float zzi;
    private float zzj;
    private boolean zzk;
    private float zzl;
    private double zzm;
    private int zzn;
    private long zzo;
    private float zzp;
    private float zzq;
    private float zzr;
    private float zzs;
    private float zzt;
    private float zzu;
    private float zzv;
    private float zzw;
    private boolean zzx;
    private boolean zzy;
    private boolean zzz;

    static {
        zzas zzasVar = new zzas();
        zzA = zzasVar;
        zzbdm.zzbx(zzas.class, zzasVar);
    }

    private zzas() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzar.zza;
            return zzbdm.zzby(zzA, "\u0001\u0016\u0000\u0001\u0001\u0016\u0016\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004᠌\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ဇ\u0006\bခ\u0007\tက\b\n᠌\t\u000bဂ\n\fခ\u000b\rခ\f\u000eခ\r\u000fခ\u000e\u0010ခ\u000f\u0011ခ\u0010\u0012ခ\u0011\u0013ခ\u0012\u0014ဇ\u0013\u0015ဇ\u0014\u0016ဇ\u0015", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzbdsVar, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", zzbdsVar, "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz"});
        }
        if (i11 == 3) {
            return new zzas();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaq(bArr);
        }
        if (i11 == 5) {
            return zzA;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzB;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzas.class) {
            try {
                zzbdhVar = zzB;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzA);
                    zzB = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}