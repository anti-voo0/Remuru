package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaft extends zzbdm implements zzbeu {
    private static final zzaft zzo;
    private static volatile zzbfb zzp;
    private int zzb;
    private long zze;
    private long zzf;
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzh = zzbdm.zzbE();
    private zzbdw zzi = zzbdm.zzbE();
    private zzbdw zzj = zzbdm.zzbE();
    private zzagc zzk;
    private zzagc zzl;
    private zzagc zzm;
    private zzagc zzn;

    static {
        zzaft zzaftVar = new zzaft();
        zzo = zzaftVar;
        zzbdm.zzbx(zzaft.class, zzaftVar);
    }

    private zzaft() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzo, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0004\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဉ\u0002\bဉ\u0003\tဉ\u0004\nဉ\u0005", new Object[]{"zzb", "zze", "zzf", "zzg", zzafv.class, "zzh", zzafv.class, "zzi", zzafv.class, "zzj", zzafv.class, "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzaft();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzafs(bArr);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzp;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaft.class) {
            try {
                zzbdhVar = zzp;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzo);
                    zzp = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}