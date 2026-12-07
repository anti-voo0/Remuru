package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaze extends zzbdm implements zzbeu {
    private static final zzaze zzk;
    private static volatile zzbfb zzl;
    private int zzb;
    private zzaxa zze;
    private zzaxa zzf;
    private zzaxa zzg;
    private zzaxa zzh;
    private String zzi = "";
    private zzbhr zzj;

    static {
        zzaze zzazeVar = new zzaze();
        zzk = zzazeVar;
        zzbdm.zzbx(zzaze.class, zzazeVar);
    }

    private zzaze() {
    }

    public static zzaze zzk() {
        return zzk;
    }

    public final zzaxa zza() {
        zzaxa zzaxaVar = this.zze;
        return zzaxaVar == null ? zzaxa.zzd() : zzaxaVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzk, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005Ȉ\u0006ဉ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzaze();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazd(bArr);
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
        synchronized (zzaze.class) {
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

    public final boolean zzc() {
        return (this.zzb & 2) != 0;
    }

    public final zzaxa zzd() {
        zzaxa zzaxaVar = this.zzf;
        return zzaxaVar == null ? zzaxa.zzd() : zzaxaVar;
    }

    public final boolean zze() {
        return (this.zzb & 4) != 0;
    }

    public final zzaxa zzf() {
        zzaxa zzaxaVar = this.zzg;
        return zzaxaVar == null ? zzaxa.zzd() : zzaxaVar;
    }

    public final boolean zzg() {
        return (this.zzb & 8) != 0;
    }

    public final zzaxa zzh() {
        zzaxa zzaxaVar = this.zzh;
        return zzaxaVar == null ? zzaxa.zzd() : zzaxaVar;
    }

    public final String zzi() {
        return this.zzi;
    }

    public final zzbhr zzj() {
        zzbhr zzbhrVar = this.zzj;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }
}