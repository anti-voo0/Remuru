package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbau extends zzbdm implements zzbeu {
    private static final zzbau zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzbhp zze;
    private int zzf;
    private zzbas zzg;
    private int zzh;

    static {
        zzbau zzbauVar = new zzbau();
        zzi = zzbauVar;
        zzbdm.zzbx(zzbau.class, zzbauVar);
    }

    private zzbau() {
    }

    public static zzbat zza() {
        return (zzbat) zzi.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\f\u0003ဉ\u0001\u0004\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzbau();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbat(bArr);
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
        synchronized (zzbau.class) {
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

    final /* synthetic */ void zzc(zzbhp zzbhpVar) {
        zzbhpVar.getClass();
        this.zze = zzbhpVar;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzd(zzbas zzbasVar) {
        zzbasVar.getClass();
        this.zzg = zzbasVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzf = i10 - 2;
    }

    final /* synthetic */ void zzg(int i10) {
        this.zzh = i10 - 2;
    }
}