package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaos extends zzbdm implements zzbeu {
    private static final zzaos zzi;
    private static volatile zzbfb zzj;
    private int zzb;
    private zzamk zze;
    private int zzf;
    private int zzg;
    private zzapl zzh;

    static {
        zzaos zzaosVar = new zzaos();
        zzi = zzaosVar;
        zzbdm.zzbx(zzaos.class, zzaosVar);
    }

    private zzaos() {
    }

    public static zzaoq zza() {
        return (zzaoq) zzi.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzi, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002᠌\u0001\u0003င\u0002\u0004ဉ\u0003", new Object[]{"zzb", "zze", "zzf", zzaor.zza, "zzg", "zzh"});
        }
        if (i11 == 3) {
            return new zzaos();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaoq(bArr);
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
        synchronized (zzaos.class) {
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

    final /* synthetic */ void zzc(int i10) {
        this.zzb |= 4;
        this.zzg = i10;
    }

    final /* synthetic */ void zzd(zzapl zzaplVar) {
        zzaplVar.getClass();
        this.zzh = zzaplVar;
        this.zzb |= 8;
    }

    final /* synthetic */ void zzf(int i10) {
        this.zzf = i10 - 1;
        this.zzb |= 2;
    }
}