package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbgy extends zzbdm implements zzbeu {
    private static final zzbgy zzg;
    private static volatile zzbfb zzh;
    private String zzb = "";
    private String zze = "";
    private String zzf = "";

    static {
        zzbgy zzbgyVar = new zzbgy();
        zzg = zzbgyVar;
        zzbdm.zzbx(zzbgy.class, zzbgyVar);
    }

    private zzbgy() {
    }

    public static zzbgy zze() {
        return zzg;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzbgy();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbgx(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbgy.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final String zzc() {
        return this.zzb;
    }
}