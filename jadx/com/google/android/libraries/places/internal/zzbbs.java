package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbs extends zzbdm implements zzbeu {
    private static final zzbbs zzi;
    private static volatile zzbfb zzj;
    private zzbdw zzb = zzbdm.zzbE();
    private zzbdw zze = zzbdm.zzbE();
    private zzbdw zzf = zzbdm.zzbE();
    private String zzg = "";
    private String zzh = "";

    static {
        zzbbs zzbbsVar = new zzbbs();
        zzi = zzbbsVar;
        zzbdm.zzbx(zzbbs.class, zzbbsVar);
    }

    private zzbbs() {
    }

    public static zzbbs zzd() {
        return zzi;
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
            return zzbdm.zzby(zzi, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0003\u0000\u0001\u001b\u0002\u001b\u0003\u001b\u0004Ȉ\u0005Ȉ", new Object[]{"zzb", zzbae.class, "zze", zzbay.class, "zzf", zzaxo.class, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzbbs();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbbr(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzj;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbbs.class) {
            try {
                zzbdhVar = zzj;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzi);
                    zzj = zzbdhVar;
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