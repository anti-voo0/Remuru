package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzafl extends zzbdm implements zzbeu {
    private static final zzafl zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private int zze;
    private long zzf;
    private int zzg;
    private long zzh;
    private long zzi;
    private long zzj;

    static {
        zzafl zzaflVar = new zzafl();
        zzk = zzaflVar;
        zzbdm.zzbx(zzafl.class, zzaflVar);
    }

    private zzafl() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001\u0003င\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzafl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzafk(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzl;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzafl.class) {
            try {
                zzbdhVar = zzl;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzk);
                    zzl = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}