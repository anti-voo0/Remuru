package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbq extends zzbdm implements zzbeu {
    private static final zzbbq zzw;
    private static volatile zzbfb zzx;
    private int zzb;
    private int zzh;
    private boolean zzj;
    private double zzk;
    private int zzl;
    private int zzm;
    private boolean zzp;
    private zzbbl zzq;
    private zzbbn zzr;
    private zzbbj zzs;
    private zzbau zzt;
    private zzbbp zzu;
    private boolean zzv;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzi = "";
    private String zzn = "";
    private zzbdu zzo = zzbdm.zzbB();

    static {
        zzbbq zzbbqVar = new zzbbq();
        zzw = zzbbqVar;
        zzbdm.zzbx(zzbbq.class, zzbbqVar);
    }

    private zzbbq() {
    }

    public static zzbbh zza() {
        return (zzbbh) zzw.zzbt();
    }

    public static zzbbq zzc() {
        return zzw;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzw, "\u0000\u0012\u0000\u0001\u0001\u0014\u0012\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\f\u0006Ȉ\u0007\u0007\t\u0000\n\u0004\u000b,\f\u0007\rဉ\u0000\u000eဉ\u0001\u000fဉ\u0002\u0010ဉ\u0003\u0011ဉ\u0004\u0012\u0004\u0013Ȉ\u0014\u0007", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzm", "zzn", "zzv"});
        }
        if (i11 == 3) {
            return new zzbbq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbbh(bArr);
        }
        if (i11 == 5) {
            return zzw;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzx;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzbbq.class) {
            try {
                zzbdhVar = zzx;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzw);
                    zzx = zzbdhVar;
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
        str.getClass();
        this.zzf = str;
    }

    final /* synthetic */ void zzf(String str) {
        this.zzg = str;
    }

    final /* synthetic */ void zzg(String str) {
        this.zzi = str;
    }

    final /* synthetic */ void zzh(boolean z10) {
        this.zzj = z10;
    }

    final /* synthetic */ void zzi(double d10) {
        this.zzk = d10;
    }

    final /* synthetic */ void zzj(int i10) {
        this.zzl = i10;
    }

    final /* synthetic */ void zzk(Iterable iterable) {
        zzbdu zzbduVar = this.zzo;
        if (!zzbduVar.zza()) {
            this.zzo = zzbdm.zzbC(zzbduVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzo.zzh(((zzbak) it.next()).zza());
        }
    }

    final /* synthetic */ void zzl(boolean z10) {
        this.zzp = z10;
    }

    final /* synthetic */ void zzm(zzbbl zzbblVar) {
        zzbblVar.getClass();
        this.zzq = zzbblVar;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzn(zzbbn zzbbnVar) {
        zzbbnVar.getClass();
        this.zzr = zzbbnVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zzo(zzbbj zzbbjVar) {
        zzbbjVar.getClass();
        this.zzs = zzbbjVar;
        this.zzb |= 4;
    }

    final /* synthetic */ void zzp(zzbau zzbauVar) {
        zzbauVar.getClass();
        this.zzt = zzbauVar;
        this.zzb |= 8;
    }

    final /* synthetic */ void zzq(zzbbp zzbbpVar) {
        zzbbpVar.getClass();
        this.zzu = zzbbpVar;
        this.zzb |= 16;
    }

    final /* synthetic */ void zzr(boolean z10) {
        this.zzv = true;
    }

    final /* synthetic */ void zzt(int i10) {
        this.zzh = i10 - 2;
    }
}