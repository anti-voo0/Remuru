package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzann extends zzbdm implements zzbeu {
    private static final zzann zzg;
    private static volatile zzbfb zzh;
    private int zzb;
    private int zze;
    private zzaow zzf;

    static {
        zzann zzannVar = new zzann();
        zzg = zzannVar;
        zzbdm.zzbx(zzann.class, zzannVar);
    }

    private zzann() {
    }

    public static zzanm zza() {
        return (zzanm) zzg.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzg, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001", new Object[]{"zzb", "zze", zzanl.zza, "zzf"});
        }
        if (i11 == 3) {
            return new zzann();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzanm(bArr);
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
        synchronized (zzann.class) {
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

    final /* synthetic */ void zzc(zzaow zzaowVar) {
        zzaowVar.getClass();
        this.zzf = zzaowVar;
        this.zzb |= 2;
    }

    final /* synthetic */ void zze(int i10) {
        this.zze = i10 - 1;
        this.zzb |= 1;
    }
}