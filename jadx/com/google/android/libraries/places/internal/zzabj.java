package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabj extends zzbdm implements zzbeu {
    private static volatile zzbfb zzA;
    private static final zzabj zzz;
    private int zzb;
    private int zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;
    private int zzr;
    private float zzs;
    private float zzt;
    private int zzu;
    private zzbch zzv = zzbch.zzb;
    private long zzw;
    private boolean zzx;
    private boolean zzy;

    static {
        zzabj zzabjVar = new zzabj();
        zzz = zzabjVar;
        zzbdm.zzbx(zzabj.class, zzabjVar);
    }

    private zzabj() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzz, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001င\u0002\u0002င\u0003\u0003င\u0004\u0004ဇ\u0005\u0005င\u0006\u0006င\u0007\u0007င\b\bင\t\tဇ\n\nင\u000b\u000bင\f\fင\r\rခ\u000e\u000eခ\u000f\u000fင\u0010\u0010᠌\u0000\u0011ဂ\u0001\u0012ည\u0011\u0013ဂ\u0012\u0014ဇ\u0013\u0015ဇ\u0014", new Object[]{"zzb", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zze", zzaat.zza, "zzf", "zzv", "zzw", "zzx", "zzy"});
        }
        if (i11 == 3) {
            return new zzabj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzabi(bArr);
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
        synchronized (zzabj.class) {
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