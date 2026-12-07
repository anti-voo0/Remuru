package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazt extends zzbdm implements zzbeu {
    private static final zzazt zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private boolean zze;
    private int zzh;
    private zzbfs zzj;
    private zzbfs zzk;
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzi = zzbdm.zzbE();

    static {
        zzazt zzaztVar = new zzazt();
        zzl = zzaztVar;
        zzbdm.zzbx(zzazt.class, zzaztVar);
    }

    private zzazt() {
    }

    public static zzazt zzl() {
        return zzl;
    }

    public final boolean zza() {
        return (this.zzb & 1) != 0;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001ဇ\u0000\u0002\u001b\u0003Ț\u0004\f\u0005\u001b\u0006ဉ\u0001\u0007ဉ\u0002", new Object[]{"zzb", "zze", "zzf", zzazp.class, "zzg", "zzh", "zzi", zzazs.class, "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzazt();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazl(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzm;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzazt.class) {
            try {
                zzbdhVar = zzm;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzl);
                    zzm = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final boolean zzc() {
        return this.zze;
    }

    public final List zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }

    public final zzazq zzf() {
        zzazq zzazqVar;
        switch (this.zzh) {
            case 0:
                zzazqVar = zzazq.SECONDARY_HOURS_TYPE_UNSPECIFIED;
                break;
            case 1:
                zzazqVar = zzazq.DRIVE_THROUGH;
                break;
            case 2:
                zzazqVar = zzazq.HAPPY_HOUR;
                break;
            case 3:
                zzazqVar = zzazq.DELIVERY;
                break;
            case 4:
                zzazqVar = zzazq.TAKEOUT;
                break;
            case 5:
                zzazqVar = zzazq.KITCHEN;
                break;
            case 6:
                zzazqVar = zzazq.BREAKFAST;
                break;
            case 7:
                zzazqVar = zzazq.LUNCH;
                break;
            case 8:
                zzazqVar = zzazq.DINNER;
                break;
            case 9:
                zzazqVar = zzazq.BRUNCH;
                break;
            case 10:
                zzazqVar = zzazq.PICKUP;
                break;
            case 11:
                zzazqVar = zzazq.ACCESS;
                break;
            case 12:
                zzazqVar = zzazq.SENIOR_HOURS;
                break;
            case 13:
                zzazqVar = zzazq.ONLINE_SERVICE_HOURS;
                break;
            default:
                zzazqVar = null;
                break;
        }
        return zzazqVar == null ? zzazq.UNRECOGNIZED : zzazqVar;
    }

    public final List zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return (this.zzb & 2) != 0;
    }

    public final zzbfs zzi() {
        zzbfs zzbfsVar = this.zzj;
        return zzbfsVar == null ? zzbfs.zzg() : zzbfsVar;
    }

    public final boolean zzj() {
        return (this.zzb & 4) != 0;
    }

    public final zzbfs zzk() {
        zzbfs zzbfsVar = this.zzk;
        return zzbfsVar == null ? zzbfs.zzg() : zzbfsVar;
    }
}