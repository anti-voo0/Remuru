package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaaa extends zzbdm implements zzbeu {
    private static final zzaaa zzt;
    private static volatile zzbfb zzu;
    private int zzb;
    private zzaam zzf;
    private zzaao zzg;
    private zzaup zzh;
    private zzabj zzi;
    private zzabu zzj;
    private zzabl zzk;
    private zzaaq zzl;
    private zzaak zzm;
    private zzabd zzn;
    private zzabf zzo;
    private zzaaw zzp;
    private zzaae zzq;
    private zzabp zzr;
    private byte zzs = 2;
    private int zze = 1;

    static {
        zzaaa zzaaaVar = new zzaaa();
        zzt = zzaaaVar;
        zzbdm.zzbx(zzaaa.class, zzaaaVar);
    }

    private zzaaa() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return Byte.valueOf(this.zzs);
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzt, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0001\u0001᠌\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ᐉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r", new Object[]{"zzb", "zze", zzzz.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new zzaaa();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzzy(bArr);
        }
        if (i11 == 5) {
            return zzt;
        }
        if (i11 != 6) {
            this.zzs = obj == null ? (byte) 0 : (byte) 1;
            return null;
        }
        zzbfb zzbfbVar = zzu;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzaaa.class) {
            try {
                zzbdhVar = zzu;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzt);
                    zzu = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}