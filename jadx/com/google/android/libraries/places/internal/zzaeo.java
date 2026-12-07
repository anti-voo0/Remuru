package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaeo extends zzbdm implements zzbeu {
    private static final zzaeo zzm;
    private static volatile zzbfb zzn;
    private int zzb;
    private int zze;
    private long zzf;
    private zzaea zzg;
    private long zzh;
    private int zzi;
    private zzbdu zzj = zzbdm.zzbB();
    private zzbdu zzk = zzbdm.zzbB();
    private int zzl;

    static {
        zzaeo zzaeoVar = new zzaeo();
        zzm = zzaeoVar;
        zzbdm.zzbx(zzaeo.class, zzaeoVar);
    }

    private zzaeo() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzm, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001᠌\u0000\u0002စ\u0001\u0003ဉ\u0002\u0004ဂ\u0003\u0005င\u0004\u0006\u0016\u0007\u0016\bင\u0005", new Object[]{"zzb", "zze", zzaen.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
        }
        if (i11 == 3) {
            return new zzaeo();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaem(bArr);
        }
        if (i11 == 5) {
            return zzm;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzn;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaeo.class) {
            try {
                zzbdhVar = zzn;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzm);
                    zzn = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}