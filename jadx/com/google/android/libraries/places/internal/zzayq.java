package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayq extends zzbdm implements zzbeu {
    private static final zzayq zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private zzbhr zze;
    private zzbhr zzf;
    private zzbao zzg;
    private zzbdw zzh = zzbdm.zzbE();
    private String zzi = "";

    static {
        zzayq zzayqVar = new zzayq();
        zzj = zzayqVar;
        zzbdm.zzbx(zzayq.class, zzayqVar);
    }

    private zzayq() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0002\u0003ဉ\u0001\u0004\u001b\u0005Ȉ", new Object[]{"zzb", "zze", "zzg", "zzf", "zzh", zzaxa.class, "zzi"});
        }
        if (i11 == 3) {
            return new zzayq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayp(bArr);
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
        synchronized (zzayq.class) {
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