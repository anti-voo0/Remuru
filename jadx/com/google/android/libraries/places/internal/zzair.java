package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzair extends zzbdm implements zzbeu {
    private static final zzair zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private int zze;
    private boolean zzf;
    private long zzg;

    static {
        zzair zzairVar = new zzair();
        zzh = zzairVar;
        zzbdm.zzbx(zzair.class, zzairVar);
    }

    private zzair() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zze", zzaiq.zza, "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzair();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaip(bArr);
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
        synchronized (zzair.class) {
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