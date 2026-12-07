package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzart extends zzbdm implements zzbeu {
    private static final zzart zzs;
    private static volatile zzbfb zzt;
    private int zzb;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private zzbch zzn;
    private zzbch zzo;
    private float zzp;
    private int zzq;
    private int zzr;

    static {
        zzart zzartVar = new zzart();
        zzs = zzartVar;
        zzbdm.zzbx(zzart.class, zzartVar);
    }

    private zzart() {
        zzbch zzbchVar = zzbch.zzb;
        this.zzn = zzbchVar;
        this.zzo = zzbchVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0007\u0004င\b\u0005ဂ\u0002\u0006ည\t\u0007ဂ\u0003\bည\n\tင\u0004\nင\u0005\u000bခ\u000b\fင\f\rင\u0006\u000eင\r", new Object[]{"zzb", "zze", "zzf", "zzl", "zzm", "zzg", "zzn", "zzh", "zzo", "zzi", "zzj", "zzp", "zzq", "zzk", "zzr"});
        }
        if (i11 == 3) {
            return new zzart();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzars(bArr);
        }
        if (i11 == 5) {
            return zzs;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzt;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzart.class) {
            try {
                zzbdhVar = zzt;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzs);
                    zzt = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}