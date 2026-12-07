package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabh extends zzbdm implements zzbeu {
    private static final zzabh zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private long zze;
    private zzbch zzf = zzbch.zzb;
    private int zzg;
    private long zzh;
    private long zzi;

    static {
        zzabh zzabhVar = new zzabh();
        zzj = zzabhVar;
        zzbdm.zzbx(zzabh.class, zzabhVar);
    }

    private zzabh() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဂ\u0000\u0002ည\u0001\u0003᠌\u0002\u0004ဂ\u0003\u0005ဂ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", zzb.zza(), "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzabh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzabg(bArr);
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
        synchronized (zzabh.class) {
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