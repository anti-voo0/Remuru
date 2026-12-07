package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbaj extends zzbdm implements zzbeu {
    private static final zzbaj zzf;
    private static volatile zzbfb zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzbaj zzbajVar = new zzbaj();
        zzf = zzbajVar;
        zzbdm.zzbx(zzbaj.class, zzbajVar);
    }

    private zzbaj() {
    }

    public static zzbai zza() {
        return (zzbai) zzf.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȼ\u0000", new Object[]{"zze", "zzb"});
        }
        if (i11 == 3) {
            return new zzbaj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbai(bArr);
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
        synchronized (zzbaj.class) {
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

    final /* synthetic */ void zzc(String str) {
        str.getClass();
        this.zzb = 1;
        this.zze = str;
    }
}