package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazg extends zzbdm implements zzbeu {
    private static final zzazg zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private zzbhr zze;
    private zzbhr zzg;
    private zzbao zzi;
    private zzbhr zzj;
    private String zzf = "";
    private String zzh = "";

    static {
        zzazg zzazgVar = new zzazg();
        zzk = zzazgVar;
        zzbdm.zzbx(zzazg.class, zzazgVar);
    }

    private zzazg() {
    }

    public static zzazg zzg() {
        return zzk;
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
            return zzbdm.zzby(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004Ȉ\u0005Ȉ\u0006ဉ\u0003", new Object[]{"zzb", "zze", "zzg", "zzi", "zzf", "zzh", "zzj"});
        }
        if (i11 == 3) {
            return new zzazg();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazf(bArr);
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
        synchronized (zzazg.class) {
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

    public final zzbhr zzc() {
        zzbhr zzbhrVar = this.zze;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    public final String zzd() {
        return this.zzf;
    }

    public final boolean zze() {
        return (this.zzb & 8) != 0;
    }

    public final zzbhr zzf() {
        zzbhr zzbhrVar = this.zzj;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }
}