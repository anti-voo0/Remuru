package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaxz extends zzbdm implements zzbeu {
    private static final zzaxz zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private int zze;
    private zzbht zzf;
    private zzbfs zzg;

    static {
        zzaxz zzaxzVar = new zzaxz();
        zzh = zzaxzVar;
        zzbdm.zzbx(zzaxz.class, zzaxzVar);
    }

    private zzaxz() {
    }

    public final zzaxy zza() {
        zzaxy zzaxyVar;
        switch (this.zze) {
            case 0:
                zzaxyVar = zzaxy.FUEL_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzaxyVar = zzaxy.DIESEL;
                break;
            case 2:
                zzaxyVar = zzaxy.REGULAR_UNLEADED;
                break;
            case 3:
                zzaxyVar = zzaxy.MIDGRADE;
                break;
            case 4:
                zzaxyVar = zzaxy.PREMIUM;
                break;
            case 5:
                zzaxyVar = zzaxy.SP91;
                break;
            case 6:
                zzaxyVar = zzaxy.SP91_E10;
                break;
            case 7:
                zzaxyVar = zzaxy.SP92;
                break;
            case 8:
                zzaxyVar = zzaxy.SP95;
                break;
            case 9:
                zzaxyVar = zzaxy.SP95_E10;
                break;
            case 10:
                zzaxyVar = zzaxy.SP98;
                break;
            case 11:
                zzaxyVar = zzaxy.SP99;
                break;
            case 12:
                zzaxyVar = zzaxy.SP100;
                break;
            case 13:
                zzaxyVar = zzaxy.LPG;
                break;
            case 14:
                zzaxyVar = zzaxy.E80;
                break;
            case 15:
                zzaxyVar = zzaxy.E85;
                break;
            case 16:
                zzaxyVar = zzaxy.METHANE;
                break;
            case 17:
                zzaxyVar = zzaxy.BIO_DIESEL;
                break;
            case 18:
                zzaxyVar = zzaxy.TRUCK_DIESEL;
                break;
            case 19:
                zzaxyVar = zzaxy.DIESEL_PLUS;
                break;
            case 20:
                zzaxyVar = zzaxy.E100;
                break;
            default:
                zzaxyVar = null;
                break;
        }
        return zzaxyVar == null ? zzaxy.UNRECOGNIZED : zzaxyVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaxz();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaxx(bArr);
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
        synchronized (zzaxz.class) {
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

    public final zzbht zzc() {
        zzbht zzbhtVar = this.zzf;
        return zzbhtVar == null ? zzbht.zzg() : zzbhtVar;
    }

    public final zzbfs zzd() {
        zzbfs zzbfsVar = this.zzg;
        return zzbfsVar == null ? zzbfs.zzg() : zzbfsVar;
    }
}