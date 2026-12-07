package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaqa extends zzbdm implements zzbeu {
    private static final zzaqa zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private double zze;
    private zzbdu zzf = zzbdm.zzbB();

    static {
        zzaqa zzaqaVar = new zzaqa();
        zzg = zzaqaVar;
        zzbdm.zzbx(zzaqa.class, zzaqaVar);
    }

    private zzaqa() {
    }

    public static zzapz zza() {
        return (zzapz) zzg.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001က\u0000\u0002ࠬ", new Object[]{"zzb", "zze", "zzf", zzakv.zza});
        }
        if (i11 == 3) {
            return new zzaqa();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapz(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaqa.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(double d10) {
        this.zzb |= 1;
        this.zze = d10;
    }

    final /* synthetic */ void zzd(Iterable iterable) {
        zzbdu zzbduVar = this.zzf;
        if (!zzbduVar.zza()) {
            this.zzf = zzbdm.zzbC(zzbduVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zzf.zzh(((zzakw) it.next()).zza());
        }
    }
}