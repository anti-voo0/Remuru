package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzavp extends zzbdm implements zzbeu {
    private static final zzavp zzq;
    private static volatile zzbfb zzr;
    private int zzb;
    private zzbhp zzg;
    private int zzh;
    private zzatw zzi;
    private zzatw zzj;
    private zzbhv zzl;
    private zzavu zzp;
    private String zze = "";
    private String zzf = "";
    private String zzk = "";
    private zzbdw zzm = zzbdm.zzbE();
    private zzbdw zzn = zzbdm.zzbE();
    private zzbdw zzo = zzbdm.zzbE();

    static {
        zzavp zzavpVar = new zzavp();
        zzq = zzavpVar;
        zzbdm.zzbx(zzavp.class, zzavpVar);
    }

    private zzavp() {
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzq, "\u0000\f\u0000\u0001\u0001\r\f\u0000\u0003\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000\u0004\f\u0005ဉ\u0001\u0006ဉ\u0002\u0007Ȉ\bဉ\u0003\t\u001b\u000b\u001b\fȚ\rဉ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzavn.class, "zzn", zzbhr.class, "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new zzavp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzavo(bArr);
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzr;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzavp.class) {
            try {
                zzbdhVar = zzr;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzq);
                    zzr = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final List zzc() {
        return this.zzo;
    }
}