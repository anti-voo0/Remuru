package com.google.android.libraries.places.internal;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayo extends zzbdm implements zzbeu {
    private static final zzayo zzh;
    private static volatile zzbfb zzi;
    private String zzb = "";
    private String zze = "";
    private zzbdw zzf = zzbdm.zzbE();
    private String zzg = "";

    static {
        zzayo zzayoVar = new zzayo();
        zzh = zzayoVar;
        zzbdm.zzbx(zzayo.class, zzayoVar);
    }

    private zzayo() {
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
            return zzbdm.zzby(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ț\u0004Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzayo();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayn(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzi;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzayo.class) {
            try {
                zzbdhVar = zzi;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzh);
                    zzi = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    public final String zzc() {
        return this.zze;
    }

    public final List zzd() {
        return this.zzf;
    }
}