package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbe extends zzbdm implements zzbeu {
    private static final zzbbe zzs;
    private static volatile zzbfb zzt;
    private int zzb;
    private int zzk;
    private zzbbd zzl;
    private int zzm;
    private zzbau zzn;
    private boolean zzo;
    private double zzp;
    private boolean zzr;
    private String zze = "";
    private String zzf = "";
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzh = zzbdm.zzbE();
    private zzbdw zzi = zzbdm.zzbE();
    private zzbdw zzj = zzbdm.zzbE();
    private zzbdu zzq = zzbdm.zzbB();

    static {
        zzbbe zzbbeVar = new zzbbe();
        zzs = zzbbeVar;
        zzbdm.zzbx(zzbbe.class, zzbbeVar);
    }

    private zzbbe() {
    }

    public static zzbaz zza() {
        return (zzbaz) zzs.zzbt();
    }

    public static zzbbe zzc() {
        return zzs;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzs, "\u0000\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0005\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ț\u0005Ț\u0006Ț\u0007\u0004\bဉ\u0000\t\f\nဉ\u0001\u000b\u0007\f\u0000\r,\u000e\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new zzbbe();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbaz(bArr);
        }
        if (i11 == 5) {
            return zzs;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzt;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbbe.class) {
            try {
                zzbdhVar = zzt;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzs);
                    zzt = zzbdhVar;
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

    final /* synthetic */ void zze(String str) {
        this.zzf = str;
    }

    final /* synthetic */ void zzf(Iterable iterable) {
        zzbdw zzbdwVar = this.zzg;
        if (!zzbdwVar.zza()) {
            this.zzg = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzg);
    }

    final /* synthetic */ void zzg(Iterable iterable) {
        zzbdw zzbdwVar = this.zzh;
        if (!zzbdwVar.zza()) {
            this.zzh = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzh);
    }

    final /* synthetic */ void zzh(Iterable iterable) {
        zzbdw zzbdwVar = this.zzi;
        if (!zzbdwVar.zza()) {
            this.zzi = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzi);
    }

    final /* synthetic */ void zzi(Iterable iterable) {
        zzbdw zzbdwVar = this.zzj;
        if (!zzbdwVar.zza()) {
            this.zzj = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzj);
    }

    final /* synthetic */ void zzj(int i10) {
        this.zzk = i10;
    }

    final /* synthetic */ void zzk(zzbbd zzbbdVar) {
        zzbbdVar.getClass();
        this.zzl = zzbbdVar;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzl(zzbau zzbauVar) {
        zzbauVar.getClass();
        this.zzn = zzbauVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zzn(int i10) {
        this.zzm = i10 - 2;
    }
}