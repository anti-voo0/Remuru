package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzafe extends zzbdm implements zzbeu {
    private static final zzafe zzA;
    private static volatile zzbfb zzB;
    private int zzb;
    private long zze;
    private long zzh;
    private long zzi;
    private long zzj;
    private int zzk;
    private int zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private int zzp;
    private long zzq;
    private zzaef zzr;
    private long zzs;
    private zzagc zzv;
    private zzagc zzw;
    private zzadw zzz;
    private zzbdw zzf = zzbdm.zzbE();
    private zzbdw zzg = zzbdm.zzbE();
    private zzbdw zzt = zzbdm.zzbE();
    private zzbdw zzu = zzbdm.zzbE();
    private zzbdw zzx = zzbdm.zzbE();
    private zzbdw zzy = zzbdm.zzbE();

    static {
        zzafe zzafeVar = new zzafe();
        zzA = zzafeVar;
        zzbdm.zzbx(zzafe.class, zzafeVar);
    }

    private zzafe() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzA, "\u0001\u0016\u0000\u0001\u0001\u0019\u0016\u0000\u0006\u0000\u0001စ\u0000\u0003\u001b\u0004\u001b\u0005ဂ\u0001\u0006ဂ\u0002\u0007ဂ\u0003\bင\u0004\tင\u0005\nဂ\u0006\u000bဂ\u0007\fင\b\rင\t\u000eဂ\n\u000fဉ\u000b\u0010ဂ\f\u0011\u001b\u0012\u001b\u0013ဉ\r\u0014ဉ\u000e\u0015\u001b\u0016\u001b\u0019ဉ\u000f", new Object[]{"zzb", "zze", "zzf", zzafl.class, "zzg", zzafn.class, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", zzafv.class, "zzu", zzafv.class, "zzv", "zzw", "zzx", zzafc.class, "zzy", zzafc.class, "zzz"});
        }
        if (i11 == 3) {
            return new zzafe();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzafd(bArr);
        }
        if (i11 == 5) {
            return zzA;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzB;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzafe.class) {
            try {
                zzbdhVar = zzB;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzA);
                    zzB = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}