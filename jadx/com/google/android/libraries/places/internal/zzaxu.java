package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaxu extends zzbdm implements zzbeu {
    private static final zzaxu zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private zzbdw zzf = zzbdm.zzbE();

    static {
        zzaxu zzaxuVar = new zzaxu();
        zzg = zzaxuVar;
        zzbdm.zzbx(zzaxu.class, zzaxuVar);
    }

    private zzaxu() {
    }

    public static zzaxu zzd() {
        return zzg;
    }

    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003\u001b", new Object[]{"zzb", "zze", zzaxr.class, "zzf", zzaxt.class});
        }
        if (i11 == 3) {
            return new zzaxu();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaxp(bArr);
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
        synchronized (zzaxu.class) {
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

    public final List zzc() {
        return this.zze;
    }
}