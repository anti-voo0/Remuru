package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbg extends zzbdm implements zzbeu {
    private static final zzbbg zzf;
    private static volatile zzbfb zzg;
    private zzbdw zzb = zzbdm.zzbE();
    private zzbdw zze = zzbdm.zzbE();

    static {
        zzbbg zzbbgVar = new zzbbg();
        zzf = zzbbgVar;
        zzbdm.zzbx(zzbbg.class, zzbbgVar);
    }

    private zzbbg() {
    }

    public static zzbbg zzd() {
        return zzf;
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
            return zzbdm.zzby(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzb", zzbae.class, "zze", zzbay.class});
        }
        if (i11 == 3) {
            return new zzbbg();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbbf(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbbg.class) {
            try {
                zzbdhVar = zzg;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzf);
                    zzg = zzbdhVar;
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