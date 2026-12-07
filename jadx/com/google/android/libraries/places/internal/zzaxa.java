package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaxa extends zzbdm implements zzbeu {
    private static final zzaxa zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzbhr zzf;
    private zzbao zzg;
    private String zze = "";
    private zzbdw zzh = zzbdm.zzbE();

    static {
        zzaxa zzaxaVar = new zzaxa();
        zzi = zzaxaVar;
        zzbdm.zzbx(zzaxa.class, zzaxaVar);
    }

    private zzaxa() {
    }

    public static zzaxa zzd() {
        return zzi;
    }

    public final zzbhr zza() {
        zzbhr zzbhrVar = this.zzf;
        return zzbhrVar == null ? zzbhr.zzf() : zzbhrVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001\u0004Ț", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzaxa();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawz(bArr);
        }
        if (i11 == 5) {
            return zzi;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzj;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaxa.class) {
            try {
                zzbdhVar = zzj;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzi);
                    zzj = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final List zzc() {
        return this.zzh;
    }
}