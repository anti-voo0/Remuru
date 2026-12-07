package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazk extends zzbdm implements zzbeu {
    private static final zzazk zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzaxa zze;
    private zzaxa zzf;
    private String zzg = "";
    private zzbhr zzh;

    static {
        zzazk zzazkVar = new zzazk();
        zzi = zzazkVar;
        zzbdm.zzbx(zzazk.class, zzazkVar);
    }

    private zzazk() {
    }

    public static zzazk zzh() {
        return zzi;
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
            return zzbdm.zzby(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004ဉ\u0002", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzazk();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazj(bArr);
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
        synchronized (zzazk.class) {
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

    public final zzaxa zzc() {
        zzaxa zzaxaVar = this.zze;
        return zzaxaVar == null ? zzaxa.zzd() : zzaxaVar;
    }

    public final boolean zzd() {
        return (this.zzb & 2) != 0;
    }

    public final zzaxa zze() {
        zzaxa zzaxaVar = this.zzf;
        return zzaxaVar == null ? zzaxa.zzd() : zzaxaVar;
    }

    public final String zzf() {
        return this.zzg;
    }

    public final zzbhr zzg() {
        zzbhr zzbhrVar = this.zzh;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }
}