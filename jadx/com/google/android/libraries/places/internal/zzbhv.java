package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbhv extends zzbdm implements zzbeu {
    private static final zzbhv zzo;
    private static volatile zzbfb zzp;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private String zzj = "";
    private String zzk = "";
    private zzbdw zzl = zzbdm.zzbE();
    private zzbdw zzm = zzbdm.zzbE();
    private String zzn = "";

    static {
        zzbhv zzbhvVar = new zzbhv();
        zzo = zzbhvVar;
        zzbdm.zzbx(zzbhv.class, zzbhvVar);
    }

    private zzbhv() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzo, "\u0000\u000b\u0000\u0000\u0001\u000b\u000b\u0000\u0002\u0000\u0001\u0004\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȚ\nȚ\u000bȈ", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzbhv();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbhu(bArr);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzp;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbhv.class) {
            try {
                zzbdhVar = zzp;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzo);
                    zzp = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}