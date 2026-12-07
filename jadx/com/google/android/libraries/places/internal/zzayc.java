package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzayc extends zzbdm implements zzbeu {
    private static final zzayc zzh;
    private static volatile zzbfb zzi;
    private String zzb = "";
    private int zze;
    private int zzf;
    private boolean zzg;

    static {
        zzayc zzaycVar = new zzayc();
        zzh = zzaycVar;
        zzbdm.zzbx(zzayc.class, zzaycVar);
    }

    private zzayc() {
    }

    public static zzayb zza() {
        return (zzayb) zzh.zzbt();
    }

    public static zzayc zzc() {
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
            return zzbdm.zzby(zzh, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003\u0004\u0004\u0007", new Object[]{"zzb", "zze", "zzf", "zzg"});
        }
        if (i11 == 3) {
            return new zzayc();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzayb(bArr);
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
        synchronized (zzayc.class) {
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

    final /* synthetic */ void zze(int i10) {
        this.zze = i10;
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzf = i10;
    }

    final /* synthetic */ void zzg(boolean z10) {
        this.zzg = true;
    }
}