package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadg extends zzbdm implements zzbeu {
    private static final zzadg zzr;
    private static volatile zzbfb zzs;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private int zzq;

    static {
        zzadg zzadgVar = new zzadg();
        zzr = zzadgVar;
        zzbdm.zzbx(zzadg.class, zzadgVar);
    }

    private zzadg() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzr, "\u0001\r\u0000\u0001\u0001\r\r\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဋ\u0003\u0005ဋ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\tဋ\b\nဋ\t\u000bဋ\n\fဋ\u000b\rဋ\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq"});
        }
        if (i11 == 3) {
            return new zzadg();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzadf(bArr);
        }
        if (i11 == 5) {
            return zzr;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzs;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzadg.class) {
            try {
                zzbdhVar = zzs;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzr);
                    zzs = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}