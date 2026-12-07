package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxw extends zzbdm implements zzbeu {
    private static final zzxw zzn;
    private static volatile zzbfb zzo;
    private int zzb;
    private int zzf;
    private int zzg;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private String zze = "";
    private String zzh = "";

    static {
        zzxw zzxwVar = new zzxw();
        zzn = zzxwVar;
        zzbdm.zzbx(zzxw.class, zzxwVar);
    }

    private zzxw() {
    }

    public static zzxr zza() {
        return (zzxr) zzn.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzn, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002င\u0001\u0003င\u0002\u0004ဈ\u0003\u0005င\u0004\u0006᠌\u0005\u0007᠌\u0006\b᠌\u0007\t᠌\b", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzxs.zza, "zzk", zzxu.zza, "zzl", zzxt.zza, "zzm", zzxv.zza});
        }
        if (i11 == 3) {
            return new zzxw();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzxr(bArr);
        }
        if (i11 == 5) {
            return zzn;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzo;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzxw.class) {
            try {
                zzbdhVar = zzo;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzn);
                    zzo = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(String str) {
        this.zzb |= 1;
        this.zze = str;
    }

    final /* synthetic */ void zzd(int i10) {
        this.zzb |= 2;
        this.zzf = i10;
    }
}