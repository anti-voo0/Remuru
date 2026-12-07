package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbgu extends zzbdm implements zzbeu {
    private static final zzbgu zzf;
    private static volatile zzbfb zzg;
    private String zzb = "";
    private String zze = "";

    static {
        zzbgu zzbguVar = new zzbgu();
        zzf = zzbguVar;
        zzbdm.zzbx(zzbgu.class, zzbguVar);
    }

    private zzbgu() {
    }

    public static zzbgt zzc() {
        return (zzbgt) zzf.zzbt();
    }

    public static zzbgu zze() {
        return zzf;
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
            return new zzbgu();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbgt(bArr);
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
        synchronized (zzbgu.class) {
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

    final /* synthetic */ void zzf(String str) {
        str.getClass();
        this.zze = str;
    }
}