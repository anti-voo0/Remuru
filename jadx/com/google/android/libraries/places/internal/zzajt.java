package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzajt extends zzbdm implements zzbeu {
    private static final zzajt zzq;
    private static volatile zzbfb zzr;
    private int zzb;
    private int zze;
    private int zzf;
    private int zzg;
    private boolean zzh;
    private boolean zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zzbdw zzm = zzbdm.zzbE();
    private int zzn;
    private int zzo;
    private int zzp;

    static {
        zzajt zzajtVar = new zzajt();
        zzq = zzajtVar;
        zzbdm.zzbx(zzajt.class, zzajtVar);
    }

    private zzajt() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzq, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0001\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006င\u0005\u0007င\u0006\bင\u0007\t\u001b\nင\b\u000b᠌\t\fင\n", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", zzajs.class, "zzn", "zzo", zzaiw.zza, "zzp"});
        }
        if (i11 == 3) {
            return new zzajt();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzajq(bArr);
        }
        if (i11 == 5) {
            return zzq;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzr;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzajt.class) {
            try {
                zzbdhVar = zzr;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzq);
                    zzr = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}