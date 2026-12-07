package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzakl extends zzbdm implements zzbeu {
    private static final zzakl zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private int zze;
    private zzaki zzf;
    private zzaki zzg;
    private int zzh;
    private zzakn zzi;
    private zzajf zzj;

    static {
        zzakl zzaklVar = new zzakl();
        zzk = zzaklVar;
        zzbdm.zzbx(zzakl.class, zzaklVar);
    }

    private zzakl() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004᠌\u0003\u0005ဉ\u0004\u0006ဉ\u0005", new Object[]{"zzb", "zze", zzakj.zza, "zzf", "zzg", "zzh", zzakk.zza, "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzakl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzakf(bArr);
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
        synchronized (zzakl.class) {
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