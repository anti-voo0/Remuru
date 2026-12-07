package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaxr extends zzbdm implements zzbeu {
    private static final zzaxr zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private int zze;
    private double zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzbfs zzj;

    static {
        zzaxr zzaxrVar = new zzaxr();
        zzk = zzaxrVar;
        zzbdm.zzbx(zzaxr.class, zzaxrVar);
    }

    private zzaxr() {
    }

    public final zzaxv zza() {
        zzaxv zzaxvVar;
        switch (this.zze) {
            case 0:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_OTHER;
                break;
            case 2:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_J1772;
                break;
            case 3:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_TYPE_2;
                break;
            case 4:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_CHADEMO;
                break;
            case 5:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_CCS_COMBO_1;
                break;
            case 6:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_CCS_COMBO_2;
                break;
            case 7:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_TESLA;
                break;
            case 8:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T;
                break;
            case 9:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET;
                break;
            case 10:
                zzaxvVar = zzaxv.EV_CONNECTOR_TYPE_NACS;
                break;
            default:
                zzaxvVar = null;
                break;
        }
        return zzaxvVar == null ? zzaxv.UNRECOGNIZED : zzaxvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\f\u0002\u0000\u0003\u0004\u0004င\u0000\u0005င\u0001\u0006ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzaxr();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaxq(bArr);
        }
        if (i11 == 5) {
            return zzk;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzl;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaxr.class) {
            try {
                zzbdhVar = zzl;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzk);
                    zzl = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final double zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return (this.zzb & 1) != 0;
    }

    public final int zzf() {
        return this.zzh;
    }

    public final boolean zzg() {
        return (this.zzb & 2) != 0;
    }

    public final int zzh() {
        return this.zzi;
    }

    public final boolean zzi() {
        return (this.zzb & 4) != 0;
    }

    public final zzbfs zzj() {
        zzbfs zzbfsVar = this.zzj;
        return zzbfsVar == null ? zzbfs.zzg() : zzbfsVar;
    }
}