package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzavj extends zzbdm implements zzbeu {
    private static final zzavj zzj;
    private static volatile zzbfb zzk;
    private Object zze;
    private int zzb = 0;
    private String zzf = "";
    private String zzg = "";
    private zzbdw zzh = zzbdm.zzbE();
    private zzbdu zzi = zzbdm.zzbB();

    static {
        zzavj zzavjVar = new zzavj();
        zzj = zzavjVar;
        zzbdm.zzbx(zzavj.class, zzavjVar);
    }

    private zzavj() {
    }

    public static zzavi zza() {
        return (zzavi) zzj.zzbt();
    }

    public static zzavj zzc() {
        return zzj;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzj, "\u0000\u0006\u0001\u0000\u0001\u0006\u0006\u0000\u0002\u0000\u0001Ȼ\u0000\u0002<\u0000\u0003Ȉ\u0004Ȉ\u0005Ț\u0006,", new Object[]{"zze", "zzb", zzbhp.class, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i11 == 3) {
            return new zzavj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzavi(bArr);
        }
        if (i11 == 5) {
            return zzj;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzk;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzavj.class) {
            try {
                zzbdhVar = zzk;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzj);
                    zzk = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzd(String str) {
        this.zzb = 1;
        this.zze = str;
    }
}