package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazo extends zzbdm implements zzbeu {
    private static final zzazo zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private zzbhn zzh;
    private boolean zzi;

    static {
        zzazo zzazoVar = new zzazo();
        zzj = zzazoVar;
        zzbdm.zzbx(zzazo.class, zzazoVar);
    }

    private zzazo() {
    }

    public static zzazo zzh() {
        return zzj;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0000\u0005\u0000\u0001\u0001\u0006\u0005\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0005\u0007\u0006ဉ\u0003", new Object[]{"zzb", "zze", "zzf", "zzg", "zzi", "zzh"});
        }
        if (i11 == 3) {
            return new zzazo();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazn(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzazo.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final int zzc() {
        return this.zzf;
    }

    public final int zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return (this.zzb & 8) != 0;
    }

    public final zzbhn zzf() {
        zzbhn zzbhnVar = this.zzh;
        return zzbhnVar == null ? zzbhn.zzg() : zzbhnVar;
    }

    public final boolean zzg() {
        return this.zzi;
    }
}