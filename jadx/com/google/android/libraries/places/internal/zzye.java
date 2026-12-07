package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzye extends zzbdm implements zzbeu {
    private static final zzye zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzyi zze;
    private zzyg zzf;
    private zzya zzg;
    private zzxy zzh;

    static {
        zzye zzyeVar = new zzye();
        zzi = zzyeVar;
        zzbdm.zzbx(zzye.class, zzyeVar);
    }

    private zzye() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzye();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzyd(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzj;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzye.class) {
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
}