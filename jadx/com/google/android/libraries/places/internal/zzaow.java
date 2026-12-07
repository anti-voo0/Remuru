package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaow extends zzbdm implements zzbeu {
    private static final zzaow zzj;
    private static volatile zzbfb zzk;
    private int zzb;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;

    static {
        zzaow zzaowVar = new zzaow();
        zzj = zzaowVar;
        zzbdm.zzbx(zzaow.class, zzaowVar);
    }

    private zzaow() {
    }

    public static zzaov zzg() {
        return (zzaov) zzj.zzbt();
    }

    public final boolean zza() {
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
            return zzbdm.zzby(zzj, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzaow();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaov(bArr);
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
        synchronized (zzaow.class) {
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

    public final boolean zzc() {
        return this.zzf;
    }

    public final boolean zzd() {
        return this.zzg;
    }

    public final boolean zze() {
        return this.zzh;
    }

    public final boolean zzf() {
        return this.zzi;
    }

    final /* synthetic */ void zzh(boolean z10) {
        this.zzb |= 1;
        this.zze = z10;
    }

    final /* synthetic */ void zzi(boolean z10) {
        this.zzb |= 2;
        this.zzf = z10;
    }

    final /* synthetic */ void zzj(boolean z10) {
        this.zzb |= 4;
        this.zzg = z10;
    }

    final /* synthetic */ void zzk(boolean z10) {
        this.zzb |= 8;
        this.zzh = z10;
    }

    final /* synthetic */ void zzl(boolean z10) {
        this.zzb |= 16;
        this.zzi = z10;
    }
}