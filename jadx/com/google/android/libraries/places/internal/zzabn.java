package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabn extends zzbdm implements zzbeu {
    private static final zzabn zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private long zze;
    private zzbch zzf;
    private double zzg;
    private zzbch zzh;
    private double zzi;
    private zzbch zzj;

    static {
        zzabn zzabnVar = new zzabn();
        zzk = zzabnVar;
        zzbdm.zzbx(zzabn.class, zzabnVar);
    }

    private zzabn() {
        zzbch zzbchVar = zzbch.zzb;
        this.zzf = zzbchVar;
        this.zzh = zzbchVar;
        this.zzj = zzbchVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ည\u0001\u0003က\u0002\u0004ည\u0003\u0005က\u0004\u0006ည\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzabn();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzabm(bArr);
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
        synchronized (zzabn.class) {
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