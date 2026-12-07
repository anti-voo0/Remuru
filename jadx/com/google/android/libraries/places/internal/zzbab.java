package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbab extends zzbdm implements zzbeu {
    private static final zzbab zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzbhr zze;
    private zzbhr zzg;
    private String zzf = "";
    private String zzh = "";

    static {
        zzbab zzbabVar = new zzbab();
        zzi = zzbabVar;
        zzbdm.zzbx(zzbab.class, zzbabVar);
    }

    private zzbab() {
    }

    public static zzbab zzf() {
        return zzi;
    }

    public final zzbhr zza() {
        zzbhr zzbhrVar = this.zze;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ\u0003ဉ\u0001\u0004Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzbab();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbaa(bArr);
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
        synchronized (zzbab.class) {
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

    public final String zzc() {
        return this.zzf;
    }

    public final zzbhr zzd() {
        zzbhr zzbhrVar = this.zzg;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final String zze() {
        return this.zzh;
    }
}