package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayz extends zzbdm implements zzbeu {
    private static final zzayz zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private zzayy zzg;

    static {
        zzayz zzayzVar = new zzayz();
        zzh = zzayzVar;
        zzbdm.zzbx(zzayz.class, zzayzVar);
    }

    private zzayz() {
    }

    public static zzayz zze() {
        return zzh;
    }

    public final String zza() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003ဉ\u0000", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzayz();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayw(bArr);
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
        synchronized (zzayz.class) {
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
        return this.zzf;
    }

    public final zzayy zzd() {
        zzayy zzayyVar = this.zzg;
        return zzayyVar == null ? zzayy.zzd() : zzayyVar;
    }
}