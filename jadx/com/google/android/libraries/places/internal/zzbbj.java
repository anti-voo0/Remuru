package com.google.android.libraries.places.internal;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbbj extends zzbdm implements zzbeu {
    private static final zzbbj zzg;
    private static volatile zzbfb zzh;
    private double zzb;
    private zzbdu zze = zzbdm.zzbB();
    private zzbdw zzf = zzbdm.zzbE();

    static {
        zzbbj zzbbjVar = new zzbbj();
        zzg = zzbbjVar;
        zzbdm.zzbx(zzbbj.class, zzbbjVar);
    }

    private zzbbj() {
    }

    public static zzbbi zza() {
        return (zzbbi) zzg.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0002\u0000\u0001\u0000\u0002,\u0003Ț", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzbbj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbbi(bArr);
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
        synchronized (zzbbj.class) {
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
        this.zzb = d10;
    }

    final /* synthetic */ void zzd(Iterable iterable) {
        zzbdu zzbduVar = this.zze;
        if (!zzbduVar.zza()) {
            this.zze = zzbdm.zzbC(zzbduVar);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            this.zze.zzh(((zzaxv) it.next()).zza());
        }
    }
}