package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzavl extends zzbdm implements zzbeu {
    private static final zzavl zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbdw zze = zzbdm.zzbE();
    private zzavu zzf;

    static {
        zzavl zzavlVar = new zzavl();
        zzg = zzavlVar;
        zzbdm.zzbx(zzavl.class, zzavlVar);
    }

    private zzavl() {
    }

    public static zzavl zzc() {
        return zzg;
    }

    public final List zza() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzb", "zze", zzavp.class, "zzf"});
        }
        if (i11 == 3) {
            return new zzavl();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzavk(bArr);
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
        synchronized (zzavl.class) {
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