package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaim extends zzbdm implements zzbeu {
    private static final zzaim zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzaim zzaimVar = new zzaim();
        zzh = zzaimVar;
        zzbdm.zzbx(zzaim.class, zzaimVar);
    }

    private zzaim() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", zzaij.zza, "zzf", zzail.zza, "zzg", zzaik.zza});
        }
        if (i11 == 3) {
            return new zzaim();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaii(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzi;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaim.class) {
            try {
                zzbdhVar = zzi;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzh);
                    zzi = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}