package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzapo extends zzbdm implements zzbeu {
    private static final zzapo zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private int zze;
    private long zzf;
    private int zzg;

    static {
        zzapo zzapoVar = new zzapo();
        zzh = zzapoVar;
        zzbdm.zzbx(zzapo.class, zzapoVar);
    }

    private zzapo() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\b\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\b᠌\u0002", new Object[]{"zzb", "zze", zzapn.zza, "zzf", "zzg", zzako.zza});
        }
        if (i11 == 3) {
            return new zzapo();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapm(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzi;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzapo.class) {
            try {
                zzbdhVar = zzi;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzh);
                    zzi = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}