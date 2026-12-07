package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajx extends zzbdm implements zzbeu {
    private static final zzajx zzx;
    private static volatile zzbfb zzy;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private boolean zzi;
    private zzbdu zzj = zzbdm.zzbB();
    private int zzk;
    private zzajd zzl;
    private zzajt zzm;
    private zzaie zzn;
    private zzajn zzo;
    private zzajj zzp;
    private zzajp zzq;
    private zzaih zzr;
    private zzaim zzs;
    private zzake zzt;
    private zzakl zzu;
    private zzaiv zzv;
    private zzair zzw;

    static {
        zzajx zzajxVar = new zzajx();
        zzx = zzajxVar;
        zzbdm.zzbx(zzajx.class, zzajxVar);
    }

    private zzajx() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzx, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0001\u0000\u0001᠌\u0001\u0002᠌\u0002\u0003င\u0003\u0004ဉ\u0006\u0005ဉ\u0007\u0006ဉ\b\u0007ဉ\t\bဇ\u0004\tဉ\n\nဉ\u000b\u000b\u0016\fင\u0005\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011င\u0000\u0012ဉ\u0010\u0013ဉ\u0011", new Object[]{"zzb", "zzf", zzajv.zza, "zzg", zzajw.zza, "zzh", "zzl", "zzm", "zzn", "zzo", "zzi", "zzp", "zzq", "zzj", "zzk", "zzr", "zzs", "zzt", "zzu", "zze", "zzv", "zzw"});
        }
        if (i11 == 3) {
            return new zzajx();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaju(bArr);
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
        synchronized (zzajx.class) {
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