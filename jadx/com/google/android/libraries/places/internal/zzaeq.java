package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaeq extends zzbdm implements zzbeu {
    private static final zzaeq zzu;
    private static volatile zzbfb zzv;
    private int zzb;
    private long zze;
    private zzxw zzf;
    private boolean zzg;
    private boolean zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private boolean zzn;
    private int zzo;
    private long zzp;
    private int zzq;
    private int zzr;
    private int zzs;
    private int zzt;

    static {
        zzaeq zzaeqVar = new zzaeq();
        zzu = zzaeqVar;
        zzbdm.zzbx(zzaeq.class, zzaeqVar);
    }

    private zzaeq() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzu, "\u0001\u0010\u0000\u0001\u0001\u0010\u0010\u0000\u0000\u0000\u0001စ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဇ\t\u000bင\n\fဂ\u000b\rင\f\u000eင\r\u000fင\u000e\u0010င\u000f", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt"});
        }
        if (i11 == 3) {
            return new zzaeq();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzaep(bArr);
        }
        if (i11 == 5) {
            return zzu;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzv;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaeq.class) {
            try {
                zzbdhVar = zzv;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzu);
                    zzv = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}