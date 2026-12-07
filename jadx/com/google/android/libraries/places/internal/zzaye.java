package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaye extends zzbdm implements zzbeu {
    private static final zzaye zzh;
    private static volatile zzbfb zzi;
    private String zzb = "";
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        zzaye zzayeVar = new zzaye();
        zzh = zzayeVar;
        zzbdm.zzbx(zzaye.class, zzayeVar);
    }

    private zzaye() {
    }

    public static zzayd zza() {
        return (zzayd) zzh.zzbt();
    }

    public static zzaye zzc() {
        return zzh;
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004Ȉ", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzaye();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayd(bArr);
        }
        if (i11 == 5) {
            return zzh;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzi;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaye.class) {
            try {
                zzbdhVar = zzi;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzh);
                    zzi = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzd(String str) {
        this.zzb = str;
    }

    final /* synthetic */ void zze(String str) {
        str.getClass();
        this.zze = str;
    }

    final /* synthetic */ void zzf(String str) {
        this.zzf = str;
    }

    final /* synthetic */ void zzg(String str) {
        str.getClass();
        this.zzg = str;
    }
}