package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzanh extends zzbdm implements zzbeu {
    private static final zzanh zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private zzadc zzf;
    private byte zzk = 2;
    private String zze = "";
    private String zzg = "";
    private zzbdw zzh = zzbdm.zzbE();
    private String zzi = "";
    private String zzj = "";

    static {
        zzanh zzanhVar = new zzanh();
        zzl = zzanhVar;
        zzbdm.zzbx(zzanh.class, zzanhVar);
    }

    private zzanh() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0001\u0001ဈ\u0000\u0002ᐉ\u0001\u0003ဈ\u0002\u0004\u001a\u0005ဈ\u0003\u0006ဈ\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i11 == 3) {
            return new zzanh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzang(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            this.zzk = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzm;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzanh.class) {
            try {
                zzbdhVar = zzm;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzl);
                    zzm = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}