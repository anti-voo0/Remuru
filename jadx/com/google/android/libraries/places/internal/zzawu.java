package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzawu extends zzbdm implements zzbeu {
    private static final zzawu zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzawm zze;
    private zzawm zzf;

    static {
        zzawu zzawuVar = new zzawu();
        zzg = zzawuVar;
        zzbdm.zzbx(zzawu.class, zzawuVar);
    }

    private zzawu() {
    }

    public static zzawu zzd() {
        return zzg;
    }

    public final zzawm zza() {
        zzawm zzawmVar = this.zze;
        return zzawmVar == null ? zzawm.zzd() : zzawmVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzawu();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawt(bArr);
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
        synchronized (zzawu.class) {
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

    public final zzawm zzc() {
        zzawm zzawmVar = this.zzf;
        return zzawmVar == null ? zzawm.zzd() : zzawmVar;
    }
}