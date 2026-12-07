package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaww extends zzbdm implements zzbeu {
    private static final zzaww zze;
    private static volatile zzbfb zzf;
    private zzbdw zzb = zzbdm.zzbE();

    static {
        zzaww zzawwVar = new zzaww();
        zze = zzawwVar;
        zzbdm.zzbx(zzaww.class, zzawwVar);
    }

    private zzaww() {
    }

    public static zzaww zzc() {
        return zze;
    }

    public final List zza() {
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
            return zzbdm.zzby(zze, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzb", zzawv.class});
        }
        if (i11 == 3) {
            return new zzaww();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawj(bArr);
        }
        if (i11 == 5) {
            return zze;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzf;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaww.class) {
            try {
                zzbdhVar = zzf;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zze);
                    zzf = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}