package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaef extends zzbdm implements zzbeu {
    private static final zzaef zzq;
    private static volatile zzbfb zzr;
    private int zzb;
    private zzbdv zze = zzbdm.zzbD();
    private zzbdv zzf = zzbdm.zzbD();
    private zzbdv zzg = zzbdm.zzbD();
    private zzbdv zzh = zzbdm.zzbD();
    private zzbdv zzi = zzbdm.zzbD();
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private zzadu zzo;
    private int zzp;

    static {
        zzaef zzaefVar = new zzaef();
        zzq = zzaefVar;
        zzbdm.zzbx(zzaef.class, zzaefVar);
    }

    private zzaef() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzq, "\u0001\f\u0000\u0001\u0001\f\f\u0000\u0005\u0000\u0001\u0014\u0002\u0014\u0003\u0014\u0004\u0014\u0005\u0014\u0006င\u0000\u0007᠌\u0001\b᠌\u0002\t᠌\u0003\nင\u0004\u000bဉ\u0005\fင\u0006", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzaee.zza, "zzl", zzaed.zza, "zzm", zzaeb.zza, "zzn", "zzo", "zzp"});
        }
        if (i11 == 3) {
            return new zzaef();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaec(bArr);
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
        synchronized (zzaef.class) {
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