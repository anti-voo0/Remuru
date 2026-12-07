package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzawf extends zzbdm implements zzbeu {
    private static final zzawf zzf;
    private static volatile zzbfb zzg;
    private int zzb = 0;
    private Object zze;

    static {
        zzawf zzawfVar = new zzawf();
        zzf = zzawfVar;
        zzbdm.zzbx(zzawf.class, zzawfVar);
    }

    private zzawf() {
    }

    public static zzawe zza() {
        return (zzawe) zzf.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzf, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000", new Object[]{"zze", "zzb", zzatw.class, zzawy.class});
        }
        if (i11 == 3) {
            return new zzawf();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzawe(bArr);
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
        synchronized (zzawf.class) {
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

    final /* synthetic */ void zzc(zzatw zzatwVar) {
        zzatwVar.getClass();
        this.zze = zzatwVar;
        this.zzb = 1;
    }

    final /* synthetic */ void zzd(zzawy zzawyVar) {
        zzawyVar.getClass();
        this.zze = zzawyVar;
        this.zzb = 2;
    }
}