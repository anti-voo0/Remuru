package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzard extends zzbdm implements zzbeu {
    private static final zzard zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;

    static {
        zzard zzardVar = new zzard();
        zzh = zzardVar;
        zzbdm.zzbx(zzard.class, zzardVar);
    }

    private zzard() {
    }

    public static zzarc zza() {
        return (zzarc) zzh.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzard();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzarc(bArr);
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
        synchronized (zzard.class) {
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

    final /* synthetic */ void zzc(int i10) {
        this.zzb |= 1;
        this.zze = i10;
    }

    final /* synthetic */ void zzd(int i10) {
        this.zzb |= 2;
        this.zzf = i10;
    }

    final /* synthetic */ void zze(int i10) {
        this.zzb |= 4;
        this.zzg = i10;
    }
}