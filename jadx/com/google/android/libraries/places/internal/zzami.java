package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzami extends zzbdm implements zzbeu {
    private static final zzami zzm;
    private static volatile zzbfb zzn;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private zzbdu zzh = zzbdm.zzbB();
    private int zzi;
    private int zzj;
    private boolean zzk;
    private zzaow zzl;

    static {
        zzami zzamiVar = new zzami();
        zzm = zzamiVar;
        zzbdm.zzbx(zzami.class, zzamiVar);
    }

    private zzami() {
    }

    public static zzalz zza() {
        return (zzalz) zzm.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001᠌\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ࠬ\u0005᠌\u0003\u0006င\u0004\u0007ဇ\u0005\bဉ\u0006", new Object[]{"zzb", "zze", zzamd.zza, "zzf", zzamg.zza, "zzg", zzame.zza, "zzh", zzamb.zza, "zzi", zzama.zza, "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzami();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzalz(bArr);
        }
        if (i11 == 5) {
            return zzm;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzn;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzami.class) {
            try {
                zzbdhVar = zzn;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzm);
                    zzn = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(zzamh zzamhVar) {
        this.zzf = zzamhVar.zza();
        this.zzb |= 2;
    }

    final /* synthetic */ void zzd(zzamf zzamfVar) {
        this.zzg = zzamfVar.zza();
        this.zzb |= 4;
    }

    final /* synthetic */ void zze(Iterable iterable) {
        zzbdu zzbduVar = this.zzh;
        if (!zzbduVar.zza()) {
            this.zzh = zzbdm.zzbC(zzbduVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzh.zzh(((zzamc) it.next()).zza());
        }
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzb |= 16;
        this.zzj = i10;
    }

    final /* synthetic */ void zzg(zzaow zzaowVar) {
        zzaowVar.getClass();
        this.zzl = zzaowVar;
        this.zzb |= 64;
    }

    final /* synthetic */ void zzi(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }

    final /* synthetic */ void zzj(int i10) {
        this.zzi = i10 - 1;
        this.zzb |= 8;
    }
}