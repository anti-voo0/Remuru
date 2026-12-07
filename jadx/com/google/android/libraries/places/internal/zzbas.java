package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbas extends zzbdm implements zzbeu {
    private static final zzbas zzh;
    private static volatile zzbfb zzi;
    private boolean zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;

    static {
        zzbas zzbasVar = new zzbas();
        zzh = zzbasVar;
        zzbdm.zzbx(zzbas.class, zzbasVar);
    }

    private zzbas() {
    }

    public static zzbar zza() {
        return (zzbar) zzh.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\u0007\u0004\u0007", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzbas();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbar(bArr);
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
        synchronized (zzbas.class) {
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

    final /* synthetic */ void zzc(boolean z10) {
        this.zzb = z10;
    }

    final /* synthetic */ void zzd(boolean z10) {
        this.zze = z10;
    }

    final /* synthetic */ void zze(boolean z10) {
        this.zzf = z10;
    }

    final /* synthetic */ void zzf(boolean z10) {
        this.zzg = z10;
    }
}