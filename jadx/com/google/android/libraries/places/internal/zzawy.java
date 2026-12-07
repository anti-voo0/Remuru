package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzawy extends zzbdm implements zzbeu {
    private static final zzawy zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzbhp zze;
    private double zzf;

    static {
        zzawy zzawyVar = new zzawy();
        zzg = zzawyVar;
        zzbdm.zzbx(zzawy.class, zzawyVar);
    }

    private zzawy() {
    }

    public static zzawx zza() {
        return (zzawx) zzg.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0000", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzawy();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawx(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzawy.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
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

    final /* synthetic */ void zzd(double d10) {
        this.zzf = d10;
    }
}