package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzbhj extends zzbdj implements zzbeu {
    private static final zzbhj zzf;
    private static volatile zzbfb zzg;
    private byte zze = 2;

    static {
        zzbhj zzbhjVar = new zzbhj();
        zzf = zzbhjVar;
        zzbdm.zzbx(zzbhj.class, zzbhjVar);
    }

    private zzbhj() {
    }

    public static zzbhj zzc() {
        return zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zze);
        }
        byte[] bArr = null;
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0003\u0000", null);
        }
        if (i11 == 3) {
            return new zzbhj();
        }
        if (i11 == 4) {
            return new zzbhi(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            this.zze = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbhj.class) {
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
}