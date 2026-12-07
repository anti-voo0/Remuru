package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbaq extends zzbdm implements zzbeu {
    private static final zzbaq zzo;
    private static volatile zzbfb zzp;
    private int zzb;
    private zzbhr zzg;
    private zzbhr zzh;
    private double zzi;
    private zzawc zzj;
    private zzbfs zzk;
    private zzbhn zzn;
    private String zze = "";
    private String zzf = "";
    private String zzl = "";
    private String zzm = "";

    static {
        zzbaq zzbaqVar = new zzbaq();
        zzo = zzbaqVar;
        zzbdm.zzbx(zzbaq.class, zzbaqVar);
    }

    private zzbaq() {
    }

    public final String zza() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzo, "\u0000\n\u0000\u0001\u0001\u0011\n\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0007\u0000\tဉ\u0000\fဉ\u0001\rဉ\u0002\u000eဉ\u0003\u000fȈ\u0010Ȉ\u0011ဉ\u0004", new Object[]{"zzb", "zze", "zzf", "zzi", "zzg", "zzh", "zzj", "zzk", "zzl", "zzm", "zzn"});
        }
        if (i11 == 3) {
            return new zzbaq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbap(bArr);
        }
        if (i11 == 5) {
            return zzo;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzp;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbaq.class) {
            try {
                zzbdhVar = zzp;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzo);
                    zzp = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final boolean zzc() {
        return (this.zzb & 1) != 0;
    }

    public final zzbhr zzd() {
        zzbhr zzbhrVar = this.zzg;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final boolean zze() {
        return (this.zzb & 2) != 0;
    }

    public final zzbhr zzf() {
        zzbhr zzbhrVar = this.zzh;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final double zzg() {
        return this.zzi;
    }

    public final boolean zzh() {
        return (this.zzb & 4) != 0;
    }

    public final zzawc zzi() {
        zzawc zzawcVar = this.zzj;
        return zzawcVar == null ? zzawc.zze() : zzawcVar;
    }

    public final boolean zzj() {
        return (this.zzb & 8) != 0;
    }

    public final zzbfs zzk() {
        zzbfs zzbfsVar = this.zzk;
        return zzbfsVar == null ? zzbfs.zzg() : zzbfsVar;
    }

    public final String zzl() {
        return this.zzl;
    }

    public final boolean zzm() {
        return (this.zzb & 16) != 0;
    }

    public final zzbhn zzn() {
        zzbhn zzbhnVar = this.zzn;
        return zzbhnVar == null ? zzbhn.zzg() : zzbhnVar;
    }
}