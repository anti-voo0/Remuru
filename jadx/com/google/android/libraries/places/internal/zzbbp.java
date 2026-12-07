package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbp extends zzbdm implements zzbeu {
    private static final zzbbp zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private zzbaj zze;
    private int zzf;
    private zzbcu zzg;
    private zzbcu zzh;
    private zzbcu zzi;
    private int zzj;

    static {
        zzbbp zzbbpVar = new zzbbp();
        zzk = zzbbpVar;
        zzbdm.zzbx(zzbbp.class, zzbbpVar);
    }

    private zzbbp() {
    }

    public static zzbbo zza() {
        return (zzbbo) zzk.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0003ဉ\u0003\u0004ဉ\u0004\u0005င\u0005\u0006ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzh", "zzi", "zzj", "zzg"});
        }
        if (i11 == 3) {
            return new zzbbp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbbo(bArr);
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
        synchronized (zzbbp.class) {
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

    final /* synthetic */ void zzc(zzbaj zzbajVar) {
        zzbajVar.getClass();
        this.zze = zzbajVar;
        this.zzb |= 1;
    }
}