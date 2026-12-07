package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalv extends zzbdm implements zzbeu {
    private static final zzalv zzt;
    private static volatile zzbfb zzu;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzalj zzj;
    private zzalc zzk;
    private zzaky zzl;
    private zzaqt zzm;
    private zzale zzn;
    private zzalh zzo;
    private zzaqv zzp;
    private zzard zzq;
    private zzaqz zzr;
    private int zzs;

    static {
        zzalv zzalvVar = new zzalv();
        zzt = zzalvVar;
        zzbdm.zzbx(zzalv.class, zzalvVar);
    }

    private zzalv() {
    }

    public static zzalq zza() {
        return (zzalq) zzt.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzt, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003င\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000f᠌\u000e", new Object[]{"zzb", "zze", zzals.zza, "zzf", zzalu.zza, "zzg", "zzh", zzalr.zza, "zzi", zzalp.zza, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", zzalt.zza});
        }
        if (i11 == 3) {
            return new zzalv();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzalq(bArr);
        }
        if (i11 == 5) {
            return zzt;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzu;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzalv.class) {
            try {
                zzbdhVar = zzu;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzt);
                    zzu = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(int i10) {
        this.zzb |= 4;
        this.zzg = i10;
    }

    final /* synthetic */ void zzd(zzalj zzaljVar) {
        zzaljVar.getClass();
        this.zzj = zzaljVar;
        this.zzb |= 32;
    }

    final /* synthetic */ void zze(zzaky zzakyVar) {
        zzakyVar.getClass();
        this.zzl = zzakyVar;
        this.zzb |= 128;
    }

    final /* synthetic */ void zzf(zzale zzaleVar) {
        zzaleVar.getClass();
        this.zzn = zzaleVar;
        this.zzb |= 512;
    }

    final /* synthetic */ void zzg(zzard zzardVar) {
        zzardVar.getClass();
        this.zzq = zzardVar;
        this.zzb |= 4096;
    }

    final /* synthetic */ void zzi(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzj(int i10) {
        this.zzf = i10 - 1;
        this.zzb |= 2;
    }
}