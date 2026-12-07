package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqf extends zzbdm implements zzbeu {
    private static final zzaqf zzn;
    private static volatile zzbfb zzo;
    private int zzb;
    private int zze;
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzh = zzbdm.zzbE();
    private zzbdw zzi = zzbdm.zzbE();
    private int zzj;
    private zzapl zzk;
    private zzaqq zzl;
    private boolean zzm;

    static {
        zzaqf zzaqfVar = new zzaqf();
        zzn = zzaqfVar;
        zzbdm.zzbx(zzaqf.class, zzaqfVar);
    }

    private zzaqf() {
    }

    public static zzaqd zza() {
        return (zzaqd) zzn.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0004\u0000\u0001᠌\u0000\u0002\u001a\u0003\u001a\u0004\u001a\u0005\u001a\u0006င\u0001\u0007ဉ\u0002\bဉ\u0003\tဇ\u0004", new Object[]{"zzb", "zze", zzaqe.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i11 == 3) {
            return new zzaqf();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaqd(bArr);
        }
        if (i11 == 5) {
            return zzn;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzo;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaqf.class) {
            try {
                zzbdhVar = zzo;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzn);
                    zzo = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(Iterable iterable) {
        zzbdw zzbdwVar = this.zzf;
        if (!zzbdwVar.zza()) {
            this.zzf = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzf);
    }

    final /* synthetic */ void zzd(Iterable iterable) {
        zzbdw zzbdwVar = this.zzg;
        if (!zzbdwVar.zza()) {
            this.zzg = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzg);
    }

    final /* synthetic */ void zze(Iterable iterable) {
        zzbdw zzbdwVar = this.zzh;
        if (!zzbdwVar.zza()) {
            this.zzh = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzh);
    }

    final /* synthetic */ void zzf(Iterable iterable) {
        zzbdw zzbdwVar = this.zzi;
        if (!zzbdwVar.zza()) {
            this.zzi = zzbdm.zzbF(zzbdwVar);
        }
        zzbbu.zzbm(iterable, this.zzi);
    }

    final /* synthetic */ void zzg(int i10) {
        this.zzb |= 2;
        this.zzj = i10;
    }

    final /* synthetic */ void zzh(zzapl zzaplVar) {
        zzaplVar.getClass();
        this.zzk = zzaplVar;
        this.zzb |= 4;
    }

    final /* synthetic */ void zzi(zzaqq zzaqqVar) {
        zzaqqVar.getClass();
        this.zzl = zzaqqVar;
        this.zzb |= 8;
    }

    final /* synthetic */ void zzj(boolean z10) {
        this.zzb |= 16;
        this.zzm = z10;
    }

    final /* synthetic */ void zzl(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }
}