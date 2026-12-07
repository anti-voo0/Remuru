package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabb extends zzbdm implements zzbeu {
    private static final zzabb zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private double zze;
    private long zzf;
    private zzbch zzg;
    private zzbch zzh;
    private int zzi;
    private long zzj;

    static {
        zzabb zzabbVar = new zzabb();
        zzk = zzabbVar;
        zzbdm.zzbx(zzabb.class, zzabbVar);
    }

    private zzabb() {
        zzbch zzbchVar = zzbch.zzb;
        this.zzg = zzbchVar;
        this.zzh = zzbchVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001က\u0000\u0002ဂ\u0001\u0003ည\u0002\u0004ည\u0003\u0005᠌\u0004\u0006ဂ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzaaz.zza, "zzj"});
        }
        if (i11 == 3) {
            return new zzabb();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaba(bArr);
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
        synchronized (zzabb.class) {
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