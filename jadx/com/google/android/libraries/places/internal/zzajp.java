package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajp extends zzbdm implements zzbeu {
    private static final zzajp zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;

    static {
        zzajp zzajpVar = new zzajp();
        zzl = zzajpVar;
        zzbdm.zzbx(zzajp.class, zzajpVar);
    }

    private zzajp() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003\u0005င\u0004\u0006င\u0005\u0007င\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzajp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzajo(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzm;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzajp.class) {
            try {
                zzbdhVar = zzm;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzl);
                    zzm = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}