package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaup extends zzbdm implements zzbeu {
    private static final zzaup zzu;
    private static volatile zzbfb zzv;
    private int zzb;
    private int zze;
    private zzatz zzf;
    private zzatz zzg;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private zzatz zzn;
    private zzaub zzo;
    private zzauf zzp;
    private int zzq;
    private int zzr;
    private zzaud zzs;
    private byte zzt = 2;
    private zzbdw zzh = zzbdm.zzbE();

    static {
        zzaup zzaupVar = new zzaup();
        zzu = zzaupVar;
        zzbdm.zzbx(zzaup.class, zzaupVar);
    }

    private zzaup() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzt);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzu, "\u0001\u000f\u0000\u0001\u0002\u0010\u000f\u0000\u0001\u0001\u0002ᔄ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005\u001b\u0006င\u0003\u0007င\u0004\bင\u0005\tင\u0006\nင\u0007\u000bဉ\b\fဉ\t\rဉ\n\u000eင\u000b\u000fင\f\u0010ဉ\r", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", zzaun.class, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        if (i11 == 3) {
            return new zzaup();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzauo(bArr);
        }
        if (i11 == 5) {
            return zzu;
        }
        if (i11 != 6) {
            this.zzt = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzv;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaup.class) {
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