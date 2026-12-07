package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzays extends zzbdm implements zzbeu {
    private static final zzays zzf;
    private static volatile zzbfb zzg;
    private String zzb = "";
    private String zze = "";

    static {
        zzays zzaysVar = new zzays();
        zzf = zzaysVar;
        zzbdm.zzbx(zzays.class, zzaysVar);
    }

    private zzays() {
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
            return zzbdm.zzby(zzf, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"zzb", "zze"});
        }
        if (i11 == 3) {
            return new zzays();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayr(bArr);
        }
        if (i11 == 5) {
            return zzf;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzg;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzays.class) {
            try {
                zzbdhVar = zzg;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzf);
                    zzg = zzbdhVar;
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
}