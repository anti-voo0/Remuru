package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaoh extends zzbdm implements zzbeu {
    private static final zzaoh zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzaoh zzaohVar = new zzaoh();
        zzj = zzaohVar;
        zzbdm.zzbx(zzaoh.class, zzaohVar);
    }

    private zzaoh() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဋ\u0001\u0003ဋ\u0002\u0004ဋ\u0003\u0005᠌\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzakz.zza});
        }
        if (i11 == 3) {
            return new zzaoh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaog(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaoh.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}