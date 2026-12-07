package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzafh extends zzbdm implements zzbeu {
    private static final zzafh zzv;
    private static volatile zzbfb zzw;
    private int zzb;
    private zzafe zze;
    private zzaeq zzg;
    private zzaeq zzh;
    private zzzp zzi;
    private int zzj;
    private zzaes zzk;
    private zzaeo zzl;
    private zzael zzm;
    private zzaeu zzn;
    private zzaej zzp;
    private zzaew zzq;
    private zzady zzr;
    private zzafy zzs;
    private zzaga zzt;
    private zzafp zzu;
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzo = zzbdm.zzbE();

    static {
        zzafh zzafhVar = new zzafh();
        zzv = zzafhVar;
        zzbdm.zzbx(zzafh.class, zzafhVar);
    }

    private zzafh() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzv, "\u0001\u0011\u0000\u0001\u0001\u0011\u0011\u0000\u0002\u0000\u0001ဉ\u0000\u0002\u001b\u0003ဉ\u0001\u0004ဉ\u0002\u0005ဉ\u0003\u0006᠌\u0004\u0007ဉ\u0005\bဉ\u0006\tဉ\u0007\nဉ\b\u000b\u001b\fဉ\t\rဉ\n\u000eဉ\u000b\u000fဉ\f\u0010ဉ\r\u0011ဉ\u000e", new Object[]{"zzb", "zze", "zzf", zzafj.class, "zzg", "zzh", "zzi", "zzj", zzafg.zza, "zzk", "zzl", "zzm", "zzn", "zzo", zzafa.class, "zzp", "zzq", "zzr", "zzs", "zzt", "zzu"});
        }
        if (i11 == 3) {
            return new zzafh();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaff(bArr);
        }
        if (i11 == 5) {
            return zzv;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzw;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzafh.class) {
            try {
                zzbdhVar = zzw;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzv);
                    zzw = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}