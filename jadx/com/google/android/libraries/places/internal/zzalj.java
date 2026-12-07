package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzalj extends zzbdm implements zzbeu {
    private static final zzalj zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private int zze;
    private int zzf;

    static {
        zzalj zzaljVar = new zzalj();
        zzg = zzaljVar;
        zzbdm.zzbx(zzalj.class, zzaljVar);
    }

    private zzalj() {
    }

    public static zzali zza() {
        return (zzali) zzg.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001", new Object[]{"zzb", "zze", "zzf"});
        }
        if (i11 == 3) {
            return new zzalj();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzali(bArr);
        }
        if (i11 == 5) {
            return zzg;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzh;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzalj.class) {
            try {
                zzbdhVar = zzh;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzg);
                    zzh = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(int i10) {
        this.zzb |= 1;
        this.zze = 1;
    }

    final /* synthetic */ void zzd(int i10) {
        this.zzb |= 2;
        this.zzf = i10;
    }
}