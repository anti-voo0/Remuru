package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzawi extends zzbdm implements zzbeu {
    private static final zzawi zzq;
    private static volatile zzbfb zzr;
    private int zzb;
    private zzawf zzf;
    private zzawh zzg;
    private zzbhp zzl;
    private int zzm;
    private boolean zzn;
    private boolean zzp;
    private String zze = "";
    private zzbdw zzh = zzbdm.zzbE();
    private zzbdw zzi = zzbdm.zzbE();
    private String zzj = "";
    private String zzk = "";
    private String zzo = "";

    static {
        zzawi zzawiVar = new zzawi();
        zzq = zzawiVar;
        zzbdm.zzbx(zzawi.class, zzawiVar);
    }

    private zzawi() {
    }

    public static zzawd zza() {
        return (zzawd) zzq.zzbt();
    }

    public static zzawi zzc() {
        return zzq;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzq, "\u0000\f\u0000\u0001\u0001\f\f\u0000\u0002\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ț\u0005Ț\u0006Ȉ\u0007Ȉ\bဉ\u0002\t\u0004\n\u0007\u000bȈ\f\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new zzawi();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawd(bArr);
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzr;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzawi.class) {
            try {
                zzbdhVar = zzr;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzq);
                    zzr = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzd(String str) {
        str.getClass();
        this.zze = str;
    }

    final /* synthetic */ void zze(zzawf zzawfVar) {
        zzawfVar.getClass();
        this.zzf = zzawfVar;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzf(zzawh zzawhVar) {
        zzawhVar.getClass();
        this.zzg = zzawhVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zzg(String str) {
        str.getClass();
        zzbdw zzbdwVar = this.zzh;
        if (!zzbdwVar.zza()) {
            this.zzh = zzbdm.zzbF(zzbdwVar);
        }
        this.zzh.add(str);
    }

    final /* synthetic */ void zzh(String str) {
        str.getClass();
        zzbdw zzbdwVar = this.zzi;
        if (!zzbdwVar.zza()) {
            this.zzi = zzbdm.zzbF(zzbdwVar);
        }
        this.zzi.add(str);
    }

    final /* synthetic */ void zzi(String str) {
        str.getClass();
        this.zzj = str;
    }

    final /* synthetic */ void zzj(String str) {
        this.zzk = str;
    }

    final /* synthetic */ void zzk(zzbhp zzbhpVar) {
        zzbhpVar.getClass();
        this.zzl = zzbhpVar;
        this.zzb |= 4;
    }

    final /* synthetic */ void zzl(int i10) {
        this.zzm = i10;
    }

    final /* synthetic */ void zzm(String str) {
        str.getClass();
        this.zzo = str;
    }

    final /* synthetic */ void zzn(boolean z10) {
        this.zzp = true;
    }
}