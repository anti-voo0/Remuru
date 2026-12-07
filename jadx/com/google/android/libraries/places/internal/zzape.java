package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzape extends zzbdm implements zzbeu {
    private static final zzape zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private int zzf;
    private boolean zzh;
    private zzbdw zze = zzbdm.zzbE();
    private String zzg = "";

    static {
        zzape zzapeVar = new zzape();
        zzi = zzapeVar;
        zzbdm.zzbx(zzape.class, zzapeVar);
    }

    private zzape() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001a\u0002᠌\u0000\u0003ဈ\u0001\u0004ဇ\u0002", new Object[]{"zzb", "zze", "zzf", zzapb.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzape();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzapd(bArr);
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
        synchronized (zzape.class) {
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
}