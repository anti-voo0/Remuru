package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqc extends zzbdm implements zzbeu {
    private static final zzaqc zzp;
    private static volatile zzbfb zzq;
    private int zzb;
    private int zze;
    private boolean zzg;
    private double zzh;
    private int zzi;
    private boolean zzk;
    private zzapl zzl;
    private zzaqa zzm;
    private zzaqq zzn;
    private boolean zzo;
    private String zzf = "";
    private zzbdu zzj = zzbdm.zzbB();

    static {
        zzaqc zzaqcVar = new zzaqc();
        zzp = zzaqcVar;
        zzbdm.zzbx(zzaqc.class, zzaqcVar);
    }

    private zzaqc() {
    }

    public static zzapy zza() {
        return (zzapy) zzp.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzp, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0001\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004က\u0003\u0005င\u0004\u0006'\u0007ဇ\u0005\bဉ\u0006\tဉ\u0007\nဉ\b\u000bဇ\t", new Object[]{"zzb", "zze", zzaqb.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i11 == 3) {
            return new zzaqc();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapy(bArr);
        }
        if (i11 == 5) {
            return zzp;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzq;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaqc.class) {
            try {
                zzbdhVar = zzq;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzp);
                    zzq = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(String str) {
        this.zzb |= 2;
        this.zzf = str;
    }

    final /* synthetic */ void zzd(boolean z10) {
        this.zzb |= 4;
        this.zzg = z10;
    }

    final /* synthetic */ void zze(double d10) {
        this.zzb |= 8;
        this.zzh = d10;
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzb |= 16;
        this.zzi = i10;
    }

    final /* synthetic */ void zzg(Iterable iterable) {
        zzbdu zzbduVar = this.zzj;
        if (!zzbduVar.zza()) {
            this.zzj = zzbdm.zzbC(zzbduVar);
        }
        zzbbu.zzbm(iterable, this.zzj);
    }

    final /* synthetic */ void zzh(boolean z10) {
        this.zzb |= 32;
        this.zzk = z10;
    }

    final /* synthetic */ void zzi(zzapl zzaplVar) {
        zzaplVar.getClass();
        this.zzl = zzaplVar;
        this.zzb |= 64;
    }

    final /* synthetic */ void zzj(zzaqa zzaqaVar) {
        zzaqaVar.getClass();
        this.zzm = zzaqaVar;
        this.zzb |= 128;
    }

    final /* synthetic */ void zzk(zzaqq zzaqqVar) {
        zzaqqVar.getClass();
        this.zzn = zzaqqVar;
        this.zzb |= 256;
    }

    final /* synthetic */ void zzl(boolean z10) {
        this.zzb |= 512;
        this.zzo = z10;
    }

    final /* synthetic */ void zzn(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }
}