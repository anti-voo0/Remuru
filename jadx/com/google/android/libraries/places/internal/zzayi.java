package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayi extends zzbdm implements zzbeu {
    private static final zzayi zzj;
    private static volatile zzbfb zzk;
    private int zze;
    private int zzf;
    private String zzb = "";
    private zzbdw zzg = zzbdm.zzbE();
    private String zzh = "";
    private String zzi = "";

    static {
        zzayi zzayiVar = new zzayi();
        zzj = zzayiVar;
        zzbdm.zzbx(zzayi.class, zzayiVar);
    }

    private zzayi() {
    }

    public final String zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u001b\u0005Ȉ\u0006Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg", zzawc.class, "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzayi();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayh(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzayi.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final int zzc() {
        return this.zze;
    }

    public final int zzd() {
        return this.zzf;
    }

    public final List zze() {
        return this.zzg;
    }

    public final String zzf() {
        return this.zzh;
    }
}