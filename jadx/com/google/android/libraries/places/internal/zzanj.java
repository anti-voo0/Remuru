package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzanj extends zzbdm implements zzbeu {
    private static final zzanj zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzade zzf;
    private zzamk zzg;
    private byte zzh = 2;
    private String zze = "";

    static {
        zzanj zzanjVar = new zzanj();
        zzi = zzanjVar;
        zzbdm.zzbx(zzanj.class, zzanjVar);
    }

    private zzanj() {
    }

    public static zzani zza() {
        return (zzani) zzi.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzanj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzani(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            this.zzh = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzj;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzanj.class) {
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

    final /* synthetic */ void zzc(zzamk zzamkVar) {
        this.zzg = zzamkVar;
        this.zzb |= 4;
    }
}