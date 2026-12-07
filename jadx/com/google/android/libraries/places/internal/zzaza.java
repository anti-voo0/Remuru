package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaza extends zzbdm implements zzbeu {
    private static final zzaza zzh;
    private static volatile zzbfb zzi;
    private int zzb;
    private zzayz zzf;
    private String zze = "";
    private String zzg = "";

    static {
        zzaza zzazaVar = new zzaza();
        zzh = zzazaVar;
        zzbdm.zzbx(zzaza.class, zzazaVar);
    }

    private zzaza() {
    }

    public static zzaza zzf() {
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
            return zzbdm.zzby(zzh, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaza();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayv(bArr);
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
        synchronized (zzaza.class) {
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

    public final boolean zzc() {
        return (this.zzb & 1) != 0;
    }

    public final zzayz zzd() {
        zzayz zzayzVar = this.zzf;
        return zzayzVar == null ? zzayz.zze() : zzayzVar;
    }

    public final String zze() {
        return this.zzg;
    }
}