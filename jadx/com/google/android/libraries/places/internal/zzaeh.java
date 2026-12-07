package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaeh extends zzbdm implements zzbeu {
    private static final zzaeh zzs;
    private static volatile zzbfb zzt;
    private int zzb;
    private long zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private zzbdv zzk = zzbdm.zzbD();
    private long zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private long zzp;
    private int zzq;
    private long zzr;

    static {
        zzaeh zzaehVar = new zzaeh();
        zzs = zzaehVar;
        zzbdm.zzbx(zzaeh.class, zzaehVar);
    }

    private zzaeh() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            zzbds zzbdsVar = zzaee.zza;
            zzbds zzbdsVar2 = zzaed.zza;
            zzbds zzbdsVar3 = zzaeb.zza;
            return zzbdm.zzby(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0001\u0000\u0001ဂ\u0000\u0002င\u0001\u0003᠌\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006င\u0005\u0007\u0014\bဂ\u0006\t᠌\u0007\n᠌\b\u000b᠌\t\fဂ\n\rင\u000b\u000eဂ\f", new Object[]{"zzb", "zze", "zzf", "zzg", zzbdsVar, "zzh", zzbdsVar2, "zzi", zzbdsVar3, "zzj", "zzk", "zzl", "zzm", zzbdsVar, "zzn", zzbdsVar2, "zzo", zzbdsVar3, "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new zzaeh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaeg(bArr);
        }
        if (i11 == 5) {
            return zzs;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzt;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaeh.class) {
            try {
                zzbdhVar = zzt;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzs);
                    zzt = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}