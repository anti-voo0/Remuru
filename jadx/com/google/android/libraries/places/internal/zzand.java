package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzand extends zzbdm implements zzbeu {
    private static final zzand zzn;
    private static volatile zzbfb zzo;
    private int zzb;
    private int zze;
    private int zzf;
    private zzbdu zzg = zzbdm.zzbB();
    private int zzh;
    private boolean zzi;
    private boolean zzj;
    private int zzk;
    private int zzl;
    private zzaow zzm;

    static {
        zzand zzandVar = new zzand();
        zzn = zzandVar;
        zzbdm.zzbx(zzand.class, zzandVar);
    }

    private zzand() {
    }

    public static zzamt zza() {
        return (zzamt) zzn.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0001\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003ࠬ\u0004᠌\u0002\u0005ဇ\u0003\u0006ဇ\u0004\u0007᠌\u0005\b᠌\u0006\tဉ\u0007", new Object[]{"zzb", "zze", zzamy.zza, "zzf", zzamz.zza, "zzg", zzamw.zza, "zzh", zzanb.zza, "zzi", "zzj", "zzk", zzamu.zza, "zzl", zzane.zza, "zzm"});
        }
        if (i11 == 3) {
            return new zzand();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzamt(bArr);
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
        synchronized (zzand.class) {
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

    final /* synthetic */ void zzc(zzana zzanaVar) {
        this.zzf = zzanaVar.zza();
        this.zzb |= 2;
    }

    final /* synthetic */ void zzd(Iterable iterable) {
        zzbdu zzbduVar = this.zzg;
        if (!zzbduVar.zza()) {
            this.zzg = zzbdm.zzbC(zzbduVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzg.zzh(((zzamx) it.next()).zza());
        }
    }

    final /* synthetic */ void zze(zzanc zzancVar) {
        this.zzh = zzancVar.zza();
        this.zzb |= 4;
    }

    final /* synthetic */ void zzf(boolean z10) {
        this.zzb |= 8;
        this.zzi = z10;
    }

    final /* synthetic */ void zzg(boolean z10) {
        this.zzb |= 16;
        this.zzj = z10;
    }

    final /* synthetic */ void zzh(zzamv zzamvVar) {
        this.zzk = zzamvVar.zza();
        this.zzb |= 32;
    }

    final /* synthetic */ void zzi(zzanf zzanfVar) {
        this.zzl = zzanfVar.zza();
        this.zzb |= 64;
    }

    final /* synthetic */ void zzj(zzaow zzaowVar) {
        zzaowVar.getClass();
        this.zzm = zzaowVar;
        this.zzb |= 128;
    }

    final /* synthetic */ void zzl(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }
}