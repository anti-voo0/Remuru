package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzamp extends zzbdm implements zzbeu {
    private static final zzamp zzp;
    private static volatile zzbfb zzq;
    private int zzb;
    private zzamk zzg;
    private zzade zzh;
    private int zzk;
    private int zzl;
    private int zzn;
    private byte zzo = 2;
    private String zze = "";
    private String zzf = "";
    private int zzi = 1;
    private String zzj = "";
    private String zzm = "";

    static {
        zzamp zzampVar = new zzamp();
        zzp = zzampVar;
        zzbdm.zzbx(zzamp.class, zzampVar);
    }

    private zzamp() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzo);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzp, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0000\u0001\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005᠌\u0004\u0006ဈ\u0005\u0007᠌\u0006\bင\u0007\tဈ\b\n᠌\t", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", zzamm.zza, "zzj", "zzk", zzamo.zza, "zzl", "zzm", "zzn", zzamn.zza});
        }
        if (i11 == 3) {
            return new zzamp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaml(bArr);
        }
        if (i11 == 5) {
            return zzp;
        }
        if (i11 != 6) {
            this.zzo = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzq;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzamp.class) {
            try {
                zzbdhVar = zzq;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzp);
                    zzq = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}