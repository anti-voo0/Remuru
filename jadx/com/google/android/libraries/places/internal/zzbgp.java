package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbgp extends zzbdm implements zzbeu {
    private static final zzbgp zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private int zzh;

    static {
        zzbgp zzbgpVar = new zzbgp();
        zzi = zzbgpVar;
        zzbdm.zzbx(zzbgp.class, zzbgpVar);
    }

    private zzbgp() {
    }

    public static zzbgn zzc() {
        return (zzbgn) zzi.zzbt();
    }

    public static zzbgp zze() {
        return zzi;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\f\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005\f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzbgp();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzbgn(bArr);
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
        synchronized (zzbgp.class) {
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

    final /* synthetic */ void zzf(zzbgo zzbgoVar) {
        this.zzb = zzbgoVar.zza();
    }

    final /* synthetic */ void zzg(String str) {
        str.getClass();
        this.zze = str;
    }

    final /* synthetic */ void zzh(String str) {
        str.getClass();
        this.zzg = str;
    }

    final /* synthetic */ void zzj(int i10) {
        this.zzh = 2;
    }
}