package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzawa extends zzbdm implements zzbeu {
    private static final zzawa zzf;
    private static volatile zzbfb zzg;
    private zzbdw zzb = zzbdm.zzbE();
    private zzbdw zze = zzbdm.zzbE();

    static {
        zzawa zzawaVar = new zzawa();
        zzf = zzawaVar;
        zzbdm.zzbx(zzawa.class, zzawaVar);
    }

    private zzawa() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzb", zzavz.class, "zze", zzavw.class});
        }
        if (i11 == 3) {
            return new zzawa();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzavx(bArr);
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
        synchronized (zzawa.class) {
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