package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzapr extends zzbdm implements zzbeu {
    private static final zzapr zzB;
    private static volatile zzbfb zzC;
    private int zzb;
    private int zze;
    private zzamk zzh;
    private zzaqi zzi;
    private zzaon zzj;
    private zzanh zzk;
    private zzaol zzl;
    private zzanj zzm;
    private zzaoj zzn;
    private zzaqk zzo;
    private zzaqk zzp;
    private zzaop zzq;
    private zzanx zzr;
    private zzapt zzs;
    private zzapv zzt;
    private zzapg zzu;
    private zzaou zzv;
    private zzapx zzw;
    private zzaqc zzx;
    private zzaqf zzy;
    private zzaol zzz;
    private byte zzA = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        zzapr zzaprVar = new zzapr();
        zzB = zzaprVar;
        zzbdm.zzbx(zzapr.class, zzaprVar);
    }

    private zzapr() {
    }

    public static zzapp zza() {
        return (zzapp) zzB.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzB, "\u0001\u0016\u0000\u0001\u0001\u0016\u0016\u0000\u0000\u0004\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003\u0005ᐉ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bဉ\u0007\tᐉ\b\nဉ\t\u000bဉ\u000b\fဉ\n\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012\u0014ဉ\u0013\u0015ဉ\u0014\u0016ဉ\u0015", new Object[]{"zzb", "zze", zzapq.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzp", "zzo", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz"});
        }
        if (i11 == 3) {
            return new zzapr();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapp(bArr);
        }
        if (i11 == 5) {
            return zzB;
        }
        if (i11 != 6) {
            this.zzA = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzC;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzapr.class) {
            try {
                zzbdhVar = zzC;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzB);
                    zzC = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb |= 2;
        this.zzf = str;
    }

    final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zzb |= 4;
        this.zzg = str;
    }

    final /* synthetic */ void zze(zzaol zzaolVar) {
        zzaolVar.getClass();
        this.zzl = zzaolVar;
        this.zzb |= 128;
    }

    final /* synthetic */ void zzf(zzanj zzanjVar) {
        zzanjVar.getClass();
        this.zzm = zzanjVar;
        this.zzb |= 256;
    }

    final /* synthetic */ void zzg(zzaqc zzaqcVar) {
        zzaqcVar.getClass();
        this.zzx = zzaqcVar;
        this.zzb |= 524288;
    }

    final /* synthetic */ void zzh(zzaqf zzaqfVar) {
        zzaqfVar.getClass();
        this.zzy = zzaqfVar;
        this.zzb |= 1048576;
    }

    final /* synthetic */ void zzi(zzaol zzaolVar) {
        zzaolVar.getClass();
        this.zzz = zzaolVar;
        this.zzb |= 2097152;
    }

    final /* synthetic */ void zzk(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }
}