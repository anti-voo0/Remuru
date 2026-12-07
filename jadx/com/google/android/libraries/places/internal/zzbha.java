package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbha extends zzbdm implements zzbeu {
    private static final zzbha zzf;
    private static volatile zzbfb zzg;
    private int zzb;
    private String zze = "";

    static {
        zzbha zzbhaVar = new zzbha();
        zzf = zzbhaVar;
        zzbdm.zzbx(zzbha.class, zzbhaVar);
    }

    private zzbha() {
    }

    public static zzbgz zzc() {
        return (zzbgz) zzf.zzbt();
    }

    public static zzbha zze() {
        return zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ለ\u0000", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new zzbha();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbgz(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbha.class) {
            try {
                zzbdhVar = zzg;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzf);
                    zzg = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzf(String str) {
        str.getClass();
        this.zzb |= 1;
        this.zze = str;
    }
}