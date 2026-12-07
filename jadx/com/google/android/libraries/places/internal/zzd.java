package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzd extends zzbdm implements zzbeu {
    private static final zzd zzq;
    private static volatile zzbfb zzr;
    private int zzb;
    private zzcw zze;
    private zzah zzf;
    private zzk zzg;
    private zzm zzh;
    private zzh zzi;
    private zzv zzj;
    private zzf zzk;
    private zzq zzl;
    private zzab zzm;
    private zzz zzn;
    private zzs zzo;
    private zzx zzp;

    static {
        zzd zzdVar = new zzd();
        zzq = zzdVar;
        zzbdm.zzbx(zzd.class, zzdVar);
    }

    private zzd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzq, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0000\u0000\u0001ဉ\u0001\u0002ဉ\u0002\u0003ဉ\u0003\u0004ဉ\u0004\u0005ဉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bဉ\b\tဉ\t\nဉ\u0000\u000bဉ\n\fဉ\u000b", new Object[]{"zzb", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zze", "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new zzd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzc(bArr);
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzr;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzd.class) {
            try {
                zzbdhVar = zzr;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzq);
                    zzr = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}