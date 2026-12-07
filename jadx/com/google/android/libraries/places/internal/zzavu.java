package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzavu extends zzbdm implements zzbeu {
    private static final zzavu zzf;
    private static volatile zzbfb zzg;
    private String zzb = "";
    private String zze = "";

    static {
        zzavu zzavuVar = new zzavu();
        zzf = zzavuVar;
        zzbdm.zzbx(zzavu.class, zzavuVar);
    }

    private zzavu() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new zzavu();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzavt(bArr);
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
        synchronized (zzavu.class) {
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
}