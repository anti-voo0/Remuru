package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzawo extends zzbdm implements zzbeu {
    private static final zzawo zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private zzawm zzg;
    private zzawu zzh;
    private int zzj;
    private String zze = "";
    private String zzf = "";
    private zzbdw zzi = zzbdm.zzbE();

    static {
        zzawo zzawoVar = new zzawo();
        zzk = zzawoVar;
        zzbdm.zzbx(zzawo.class, zzawoVar);
    }

    private zzawo() {
    }

    public static zzawo zzg() {
        return zzk;
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004ဉ\u0001\u0005Ț\u0006\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzawo();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawn(bArr);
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
        synchronized (zzawo.class) {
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

    public final zzawm zzc() {
        zzawm zzawmVar = this.zzg;
        return zzawmVar == null ? zzawm.zzd() : zzawmVar;
    }

    public final zzawu zzd() {
        zzawu zzawuVar = this.zzh;
        return zzawuVar == null ? zzawu.zzd() : zzawuVar;
    }

    public final List zze() {
        return this.zzi;
    }

    public final int zzf() {
        return this.zzj;
    }
}