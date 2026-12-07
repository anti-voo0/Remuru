package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqq extends zzbdm implements zzbeu {
    private static final zzaqq zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private int zze;
    private zzaqo zzf;
    private int zzg;

    static {
        zzaqq zzaqqVar = new zzaqq();
        zzh = zzaqqVar;
        zzbdm.zzbx(zzaqq.class, zzaqqVar);
    }

    private zzaqq() {
    }

    public static zzaqp zza() {
        return (zzaqp) zzh.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0003᠌\u0002", new Object[]{"zzb", "zze", zzarh.zza, "zzf", "zzg", zzaqr.zza});
        }
        if (i11 == 3) {
            return new zzaqq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaqp(bArr);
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
        synchronized (zzaqq.class) {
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

    final /* synthetic */ void zzc(zzaqo zzaqoVar) {
        zzaqoVar.getClass();
        this.zzf = zzaqoVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zze(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzg = i10 - 1;
        this.zzb |= 4;
    }
}