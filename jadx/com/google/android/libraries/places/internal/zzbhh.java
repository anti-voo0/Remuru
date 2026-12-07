package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbhh extends zzbdm implements zzbeu {
    private static final zzbhh zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private long zze;
    private zzavh zzh;
    private zzbch zzf = zzbch.zzb;
    private String zzg = "";
    private String zzi = "";

    static {
        zzbhh zzbhhVar = new zzbhh();
        zzj = zzbhhVar;
        zzbdm.zzbx(zzbhh.class, zzbhhVar);
    }

    private zzbhh() {
    }

    public static zzbhg zzc() {
        return (zzbhg) zzj.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဃ\u0000\u0002ဈ\u0002\u0003ဉ\u0003\u0004ည\u0001\u0005ဈ\u0004", new Object[]{"zzb", "zze", "zzg", "zzh", "zzf", "zzi"});
        }
        if (i11 == 3) {
            return new zzbhh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbhg(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbhh.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }
}