package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcd extends zzbdm implements zzbeu {
    private static final zzcd zzt;
    private static volatile zzbfb zzu;
    private int zzb;
    private zzcn zze;
    private zzbw zzf;
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzh = zzbdm.zzbE();
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzq;
    private int zzr;
    private boolean zzs;

    static {
        zzcd zzcdVar = new zzcd();
        zzt = zzcdVar;
        zzbdm.zzbx(zzcd.class, zzcdVar);
    }

    private zzcd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0002\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b\u0004\u001b\u0005င\u0002\u0006င\u0003\u0007င\u0004\bင\u0005\tဂ\u0006\nဂ\u0007\u000bဂ\b\fဂ\t\rဂ\n\u000e᠌\u000b\u000fဇ\f", new Object[]{"zzb", "zze", "zzf", "zzg", zzcb.class, "zzh", zzcb.class, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", zzcc.zza, "zzs"});
        }
        if (i11 == 3) {
            return new zzcd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbz(bArr);
        }
        if (i11 == 5) {
            return zzt;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzu;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzcd.class) {
            try {
                zzbdhVar = zzu;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzt);
                    zzu = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}