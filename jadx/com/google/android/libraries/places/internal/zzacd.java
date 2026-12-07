package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacd extends zzbdm implements zzbeu {
    private static final zzacd zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzacd zzacdVar = new zzacd();
        zzg = zzacdVar;
        zzbdm.zzbx(zzacd.class, zzacdVar);
    }

    private zzacd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001", new Object[]{"zzb", "zze", "zzf", zzacc.zza});
        }
        if (i11 == 3) {
            return new zzacd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzacb(bArr);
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
        synchronized (zzacd.class) {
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
}