package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzazp extends zzbdm implements zzbeu {
    private static final zzazp zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private zzazo zze;
    private zzazo zzf;

    static {
        zzazp zzazpVar = new zzazp();
        zzg = zzazpVar;
        zzbdm.zzbx(zzazp.class, zzazpVar);
    }

    private zzazp() {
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
            return zzbdm.zzby(zzg, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzazp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzazm(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzazp.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final zzazo zzc() {
        zzazo zzazoVar = this.zze;
        return zzazoVar == null ? zzazo.zzh() : zzazoVar;
    }

    public final boolean zzd() {
        return (this.zzb & 2) != 0;
    }

    public final zzazo zze() {
        zzazo zzazoVar = this.zzf;
        return zzazoVar == null ? zzazo.zzh() : zzazoVar;
    }
}