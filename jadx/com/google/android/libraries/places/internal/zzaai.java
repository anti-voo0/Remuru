package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaai extends zzbdm implements zzbeu {
    private static final zzaai zzv;
    private static volatile zzbfb zzw;
    private int zzb;
    private int zze;
    private long zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private int zzn;
    private zzbch zzo;
    private zzbch zzp;
    private zzbch zzq;
    private long zzr;
    private double zzs;
    private zzbch zzt;
    private zzbch zzu;

    static {
        zzaai zzaaiVar = new zzaai();
        zzv = zzaaiVar;
        zzbdm.zzbx(zzaai.class, zzaaiVar);
    }

    private zzaai() {
        zzbch zzbchVar = zzbch.zzb;
        this.zzo = zzbchVar;
        this.zzp = zzbchVar;
        this.zzq = zzbchVar;
        this.zzt = zzbchVar;
        this.zzu = zzbchVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzv, "\u0001\u0011\u0000\u0001\u0001\u0012\u0011\u0000\u0000\u0000\u0001င\u0002\u0002င\u0003\u0003ဇ\u0004\u0004ဇ\u0005\u0006ဂ\u0006\u0007ဂ\u0007\bဂ\b\tင\t\nည\n\u000bည\u000b\fည\f\rဂ\r\u000eက\u000e\u000fည\u000f\u0010ည\u0010\u0011᠌\u0000\u0012ဂ\u0001", new Object[]{"zzb", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zze", zzaat.zza, "zzf"});
        }
        if (i11 == 3) {
            return new zzaai();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaah(bArr);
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
        synchronized (zzaai.class) {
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