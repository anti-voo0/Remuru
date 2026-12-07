package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbhp extends zzbdm implements zzbeu {
    private static final zzbhp zzf;
    private static volatile zzbfb zzg;
    private double zzb;
    private double zze;

    static {
        zzbhp zzbhpVar = new zzbhp();
        zzf = zzbhpVar;
        zzbdm.zzbx(zzbhp.class, zzbhpVar);
    }

    private zzbhp() {
    }

    public static zzbho zzf() {
        return (zzbho) zzf.zzbt();
    }

    public static zzbhp zzg() {
        return zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new zzbhp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbho(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbhp.class) {
            try {
                zzbdhVar = zzg;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzf);
                    zzg = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final double zzc() {
        return this.zzb;
    }

    public final double zze() {
        return this.zze;
    }

    final /* synthetic */ void zzh(double d10) {
        this.zzb = d10;
    }

    final /* synthetic */ void zzi(double d10) {
        this.zze = d10;
    }
}